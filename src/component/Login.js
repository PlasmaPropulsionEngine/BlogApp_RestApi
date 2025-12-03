import React, { useState } from 'react';
import { useNavigate, useLocation } from 'react-router-dom';
import axios from 'axios';
import '../style/style.css';
import base_url from '../api/services';

const Login = () => {
    const [formData, setFormData] = useState({
        username: '',
        password: '',
    });
    const [errorMessage, setErrorMessage] = useState('');
    const [successMessage, setSuccessMessage] = useState('');
    const navigate = useNavigate();
    const location = useLocation();

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData({ ...formData, [name]: value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const response = await axios.post(`${base_url}/api/v1/auth/login`, formData);

            // Backend returns: { jwtToken, user_id, name }
            const { jwtToken, user_id, name } = response.data;

            // Store correctly
            localStorage.setItem('jwtToken', jwtToken);
            localStorage.setItem('name', name);      // store name correctly
            localStorage.setItem('user_Id', user_id); // store user id correctly

            console.log('Login successful:', response.data);

            setSuccessMessage(`Login successful! Welcome, ${name}`);
            setErrorMessage('');

            // Update header immediately
            window.dispatchEvent(new Event('authChange'));

            // Redirect
            setTimeout(() => navigate('/posts'), 1500);
        } catch (error) {
            console.error('Login failed:', error.response?.data || error.message);

            if (error.response?.data?.message) {
                setErrorMessage(error.response.data.message);
            } else {
                setErrorMessage('Login failed. Please try again.');
            }

            setSuccessMessage('');
        }
    };

    const handleForgotPassword = () => {
        console.log('Redirect to forgot password page');
    };

    return (
        <div className="register-container">
            <h1>User Login</h1>

            {location.state?.message && (
                <p className="info-message">{location.state.message}</p>
            )}

            <form onSubmit={handleSubmit} className="register-form">

                <div className="form-group">
                    <label>Email:</label>
                    <input
                        type="email"
                        name="username"
                        value={formData.username}
                        onChange={handleChange}
                        required
                    />
                </div>

                <div className="form-group">
                    <label>Password:</label>
                    <input
                        type="password"
                        name="password"
                        value={formData.password}
                        onChange={handleChange}
                        required
                    />
                </div>

                {errorMessage && <p className="error-message">{errorMessage}</p>}
                {successMessage && <p className="success-message">{successMessage}</p>}

                <div className="button-group">
                    <button type="submit" className="login-btn">Login</button>
                </div>

                <div className="forgot-password">
                    <a href="#" onClick={handleForgotPassword}>
                        Forgot Password?
                    </a>
                </div>

            </form>
        </div>
    );
};

export default Login;
