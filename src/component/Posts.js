import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import axios from 'axios';
import '../style/style.css';
import base_url from '../api/services';

const Posts = () => {
    const [posts, setPosts] = useState([]);
    const [pageNumber, setPageNumber] = useState(0);
    const [totalPages, setTotalPages] = useState(0);
    const [loading, setLoading] = useState(false);
    const [searchTerm, setSearchTerm] = useState('');
    const [categories, setCategories] = useState(['All', 'Technology', 'Health', 'Finance', 'Education', 'Travel']); // Default categories
    const [selectedCategory, setSelectedCategory] = useState('All'); // Track selected category
    const navigate = useNavigate();

    useEffect(() => {
        if (selectedCategory === 'All') {
            fetchPosts(pageNumber);
        } else {
            fetchPostsByCategory(selectedCategory, pageNumber);
        }
    }, [pageNumber, selectedCategory]);

    const fetchPosts = (page) => {
        setLoading(true);
        axios.get(`${base_url}/api/posts`, {
            params: {
                pageNumber: page,
                pageSize: 5,
                sortBy: 'pId',
            },
        })
            .then((response) => {
                setPosts(response.data.content || []);
                setTotalPages(response.data.totalPages || 0);
                setLoading(false);
            })
            .catch((error) => {
                console.error('Error fetching posts:', error);
                setPosts([]);
                setLoading(false);
            });
    };

const fetchPostsByCategory = (categoryName, page) => {
    setLoading(true);

    axios.get(`${base_url}/api/post_category`, {
        params: {
            categoryName: categoryName,
            pageNumber: page,  // backend expects pageNumber
            pageSize: 5,       // you can change as needed
            sortBy: "pId"   // matches backend default/AppConstants
        },
    })
    .then((response) => {
        const data = response.data;

        setPosts(data.content || []);          // list of posts
        setTotalPages(data.totalPages || 0);   // number of pages
        setLoading(false);
    })
    .catch((error) => {
        console.error('Error fetching posts by category:', error);
        setPosts([]);
        setLoading(false);
    });
};


    const handleSearch = () => {
        if (!searchTerm.trim()) {
            setSelectedCategory('All'); // Reset to all posts if search term is empty
            fetchPosts(0);
            return;
        }

        setLoading(true);
        axios.get(`${base_url}/api/posts/search/${searchTerm}`)
            .then((response) => {
                setPosts(response.data || []);
                setTotalPages(0); // Disable pagination for search results
                setLoading(false);
            })
            .catch((error) => {
                console.error('Error searching posts:', error);
                setPosts([]);
                setLoading(false);
            });
    };

    const handlePostClick = (postId) => {
        navigate(`/posts/${postId}`);
    };

    const handlePageChange = (newPage) => {
        if (newPage >= 0 && newPage < totalPages) {
            setPageNumber(newPage);
        }
    };

    const handleCategoryChange = (e) => {
        setSelectedCategory(e.target.value);
        setPageNumber(0); // Reset to the first page when category changes
    };

    const handleCreatePost = () => {
        const jwtToken = localStorage.getItem('jwtToken'); // Check if the user is logged in
        if (jwtToken) {
            navigate('/create-blog'); // Redirect to CreateBlog component
        } else {
            navigate('/login'); // Redirect to Login component
        }
    };

    return (
        <div className="posts-layout">
            <div className="posts-left-section">
                <div className="form-group">
                    <label htmlFor="search">Search Posts:</label>
                    <input
                        type="text"
                        id="search"
                        className="search-box"
                        placeholder="Enter keyword..."
                        value={searchTerm}
                        onChange={(e) => setSearchTerm(e.target.value)}
                    />
                    <button onClick={handleSearch} className="search-btn">Search</button>
                </div>
                <div className="form-group">
                    <label htmlFor="category">Filter by Category:</label>
                    <select
                        id="category"
                        className="filter-dropdown"
                        value={selectedCategory}
                        onChange={handleCategoryChange}
                    >
                        {categories.map((category, index) => (
                            <option key={index} value={category}>
                                {category}
                            </option>
                        ))}
                    </select>
                </div>
                <button onClick={handleCreatePost} className="write-post-btn">Create Post</button>
            </div>
            <div className="posts-right-section">
                <div className="posts-cards-container">
                    {loading ? (
                        <p className="loading-message">Loading posts...</p>
                    ) : posts.length > 0 ? (
                        posts.map((post) => (
                            <div
                                key={post.pid}
                                className="post-card"
                                onClick={() => handlePostClick(post.pid)}
                            >
                                <h2 className="post-title">{post.title}</h2>
                                <p className="post-content">
                                    {post.content.length > 100 ? `${post.content.substring(0, 100)}...` : post.content}
                                </p>
                                <p className="post-meta">
                                    <strong>Category:</strong> {post.category.categoryTitle}
                                </p>
                            </div>
                        ))
                    ) : (
                        <p className="no-results-message">No posts found.</p>
                    )}
                </div>
                {totalPages > 1 && (
                    <div className="pagination">
                        <button
                            className="pagination-btn"
                            onClick={() => handlePageChange(pageNumber - 1)}
                            disabled={pageNumber === 0}
                        >
                            Previous
                        </button>
                        {[...Array(totalPages)].map((_, index) => (
                            <button
                                key={index}
                                className={`pagination-btn ${index === pageNumber ? 'active' : ''}`}
                                onClick={() => handlePageChange(index)}
                            >
                                {index + 1}
                            </button>
                        ))}
                        <button
                            className="pagination-btn"
                            onClick={() => handlePageChange(pageNumber + 1)}
                            disabled={pageNumber === totalPages - 1}
                        >
                            Next
                        </button>
                    </div>
                )}
            </div>
        </div>
    );
};

export default Posts;
