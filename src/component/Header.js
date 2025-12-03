import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import '../style/style.css';

const Header = () => {
    const navigate = useNavigate();
    const [name, setUsername] = useState('');
    const [isAuthenticated, setIsAuthenticated] = useState(false);

    useEffect(() => {

        const updateAuthState = () => {
            const jwtToken = localStorage.getItem('jwtToken');
            const storedUsername = localStorage.getItem('name');

            if (jwtToken && jwtToken !== "null" && jwtToken.trim() !== "" && storedUsername) {
                setUsername(storedUsername);
                setIsAuthenticated(true);
            } else {
                setIsAuthenticated(false);
                setUsername('');
            }
        };

        updateAuthState();

        window.addEventListener('authChange', updateAuthState);
        return () => window.removeEventListener('authChange', updateAuthState);

    }, []);

    const handleLogout = () => {
        localStorage.removeItem('jwtToken');
        localStorage.removeItem('name');
        localStorage.removeItem('user_Id');  // matches backend "user_id"

        setIsAuthenticated(false);
        setUsername('');

        window.dispatchEvent(new Event('authChange'));
        navigate('/login');
    };

    const handleLogoClick = () => navigate('/posts');

    const handleShare = (e) => {
        e.preventDefault();
        navigator.share({
            title: 'My Blog',
            text: 'Check out My Blog!',
            url: window.location.href,
        }).catch((err) => console.error(err));
    };

    return (
        <div className="header">
            <div className="logo" onClick={handleLogoClick} style={{ cursor: 'pointer' }}>
                My Blog
            </div>

            <div className="nav">
                <ul>
                    {isAuthenticated ? (
                        <>
                            <li><span>Welcome, <strong>{name}</strong></span></li>
                            <li><button onClick={handleLogout} className="logout-btn">Logout</button></li>
                            <li><a href="#" onClick={handleShare}>Share</a></li>
                            <li><a href="https://github.com" target="_blank">GitHub</a></li>
                        </>
                    ) : (
                        <>
                            <li><a href="/login">Login</a></li>
                            <li><a href="/register">Register</a></li>
                            <li><a href="#" onClick={handleShare}>Share</a></li>
                            <li><a href="https://github.com" target="_blank">GitHub</a></li>
                        </>
                    )}
                </ul>
            </div>
        </div>
    );
};

export default Header;
