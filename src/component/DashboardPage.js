import React, { useState } from 'react';
import '../style/style.css'; // Use centralized styles

const DashboardPage = () => {
    const categories = ['All', 'Technology', 'Health', 'Finance', 'Education', 'Travel'];
    const [selectedCategory, setSelectedCategory] = useState('All');

    const handleCategoryChange = (e) => {
        setSelectedCategory(e.target.value);
        console.log('Selected Category:', e.target.value);
    };

    return (
        <div className="dashboard">
            <h1>Blog Dashboard</h1>
            <div className="form-group">
                <label htmlFor="category">Select Category:</label>
                <select
                    id="category"
                    value={selectedCategory}
                    onChange={handleCategoryChange}
                    className="filter-dropdown"
                >
                    {categories.map((category, index) => (
                        <option key={index} value={category}>
                            {category}
                        </option>
                    ))}
                </select>
            </div>
        </div>
    );
};

export default DashboardPage;
