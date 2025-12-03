import React, { useState, useRef } from 'react';
import { useNavigate } from 'react-router-dom';
import axios from 'axios';
import '../style/style.css';
import base_url from '../api/services';

const CreateBlog = () => {
    const [formData, setFormData] = useState({
        title: '',
        content: '',
    });
    const [selectedCategory, setSelectedCategory] = useState('');
    const [categoryId, setCategoryId] = useState(null);
    const [isCategorySaved, setIsCategorySaved] = useState(false);
    const [postId, setPostId] = useState(null); // Track the saved post ID
    const [isBlogSaved, setIsBlogSaved] = useState(false); // Track if the blog is saved
    const [selectedImage, setSelectedImage] = useState(null); // Track the selected image
    const [isCategoryLocked, setIsCategoryLocked] = useState(false); // State to lock/unlock category dropdown
    const [isUpdateMode, setIsUpdateMode] = useState(false); // State to track if update mode is active
    const [popupMessage, setPopupMessage] = useState(''); // State for popup messages
    const [showPopup, setShowPopup] = useState(false); // State to control popup visibility
    const editorRef = useRef(null);
    const [errors, setErrors] = useState({});
    const userId = localStorage.getItem('userId');
    const navigate = useNavigate(); // Initialize navigate

    const categories = ['Technology', 'Health', 'Finance', 'Education', 'Travel'];

    const validateFields = () => {
        const newErrors = {};
        if (!formData.title.trim()) newErrors.title = 'Title is required.';
        if (!selectedCategory.trim()) newErrors.category = 'Category is required.';
        if (!editorRef.current.innerHTML.trim()) newErrors.content = 'Content is required.';
        setErrors(newErrors);
        return Object.keys(newErrors).length === 0;
    };

    const showPopupMessage = (message) => {
        setPopupMessage(message);
        setShowPopup(true);
        setTimeout(() => setShowPopup(false), 2000); // Hide popup after 2 seconds
    };

    const handleCategoryChange = (e) => {
        const categoryTitle = e.target.value;
        setSelectedCategory(categoryTitle);
        setIsCategorySaved(false);
    };

    const handleSaveCategory = async () => {
        const token = localStorage.getItem('jwtToken');
        if (!token) {
            console.error('No token found. Please log in.');
            return;
        }

        if (!selectedCategory || selectedCategory.trim().length < 5) {
            alert('Category title must be at least 5 characters long and cannot be blank.');
            return;
        }

        try {
            const response = await axios.post(
                `${base_url}/api/category`,
                {
                    cId: null, // Send cId as null for new category
                    categoryTitle: selectedCategory.trim(),
                },
                {
                    headers: {
                        'Content-Type': 'application/json',
                        Authorization: `Bearer ${token}`,
                    },
                }
            );
            setCategoryId(response.data.cid); // Update categoryId with the response
            setIsCategorySaved(true);
            setIsCategoryLocked(true); // Lock the dropdown after saving
            console.log('Category saved successfully:', response.data);
            showPopupMessage('Category saved successfully!');
        } catch (error) {
            console.error('Error saving category:', error.response?.data || error.message);
            showPopupMessage('Failed to save category. Please try again.');
        }
    };

    const handleUnlockCategory = () => {
        setIsCategoryLocked(false); // Unlock the dropdown
        setIsUpdateMode(true); // Enable update mode
    };

    const handleUpdateCategory = async () => {
        const token = localStorage.getItem('jwtToken');
        if (!token) {
            console.error('No token found. Please log in.');
            return;
        }

        if (!selectedCategory || selectedCategory.trim().length < 5) {
            alert('Category title must be at least 5 characters long and cannot be blank.');
            return;
        }

        try {
            const response = await axios.put(
                `${base_url}/api/category/${categoryId}`,
                {
                    categoryTitle: selectedCategory.trim(),
                },
                {
                    headers: {
                        'Content-Type': 'application/json',
                        Authorization: `Bearer ${token}`,
                    },
                }
            );
            console.log('Category updated successfully:', response.data);
            showPopupMessage('Category updated successfully!');
            setIsCategoryLocked(true); // Lock the dropdown after update
            setIsUpdateMode(false); // Exit update mode
        } catch (error) {
            console.error('Error updating category:', error.response?.data || error.message);
            showPopupMessage('Failed to update category. Please try again.');
        }
    };

    const handleSaveBlog = async () => {
        if (!validateFields()) return;

        const token = localStorage.getItem('jwtToken');
        if (!token) {
            console.error('No token found. Please log in.');
            return;
        }

        if (!userId || !categoryId) {
            console.error('User ID or Category ID is missing.');
            return;
        }

        const blogData = {
            title: formData.title,
            content: formData.content,
        };

        try {
            const response = await axios.post(
                `${base_url}/api/user/${userId}/category/${categoryId}/posts`, // Use the correct endpoint
                blogData,
                {
                    headers: {
                        'Content-Type': 'application/json',
                        Authorization: `Bearer ${token}`, // Include the Bearer token
                    },
                }
            );
            console.log('Blog saved successfully:', response.data);
            setPostId(response.data.pid); // Save the post ID
            setIsBlogSaved(true); // Mark the blog as saved
            showPopupMessage('Blog saved successfully! You can now upload an image.');
        } catch (error) {
            console.error('Error saving blog:', error.response?.data || error.message);
            showPopupMessage('Failed to save blog. Please try again.');
        }
    };

    const handleImageUpload = async () => {
        if (!selectedImage) {
            alert('Please select a JPEG image first.');
            return;
        }

        const formData = new FormData();
        formData.append('image', selectedImage);

        try {
            const token = localStorage.getItem('jwtToken'); // Ensure token is included
            const response = await axios.post(
                `${base_url}/api/post/image/upload/${postId}`,
                formData,
                {
                    headers: {
                        'Content-Type': 'multipart/form-data',
                        Authorization: `Bearer ${token}`, // Add Authorization header
                    },
                }
            );
            console.log('Image uploaded successfully:', response.data);
            showPopupMessage('Image uploaded successfully!');
            navigate(`/posts/${postId}`); // Redirect to the home page after uploading the image
        } catch (error) {
            console.error('Error uploading image:', error.response?.data || error.message);
            showPopupMessage('Failed to upload image. Please try again.');
        }
    };

    const sanitizeContent = (content) => {
        const tempDiv = document.createElement('div');
        tempDiv.textContent = content; // Escape special characters
        return tempDiv.innerHTML; // Return sanitized content
    };

    const handleContentPaste = (e) => {
        e.preventDefault(); // Prevent default paste behavior
        const pastedContent = e.clipboardData.getData('text/plain'); // Get plain text from clipboard
        const sanitizedContent = sanitizeContent(pastedContent); // Sanitize the pasted content

        // Safely update the content using React's state
        setFormData((prevFormData) => ({
            ...prevFormData,
            content: prevFormData.content + sanitizedContent,
        }));
    };

    const handleContentInput = () => {
        // Update the state when the user types in the content field
        setFormData((prevFormData) => ({
            ...prevFormData,
            content: editorRef.current.innerHTML,
        }));
    };

    return (
        <div className="create-blog-container">
            <h1>Create Blog</h1>
            <form onSubmit={(e) => {
                e.preventDefault();
                handleSaveBlog();
            }} className="create-blog-form">
                <div className="form-group">
                    <label>Title:</label>
                    <input
                        type="text"
                        name="title"
                        value={formData.title}
                        onChange={(e) => setFormData({ ...formData, title: e.target.value })}
                        placeholder="Enter blog title"
                        required
                        disabled={isBlogSaved} // Disable field after blog is saved
                    />
                    {errors.title && <p className="error-message">{errors.title}</p>}
                </div>
                <div className="form-group">
                    <label>Category:</label>
                    <select
                        name="categoryTitle"
                        value={selectedCategory}
                        onChange={handleCategoryChange}
                        className="filter-dropdown"
                        required
                        disabled={isCategoryLocked || isBlogSaved} // Lock dropdown if category is locked or blog is saved
                    >
                        <option value="" disabled>Select a category</option>
                        {categories.map((category, index) => (
                            <option key={index} value={category}>
                                {category}
                            </option>
                        ))}
                    </select>
                    {errors.category && <p className="error-message">{errors.category}</p>}
                    {!isCategoryLocked && !isUpdateMode && !isBlogSaved && (
                        <button
                            type="button"
                            onClick={handleSaveCategory}
                            className="save-category-btn"
                        >
                            Save Category
                        </button>
                    )}
                    {isCategoryLocked && !isUpdateMode && (
                        <button
                            type="button"
                            onClick={handleUnlockCategory}
                            className="edit-category-btn"
                        >
                            Change Category
                        </button>
                    )}
                    {isUpdateMode && (
                        <button
                            type="button"
                            onClick={handleUpdateCategory}
                            className="save-category-btn"
                        >
                            Update Category
                        </button>
                    )}
                </div>
                <div className="form-group">
                    <label>Content:</label>
                    <div
                        ref={editorRef}
                        name="content"
                        className="description-editor"
                        contentEditable={!isBlogSaved} // Disable editor after blog is saved
                        onInput={handleContentInput} // Handle user input
                        onPaste={handleContentPaste} // Handle paste event
                        placeholder="Write content here..."
                    >
                        {formData.content} {/* Display the content from state */}
                    </div>
                    {errors.content && <p className="error-message">{errors.content}</p>}
                </div>
                <div className="form-group">
                    {!isBlogSaved && (
                        <button type="submit" className="save-blog-btn">Save</button>
                    )}
                    {isBlogSaved && (
                        <div className="form-group">
                            <label>Upload Image (JPEG only):</label>
                            <input
                                type="file"
                                accept="image/jpeg"
                                onChange={(e) => setSelectedImage(e.target.files[0])}
                                className="upload-image-input"
                            />
                            {selectedImage && (
                                <button
                                    type="button"
                                    onClick={handleImageUpload}
                                    className="upload-image-btn styled-upload-btn"
                                >
                                    Upload
                                </button>
                            )}
                        </div>
                    )}
                </div>
            </form>
            {showPopup && (
                <div className="popup top-center-popup">
                    <p>{popupMessage}</p>
                </div>
            )}
        </div>
    );
};

export default CreateBlog;
