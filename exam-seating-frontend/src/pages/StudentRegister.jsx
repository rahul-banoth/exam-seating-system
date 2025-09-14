// src/pages/StudentRegister.jsx
/*import React, { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function StudentRegister() {
  const [formData, setFormData] = useState({
    name: "",
    rollNo: "",
    section: "",
    branch: "",
    year: ""
  });
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const res = await fetch("http://localhost:8088/api/students/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(formData),
      });
      if (res.ok) {
        alert("Student registered successfully!");
        navigate("/student/login"); // go back to login
      } else {
        alert("Failed to register student.");
      }
    } catch (error) {
      alert("Error: " + error.message);
    }
  };

  return (
    <div style={{ textAlign: "center", marginTop: "40px" }}>
      <h2>Student Registration</h2>
      <form onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder="Name"
          value={formData.name}
          onChange={(e) => setFormData({ ...formData, name: e.target.value })}
          required
        />
        <br />
        <input
          type="text"
          placeholder="Roll No"
          value={formData.rollNo}
          onChange={(e) => setFormData({ ...formData, rollNo: e.target.value })}
          required
        />
        <br />
        <input
          type="text"
          placeholder="Section"
          value={formData.section}
          onChange={(e) => setFormData({ ...formData, section: e.target.value })}
          required
        />
        <br />
        <input
          type="text"
          placeholder="Branch"
          value={formData.branch}
          onChange={(e) => setFormData({ ...formData, branch: e.target.value })}
          required
        />
        <br />
        <input
          type="number"
          placeholder="Year"
          value={formData.year}
          onChange={(e) => setFormData({ ...formData, year: e.target.value })}
          required
        />
        <br />
        <button type="submit">Register</button>
      </form>
      <br />
      <button onClick={() => navigate("/student/login")}>Back to Login</button>
    </div>
  );
}
*/
// src/pages/StudentRegister.jsx
import React, { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function StudentRegister() {
  const [formData, setFormData] = useState({
    name: "",
    rollNo: "",
    section: "",
    branch: "",
    year: ""
  });
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const res = await fetch("http://localhost:8088/api/students/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(formData),
      });
      if (res.ok) {
        alert("Student registered successfully!");
        navigate("/student/login"); // go back to login
      } else {
        alert("Failed to register student.");
      }
    } catch (error) {
      alert("Error: " + error.message);
    }
  };

  const containerStyle = {
    maxWidth: "350px",
    margin: "50px auto",
    padding: "30px",
    border: "1px solid #ddd",
    borderRadius: "8px",
    boxShadow: "0 0 10px rgba(0,0,0,0.1)",
    backgroundColor: "#f9f9f9",
    textAlign: "center"
  };

  const inputStyle = {
    width: "90%",
    padding: "10px",
    margin: "10px 0",
    border: "1px solid #ccc",
    borderRadius: "4px",
    fontSize: "16px"
  };

  const buttonStyle = {
    padding: "10px 20px",
    margin: "10px 5px",
    border: "none",
    borderRadius: "4px",
    backgroundColor: "#4CAF50",
    color: "white",
    fontSize: "16px",
    cursor: "pointer"
  };

  return (
    <div style={containerStyle}>
      <h2 style={{ marginBottom: "20px", color: "#333" }}>Student Registration</h2>
      <form onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder="Name"
          value={formData.name}
          onChange={(e) => setFormData({ ...formData, name: e.target.value })}
          style={inputStyle}
          required
        />
        <br />
        <input
          type="text"
          placeholder="Roll No"
          value={formData.rollNo}
          onChange={(e) => setFormData({ ...formData, rollNo: e.target.value })}
          style={inputStyle}
          required
        />
        <br />
        <input
          type="text"
          placeholder="Section"
          value={formData.section}
          onChange={(e) => setFormData({ ...formData, section: e.target.value })}
          style={inputStyle}
          required
        />
        <br />
        <input
          type="text"
          placeholder="Branch"
          value={formData.branch}
          onChange={(e) => setFormData({ ...formData, branch: e.target.value })}
          style={inputStyle}
          required
        />
        <br />
        <input
          type="number"
          placeholder="Year"
          value={formData.year}
          onChange={(e) => setFormData({ ...formData, year: e.target.value })}
          style={inputStyle}
          required
        />
        <br />
        <button type="submit" style={buttonStyle}>Register</button>
      </form>
    </div>
  );
}
