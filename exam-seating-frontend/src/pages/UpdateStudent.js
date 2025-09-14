/*
import React, { useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";

export default function UpdateStudent() {
  const location = useLocation();
  const navigate = useNavigate();
  const studentData = location.state; // data passed from StudentProfile
  const [form, setForm] = useState(studentData || {});

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleUpdate = async () => {
    try {
      const response = await fetch(
        `http://localhost:8088/api/students/update/rollno/${form.rollNo}`,
        {
          method: "PUT",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify(form),
        }
      );
      if (response.ok) {
        alert("Profile updated successfully!");
        localStorage.setItem("student", JSON.stringify(form));
        navigate("/student-profile"); // go back to profile
      } else {
        alert("Failed to update profile");
      }
    } catch (error) {
      console.error("Error updating student:", error);
    }
  };

  return (
    <div className="p-6">
      <h2 className="text-xl font-bold mb-4">Update Student</h2>
      <div className="flex flex-col space-y-2">
        <input className="border p-2" name="name" value={form.name} onChange={handleChange} />
        
        <input className="border p-2" name="section" value={form.section} onChange={handleChange} />
        <input className="border p-2" name="branch" value={form.branch} onChange={handleChange} />
        <input className="border p-2" name="year" type="number" value={form.year} onChange={handleChange} />
      </div>
      <div className="mt-4">
        <button
          className="bg-green-600 text-white px-4 py-2 m-2 rounded"
          onClick={handleUpdate}
        >
          Update Details
        </button>
        <button
          className="bg-gray-500 text-white px-4 py-2 m-2 rounded"
          onClick={() => navigate("/student-profile")}
        >
          Back to Profile
        </button>
      </div>
    </div>
  );
}
*/


import React, { useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";

export default function UpdateStudent() {
  const location = useLocation();
  const navigate = useNavigate();
  const studentData = location.state; // data passed from StudentProfile
  const [form, setForm] = useState(studentData || {});

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleUpdate = async () => {
    try {
      const response = await fetch(
        `http://localhost:8088/api/students/update/rollno/${form.rollNo}`,
        {
          method: "PUT",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify(form),
        }
      );
      if (response.ok) {
        alert("Profile updated successfully!");
        localStorage.setItem("student", JSON.stringify(form));
        navigate("/student-profile"); // go back to profile
      } else {
        alert("Failed to update profile");
      }
    } catch (error) {
      console.error("Error updating student:", error);
    }
  };

  // Inline CSS styles
  const containerStyle = { width: "400px", margin: "40px auto", fontFamily: "Arial, sans-serif" };
  const headingStyle = { textAlign: "center", color: "#333", marginBottom: "20px" };
  const inputStyle = { width: "100%", padding: "8px", margin: "8px 0", border: "1px solid #ccc", borderRadius: "4px" };
  const buttonStyle = { padding: "8px 16px", margin: "10px 5px", border: "none", borderRadius: "4px", cursor: "pointer", color: "white" };
  const updateButtonStyle = { ...buttonStyle, backgroundColor: "#28a745" };
  

  return (
    <div style={containerStyle}>
      <h2 style={headingStyle}>Update Student</h2>
      <div>
        <input
          style={inputStyle}
          placeholder="Name"
          name="name"
          value={form.name}
          onChange={handleChange}
        />
        <input
          style={inputStyle}
          placeholder="Section"
          name="section"
          value={form.section}
          onChange={handleChange}
        />
        <input
          style={inputStyle}
          placeholder="Branch"
          name="branch"
          value={form.branch}
          onChange={handleChange}
        />
        <input
          style={inputStyle}
          placeholder="Year"
          name="year"
          type="number"
          value={form.year}
          onChange={handleChange}
        />
      </div>
      <div style={{ textAlign: "center", marginTop: "20px" }}>
        <button style={updateButtonStyle} onClick={handleUpdate}>
          Update Details
        </button>
     
      </div>
    </div>
  );
}
