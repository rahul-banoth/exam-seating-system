/*// src/pages/StudentLogin.jsx
import React, { useState } from "react";
import { useNavigate, Link } from "react-router-dom";

export default function StudentLogin() {
  const [rollNo, setRollNo] = useState("");
  const navigate = useNavigate();

  const handleLogin = async () => {
    try {
		const res = await fetch(
		  `http://localhost:8088/api/students/rollno/${rollNo}`
		);
      if (!res.ok) {
        alert("Login failed! Student not found.");
        return;
      }
      const student = await res.json();
      localStorage.setItem("student", JSON.stringify(student));
    navigate("/student-profile");
    } catch (error) {
      alert("Error: " + error.message);
    }
  };

  return (
    <div style={{ textAlign: "center", marginTop: "40px" }}>
      <h2>Student Login (by roll no)</h2>
      <input
        type="text"
        placeholder="Enter roll number"
        value={rollNo}
        onChange={(e) => setRollNo(e.target.value)}
      />
      <br />
      <button onClick={handleLogin}>Login</button>
      <br />
      <p>
        Don’t have an account?{" "}
        <Link to="/student/register">Register Student</Link>
      </p>
    </div>
  );
}
*/
// src/pages/StudentLogin.jsx
import React, { useState } from "react";
import { useNavigate, Link } from "react-router-dom";

export default function StudentLogin() {
  const [rollNo, setRollNo] = useState("");
  const navigate = useNavigate();

  const handleLogin = async () => {
    try {
		const res = await fetch(
		  `http://localhost:8088/api/students/rollno/${rollNo}`
		);
      if (!res.ok) {
        alert("Login failed! Student not found.");
        return;
      }
      const student = await res.json();
      localStorage.setItem("student", JSON.stringify(student));
      navigate("/student-profile");
    } catch (error) {
      alert("Error: " + error.message);
    }
  };

  return (
    <div
      style={{
        display: "flex",
        flexDirection: "column",
        alignItems: "center",
        justifyContent: "center",
        height: "65vh",
        backgroundColor: "#f0f4f8",
        padding: "20px",
        borderRadius: "10px",
        boxShadow: "0px 4px 10px rgba(0,0,0,0.1)",
        width: "350px",
        margin: "50px auto",
        fontFamily: "Arial, sans-serif"
      }}
    >
      <h2 style={{ marginBottom: "20px", color: "#333" }}>
        Student Login (by roll no)
      </h2>
      <input
        type="text"
        placeholder="Enter roll number"
        value={rollNo}
        onChange={(e) => setRollNo(e.target.value)}
        style={{
          padding: "10px",
          marginBottom: "20px",
          borderRadius: "5px",
          border: "1px solid #ccc",
          width: "80%",
          fontSize: "16px"
        }}
      />
      <button
        onClick={handleLogin}
        style={{
          padding: "10px 15px",
          borderRadius: "5px",
          border: "none",
          backgroundColor: "#007bff",
          color: "#fff",
          fontSize: "16px",
          cursor: "pointer",
          transition: "background-color 0.3s"
        }}
        onMouseOver={(e) => (e.target.style.backgroundColor = "#0056b3")}
        onMouseOut={(e) => (e.target.style.backgroundColor = "#007bff")}
      >
        Login
      </button>
      <p style={{ marginTop: "20px", color: "#555" }}>
        Don’t have an account? <Link to="/student/register">Register Student</Link>
      </p>
    </div>
  );
}
