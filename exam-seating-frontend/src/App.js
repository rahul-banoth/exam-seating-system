/*
import React from "react";
import { Routes, Route } from "react-router-dom";
import NavBar from "./components/NavBar";
import Home from "./pages/Home";

import StudentRegister from "./pages/StudentRegister";
import StudentProfile from "./pages/StudentProfile"; 
//import StudentPage from "./pages/StudentPage";   // ✅ Correct import
import AdminLogin from "./pages/AdminLogin";
import AdminDashboard from "./pages/AdminDashboard";
import UpdateStudent from "./pages/UpdateStudent";
import StudentLogin from "./pages/StudentLogin"; 
export default function App() {
  return (
    <div>
      <NavBar />
      <div style={{ padding: 20 }}>
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/student/login" element={<StudentLogin />} />
          <Route path="/student/register" element={<StudentRegister />} />
     
          <Route path="/admin/login" element={<AdminLogin />} />
          <Route path="/admin/dashboard" element={<AdminDashboard />} />
          <Route path="/student-profile" element={<StudentProfile />} />
          <Route path="/update-student" element={<UpdateStudent />} />
        </Routes>
      </div>
    </div>
  );
}

*/


import React from "react";
import { Routes, Route } from "react-router-dom";
import NavBar from "./components/NavBar";
import Home from "./pages/Home";
import AdminExams from "./pages/AdminExams";
import StudentRegister from "./pages/StudentRegister";
import StudentProfile from "./pages/StudentProfile";
import AdminLogin from "./pages/AdminLogin";
import AdminDashboard from "./pages/AdminDashboard";
import UpdateStudent from "./pages/UpdateStudent";
import StudentLogin from "./pages/StudentLogin";
import AssignSeats from "./pages/AssignSeats"; 

export default function App() {
  return (
    <div>
      {/* ✅ NavBar is always visible */}
      <NavBar />  

      <div style={{ padding: 20 }}>
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/student/login" element={<StudentLogin />} />
          <Route path="/student/register" element={<StudentRegister />} />
          <Route path="/student-profile" element={<StudentProfile />} />
          <Route path="/update-student" element={<UpdateStudent />} />
          <Route path="/admin/exams" element={<AdminExams />} />
          <Route path="/admin/login" element={<AdminLogin />} />
          <Route path="/admin/assign-seats" element={<AssignSeats />} /> 
          <Route path="/admin/dashboard" element={<AdminDashboard />} />
        </Routes>
      </div>
    </div>
  );
}
