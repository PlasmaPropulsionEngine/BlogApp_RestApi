import React from 'react';
import { BrowserRouter as Router, Route, Routes } from 'react-router-dom';
import './style/style.css';
import Header from './component/Header';
import Register from './component/Register';
import Login from './component/Login';
import Posts from './component/Posts';
import SinglePostPage from './component/SinglePostPage';
import CreateBlog from './component/CreateBlog';
import Footer from './component/Footer';

function App() {
    return (
        <div className="App">
            <Router>
                <Header />
                <Routes>
                    <Route path="/" element={<Posts />} /> {/* Default route */}
                    <Route path="/posts" element={<Posts />} />
                    <Route path="/posts/:postId" element={<SinglePostPage />} />
                    <Route path="/create-blog" element={<CreateBlog />} />
                    <Route path="/register" element={<Register />} />
                    <Route path="/login" element={<Login />} />
                </Routes>
                <Footer />
            </Router>
        </div>
    );
}

export default App;
