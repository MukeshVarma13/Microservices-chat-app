import React from "react";
import { Navigate, Route, Routes } from "react-router";
import LoginPage from "./pages/LoginPage";
import SignUpPage from "./pages/SignUpPage";
import ChatApp from "./pages/ChatApp";
import ProfilePage from "./pages/ProfilePage";
import JoinChat from "./components/JoinChat";
import WebSocket from "./context/WebSocket";

const App = () => {
  return (
    <div className="min-h-screen bg-[#1D1C21] text-gray-200">
      <Routes>
        {/* Default to Login */}
        <Route path="/" element={<Navigate to="/login" />} />
        <Route path="/login" element={<LoginPage />} />
        <Route path="/signup" element={<SignUpPage />} />
        <Route path="/chat" element={<ChatApp />} />
        <Route path="/profile" element={<ProfilePage />} />
        <Route path="/join-group" element={<JoinChat />} />
        <Route path="/test" element={<WebSocket />} />
      </Routes>
    </div>
  );
};

export default App;
