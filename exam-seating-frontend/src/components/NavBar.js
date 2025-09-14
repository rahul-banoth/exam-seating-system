// src/components/NavBar.jsx
import React from "react";
import { useNavigate } from "react-router-dom";

export default function NavBar() {
  const navigate = useNavigate();
  const btnStyle = {
    padding: "6px 12px",
    borderRadius: "4px",
    border: "none",
    cursor: "pointer",
    backgroundColor: "white",
    color: "#007bff",
    fontWeight: "bold"
  };

  return (
    <div
      style={{
        display: "flex",
        justifyContent: "left",
        gap: "20px",
        padding: "10px",
        backgroundColor: "#007bff",
        borderRadius: "5px",
        marginBottom: "20px",
      }}
    >
      <button onClick={() => navigate("/")} style={btnStyle}>Home</button>
      <button onClick={() => navigate("/student/login")} style={btnStyle}>Student</button>
      <button onClick={() => navigate("/admin/login")} style={btnStyle}>Admin</button>
    </div>
  );
}
