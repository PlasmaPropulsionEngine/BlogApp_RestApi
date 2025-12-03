import React from 'react';
import '../style/style.css'; // Use centralized styles

const Footer = () => {
    return (
        <footer className="footer">
            <p>&copy; {new Date().getFullYear()} My Blog. All rights reserved.</p>
        </footer>
    );
};

export default Footer;
