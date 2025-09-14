/*import React, { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";

export default function StudentProfile() {
  const [student, setStudent] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    const saved = JSON.parse(localStorage.getItem("student"));
    if (saved) {
      setStudent(saved);
    }
  }, []);

  const handleDelete = async () => {
    try {
      const response = await fetch(`http://localhost:8088/api/students/${student.id}`, {
        method: "DELETE",
      });
      if (response.ok) {
        alert("Profile deleted!");
        localStorage.removeItem("student");
        setStudent(null);
      }
    } catch (error) {
      console.error("Error deleting student:", error);
    }
  };

  if (!student) return <p>No student logged in</p>;

  return (
    <div className="p-6">
      <h2 className="text-xl font-bold mb-4">Student Profile</h2>
      <table className="table-auto border-collapse border border-gray-400 w-full mb-4">
        <thead>
          <tr className="bg-gray-200">
            <th className="border p-2">Name</th>
            <th className="border p-2">Roll No</th>
            <th className="border p-2">Section</th>
            <th className="border p-2">Branch</th>
            <th className="border p-2">Year</th>
            <th className="border p-2">Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td className="border p-2">{student.name}</td>
            <td className="border p-2">{student.rollNo}</td>
            <td className="border p-2">{student.section}</td>
            <td className="border p-2">{student.branch}</td>
            <td className="border p-2">{student.year}</td>
            <td className="border p-2">
              <button
                className="bg-yellow-500 text-white px-4 py-1 m-1 rounded"
                onClick={() => navigate("/update-student", { state: student })}
              >
                Update
              </button>
              <button
                className="bg-red-500 text-white px-4 py-1 m-1 rounded"
                onClick={handleDelete}
              >
                Delete
              </button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  );
}
*/
/*
import React, { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";

export default function StudentProfile() {
  const [student, setStudent] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    const saved = JSON.parse(localStorage.getItem("student"));
    if (saved) {
      setStudent(saved);
    }
  }, []);

  const handleDelete = async () => {
    try {
      const response = await fetch(`http://localhost:8088/api/students/${student.id}`, {
        method: "DELETE",
      });
      if (response.ok) {
        alert("Profile deleted!");
        localStorage.removeItem("student");
        setStudent(null);
      }
    } catch (error) {
      console.error("Error deleting student:", error);
    }
  };

  if (!student)
    return <p style={{ textAlign: "center", marginTop: "20px", color: "#555" }}>No student logged in</p>;

  // Basic CSS styles
  const tableStyle = {
    width: "80%",
    margin: "20px auto",
    borderCollapse: "collapse",
    boxShadow: "0 0 10px rgba(0,0,0,0.1)"
  };

  const thStyle = {
    border: "1px solid #ddd",
    padding: "10px",
    backgroundColor: "#4CAF50",
    color: "white",
    textAlign: "left"
  };

  const tdStyle = {
    border: "1px solid #ddd",
    padding: "10px"
  };

  const buttonStyle = {
    padding: "6px 12px",
    margin: "0 5px",
    border: "none",
    borderRadius: "4px",
    color: "white",
    cursor: "pointer"
  };

  const updateButtonStyle = { ...buttonStyle, backgroundColor: "#FFA500" };
  const deleteButtonStyle = { ...buttonStyle, backgroundColor: "#FF4500" };

  return (
    <div>
      <h2 style={{ textAlign: "center", color: "#333", marginTop: "20px" }}>Student Profile</h2>
      <table style={tableStyle}>
        <thead>
          <tr>
            <th style={thStyle}>Name</th>
            <th style={thStyle}>Roll No</th>
            <th style={thStyle}>Section</th>
            <th style={thStyle}>Branch</th>
            <th style={thStyle}>Year</th>
            <th style={thStyle}>Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td style={tdStyle}>{student.name}</td>
            <td style={tdStyle}>{student.rollNo}</td>
            <td style={tdStyle}>{student.section}</td>
            <td style={tdStyle}>{student.branch}</td>
            <td style={tdStyle}>{student.year}</td>
            <td style={tdStyle}>
              <button
                style={updateButtonStyle}
                onClick={() => navigate("/update-student", { state: student })}
              >
                Update
              </button>
              <button
                style={deleteButtonStyle}
                onClick={handleDelete}
              >
                Delete
              </button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  );
}
*/

import React, { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";

export default function StudentProfile() {
  const [student, setStudent] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    const saved = JSON.parse(localStorage.getItem("student"));
    if (saved) {
      setStudent(saved);
    }
  }, []);

  if (!student)
    return (
      <p style={{ textAlign: "center", marginTop: "20px", color: "#555" }}>
        No student logged in
      </p>
    );

  // Basic CSS styles
  const tableStyle = {
    width: "80%",
    margin: "20px auto",
    borderCollapse: "collapse",
    boxShadow: "0 0 10px rgba(0,0,0,0.1)",
  };

  const thStyle = {
    border: "1px solid #ddd",
    padding: "10px",
    backgroundColor: "#4CAF50",
    color: "white",
    textAlign: "left",
  };

  const tdStyle = {
    border: "1px solid #ddd",
    padding: "10px",
  };

  const buttonStyle = {
    padding: "6px 12px",
    margin: "0 5px",
    border: "none",
    borderRadius: "4px",
    color: "white",
    cursor: "pointer",
  };

  const updateButtonStyle = { ...buttonStyle, backgroundColor: "#FFA500" };
  const logoutButtonStyle = { ...buttonStyle, backgroundColor: "#f44336" };

  const handleLogout = () => {
    localStorage.removeItem("student");
    navigate("/student/login");
  };

  return (
    <div>
      <h2 style={{ textAlign: "center", color: "#333", marginTop: "20px" }}>
        Student Profile
      </h2>

      {/* Logout button aligned to the right */}
      <div style={{ width: "80%", margin: "0 auto", textAlign: "right" }}>
        <button style={logoutButtonStyle} onClick={handleLogout}>
          Logout
        </button>
      </div>

      <table style={tableStyle}>
        <thead>
          <tr>
            <th style={thStyle}>Name</th>
            <th style={thStyle}>Roll No</th>
            <th style={thStyle}>Section</th>
            <th style={thStyle}>Branch</th>
            <th style={thStyle}>Year</th>
            <th style={thStyle}>Action</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td style={tdStyle}>{student.name}</td>
            <td style={tdStyle}>{student.rollNo}</td>
            <td style={tdStyle}>{student.section}</td>
            <td style={tdStyle}>{student.branch}</td>
            <td style={tdStyle}>{student.year}</td>
            <td style={tdStyle}>
              <button
                style={updateButtonStyle}
                onClick={() => navigate("/update-student", { state: student })}
              >
                Update
              </button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  );
}
