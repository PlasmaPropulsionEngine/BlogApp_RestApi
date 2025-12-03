import React, { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import axios from 'axios';
import '../style/style.css'; // Use centralized styles
import base_url from '../api/services';

const SinglePostPage = () => {
    const { postId } = useParams(); // Get the post ID from the URL
    const [post, setPost] = useState(null);
    const [newComment, setNewComment] = useState('');
    const [loading, setLoading] = useState(true); // Add loading state
    const [error, setError] = useState(null); // Add error state
    const [isAuthenticated, setIsAuthenticated] = useState(false);
    const [loggedInUser, setLoggedInUser] = useState(''); // Store the logged-in user's name

    useEffect(() => {
        const jwtToken = localStorage.getItem('jwtToken');
        const username = localStorage.getItem('name'); // Retrieve the logged-in user's name
        setIsAuthenticated(!!jwtToken); // Check if the user is logged in
        setLoggedInUser(username || ''); // Set the logged-in user's name

        setLoading(true); // Set loading to true before fetching data
        setError(null); // Reset error state

        // Fetch post details
        axios.get(`${base_url}/api/posts/${postId}`)
            .then((response) => {
                setPost(response.data); // Set the post data
                setLoading(false); // Set loading to false after data is fetched
            })
            .catch((error) => {
                console.error('Error fetching post:', error);
                setError('Failed to load the post. Please try again later.'); // Set error message
                setLoading(false); // Set loading to false even if there's an error
            });
    }, [postId]);

    const handleCommentSubmit = () => {
        const jwtToken = localStorage.getItem('jwtToken');
        if (!jwtToken) {
            console.error('User is not logged in.');
            return;
        }

        axios.post(
            `${base_url}/api/post/${postId}/comments`,
            { content: newComment },
            {
                headers: {
                    'Content-Type': 'application/json',
                    Authorization: `Bearer ${jwtToken}`, // Ensure the correct Authorization header
                },
            }
        )
            .then((response) => {
                const newCommentData = response.data; // Use the backend response directly
                setPost((prevPost) => ({
                    ...prevPost,
                    comments: [...prevPost.comments, newCommentData], // Add the new comment to the post's comments
                }));
                setNewComment(''); // Clear the input field
            })
            .catch((error) => {
                console.error('Error submitting comment:', error.response?.data || error.message);
                setError('Failed to submit comment. Please try again later.');
            });
    };

    if (loading) {
        return <p className="loading-message">Loading post...</p>;
    }

    if (error) {
        return <p className="error-message">{error}</p>;
    }

    if (!post) {
        return <p className="error-message">Post not found. Please try again later.</p>;
    }

    return (
        <div className="single-post-container">
            <div className="single-post-card">
                <h1 className="single-post-title">{post.title}</h1>
                {post.imagename && ( // Check if the post has an image
                    <img
                        src={`${base_url}/api/post/image/${post.imagename}`} // Ensure the correct URL is used
                        alt="Post"
                        className="single-post-image"
                        style={{ width: '100%', height: 'auto', objectFit: 'cover' }} // Adjust image size
                        onError={(e) => { 
                            e.target.src = '/default-image.jpg'; // Fallback to a default image if the image fails to load
                            e.target.style.objectFit = 'contain'; // Adjust object fit for the fallback image
                        }}
                    />
                )}
                <p className="single-post-content">{post.content}</p>
                <p className="single-post-meta">
                    <strong>Category:</strong> {post.category.categoryTitle}
                </p>
                <p className="single-post-meta">
                    <strong>Author:</strong> {post.user.name}
                </p>
            </div>

            <div className="comments-section">
                <h2>Comments</h2>
                {post.comments && post.comments.length > 0 ? (
                    <div className="comments-list">
                        {post.comments.map((comment) => (
                            <div key={comment.commId} className="comment">
                                <p>{comment.content}</p>
                                <p>
                                    <strong>By:</strong> {comment.commentBy || 'Anonymous'}
                                </p>
                            </div>
                        ))}
                    </div>
                ) : (
                    <p>No comments yet. Be the first to comment!</p>
                )}

                {isAuthenticated && (
                    <div className="add-comment">
                        <textarea
                            className="comment-input"
                            placeholder="Write your comment here..."
                            value={newComment}
                            onChange={(e) => setNewComment(e.target.value)}
                        />
                        <button
                            className="add-comment-btn"
                            onClick={handleCommentSubmit}
                        >
                            Submit Comment
                        </button>
                    </div>
                )}
            </div>
        </div>
    );
};

export default SinglePostPage;
