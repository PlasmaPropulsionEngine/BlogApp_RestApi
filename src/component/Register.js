import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom'; // Import useNavigate
import axios from 'axios'; // Import axios for API calls
import '../style/style.css'; // Use centralized styles
import base_url from '../api/services';

const Register = () => {
    const [formData, setFormData] = useState({
        name: '',
        email: '',
        password: '',
    });
    const [errorMessage, setErrorMessage] = useState(''); // State to handle error messages
    const [successMessage, setSuccessMessage] = useState(''); // State to handle success messages
    const [showPopup, setShowPopup] = useState(false); // State to handle popup visibility
    const navigate = useNavigate(); // Initialize navigate

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData({ ...formData, [name]: value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const response = await axios.post(`${base_url}/api/v1/auth/register`, formData, {
                headers: {
                    'Content-Type': 'application/json',
                },
            });
            setSuccessMessage('Registration successful! Please log in.');
            setErrorMessage('');
            setShowPopup(false);
            setTimeout(() => navigate('/login'), 2000);
        } catch (error) {
            console.error('Registration failed:', error.response?.data || error.message);
            if (error.response?.data?.alreadyExist) {
                setErrorMessage('');
                setShowPopup(true);
            } else if (error.response?.data?.message) {
                setErrorMessage(error.response.data.message);
                setShowPopup(false);
            } else {
                setErrorMessage('Registration failed. Please try again.');
                setShowPopup(false);
            }
            setSuccessMessage('');
        }
    };

    const handleAlreadyRegistered = () => {
        navigate('/login'); // Navigate to the login page
    };

    const closePopup = () => {
        setShowPopup(false); // Close the popup
    };

    return (
        <div className="register-container">
            <h1>User Registration</h1>
            <form onSubmit={handleSubmit} className="register-form">
                <div className="form-group">
                    <label>Username:</label>
                    <input
                        type="text"
                        name="name"
                        value={formData.name}
                        onChange={handleChange}
                        required
                    />
                </div>
                <div className="form-group">
                    <label>Email:</label>
                    <input
                        type="email"
                        name="email"
                        value={formData.email}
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
                {errorMessage && <p className="error-message">{errorMessage}</p>} {/* Display error message */}
                {successMessage && <p className="success-message">{successMessage}</p>} {/* Display success message */}
                <div className="button-group">
                    <button type="submit" className="register-btn">Register</button>
                    <button type="button" className="already-registered-btn" onClick={handleAlreadyRegistered}>
                        Already Registered
                    </button>
                </div>
            </form>
            {showPopup && ( // Show popup if duplicate entry error occurs
                <div className="popup">
                    <div className="popup-content">
                        <p>User already registered. Please log in.</p>
                        <button onClick={closePopup} className="popup-close-btn">Close</button>
                    </div>
                </div>
            )}
        </div>
    );
};

export default Register;
