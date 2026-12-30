import { BrowserRouter, Routes, Route, Link } from "react-router-dom";
import Home from "./Home";
import React from "react";
import Student from "./Student";
import Courses from "./Courses";
import About from "./About";
import Login from "./Login";
import Logout from "./Logout";
import StudentDashboard from "./StudentDashboard";
import ProtectedRoute from "./ProtectedRoute";
import { AuthProvider, useAuth } from "./AuthContext";

function Navigation() {
  const { isAuthenticated } = useAuth();

  return (
    <nav>
      <Link to="/">Home</Link> |{" "}
      <Link to="/student">Student</Link> |{" "}
      <Link to="/courses">Courses</Link> |{" "}
      <Link to="/about">About</Link> |{" "}
      <Link to="/dashboard">Dashboard</Link> |{" "}
      <Link to="/login">Login</Link>
      {isAuthenticated && <> | <Logout /></>}
    </nav>
  );
}

function AppContent() {
  return (
    <>
      <Navigation />
      <hr />

      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/student" element={<Student />} />
        <Route path="/courses" element={<Courses />} />
        <Route path="/about" element={<About />} />
        <Route path="/login" element={<Login />} />
        <Route
          path="/dashboard"
          element={
            <ProtectedRoute>
              <StudentDashboard />
            </ProtectedRoute>
          }
        />
      </Routes>
    </>
  );
}

function Day19Practice() {
  return (
    <AuthProvider>
      <BrowserRouter>
        <h1>Day 19 - Context API and React Router</h1>
        <AppContent />
      </BrowserRouter>
    </AuthProvider>
  );
}

export default Day19Practice;
