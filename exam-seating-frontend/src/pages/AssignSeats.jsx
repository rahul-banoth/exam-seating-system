// src/pages/AssignSeats.jsx
/*
import React, { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function AssignSeats() {
  const navigate = useNavigate();
  const [examId, setExamId] = useState("");
  const [examType, setExamType] = useState("");
  const [start, setStart] = useState("");
  const [end, setEnd] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [success, setSuccess] = useState("");

  const handleAllot = async () => {
    setError("");
    setSuccess("");

    if (!examId.trim() || !examType.trim() || !start.trim() || !end.trim()) {
      setError("All fields are required.");
      return;
    }

    setLoading(true);
    try {
      const res = await fetch(
        `http://localhost:8088/api/seats/auto-assign?examId=${examId}&examType=${encodeURIComponent(
          examType
        )}&start=${start}&end=${end}`,
        { method: "POST" }
      );

      if (!res.ok) {
        const errData = await res.json().catch(() => ({}));
        throw new Error(errData.message || "Failed to assign seats");
      }

      setSuccess("Seats assigned successfully!");
      setTimeout(() => navigate("/admin/dashboard"), 1500); // Redirect after 1.5 sec
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div
      style={{
        maxWidth: "500px",
        margin: "50px auto",
        padding: "30px",
        backgroundColor: "#f0f4f8",
        borderRadius: "10px",
        boxShadow: "0px 4px 15px rgba(0,0,0,0.1)",
        fontFamily: "Arial, sans-serif",
      }}
    >
      <h2 style={{ textAlign: "center", color: "#333", marginBottom: "20px" }}>
        Assign Seats to Students
      </h2>

      <input
        type="text"
        placeholder="Exam ID (e.g., 2)"
        value={examId}
        onChange={(e) => setExamId(e.target.value)}
        style={inputStyle}
      />
      <input
        type="text"
        placeholder="Exam Type (e.g., Midterm / Sem)"
        value={examType}
        onChange={(e) => setExamType(e.target.value)}
        style={inputStyle}
      />
      <input
        type="datetime-local"
        placeholder="Start Exam"
        value={start}
        onChange={(e) => setStart(e.target.value)}
        style={inputStyle}
      />
      <input
        type="datetime-local"
        placeholder="End Exam"
        value={end}
        onChange={(e) => setEnd(e.target.value)}
        style={inputStyle}
      />

      <button
        onClick={handleAllot}
        disabled={loading}
        style={{
          ...buttonStyle,
          backgroundColor: "#007bff",
          marginTop: "15px",
          width: "100%",
        }}
      >
        {loading ? "Assigning..." : "Allot Seats"}
      </button>

      {error && <div style={{ color: "red", marginTop: "15px" }}>{error}</div>}
      {success && <div style={{ color: "green", marginTop: "15px" }}>{success}</div>}
    </div>
  );
}

// Reusable inline styles
const inputStyle = {
  width: "100%",
  padding: "10px",
  margin: "10px 0",
  borderRadius: "5px",
  border: "1px solid #ccc",
  fontSize: "16px",
  boxSizing: "border-box",
};

const buttonStyle = {
  padding: "12px",
  borderRadius: "5px",
  border: "none",
  color: "#fff",
  fontSize: "16px",
  cursor: "pointer",
};
*/

// src/pages/AssignSeats.jsx

import React, { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function AssignSeats() {
  const navigate = useNavigate();
  const [examId, setExamId] = useState("");
  const [examType, setExamType] = useState("");
  const [start, setStart] = useState("");
  const [end, setEnd] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [success, setSuccess] = useState("");

  const handleAllot = async () => {
    setError("");
    setSuccess("");

    if (!examId.trim() || !examType.trim() || !start.trim() || !end.trim()) {
      setError("All fields are required.");
      return;
    }

    setLoading(true);
    try {
      const res = await fetch(
        `http://localhost:8088/api/admin/auto-assign?examId=${examId}&examType=${encodeURIComponent(
          examType
        )}&start=${start}&end=${end}`,
        { method: "POST" }
      );

      if (!res.ok) {
        const errData = await res.json().catch(() => ({}));
        throw new Error(errData.message || "Failed to assign seats");
      }

      setSuccess("Seats assigned successfully!");
      setTimeout(() => navigate("/admin/dashboard"), 1500); // Redirect after 1.5 sec
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  const handleBack = () => {
    navigate("/admin/dashboard");
  };

  return (
    <div
      style={{
        maxWidth: "500px",
        margin: "50px auto",
        padding: "30px",
        backgroundColor: "#f0f4f8",
        borderRadius: "10px",
        boxShadow: "0px 4px 15px rgba(0,0,0,0.1)",
        fontFamily: "Arial, sans-serif",
      }}
    >
      <h2 style={{ textAlign: "center", color: "#333", marginBottom: "20px" }}>
        Assign Seats to Students
      </h2>

      <input
        type="text"
        placeholder="Exam ID (e.g., 2)"
        value={examId}
        onChange={(e) => setExamId(e.target.value)}
        style={inputStyle}
      />
      <input
        type="text"
        placeholder="Exam Type (e.g., Midterm / Sem)"
        value={examType}
        onChange={(e) => setExamType(e.target.value)}
        style={inputStyle}
      />
      <input
        type="datetime-local"
        placeholder="Start Exam"
        value={start}
        onChange={(e) => setStart(e.target.value)}
        style={inputStyle}
      />
      <input
        type="datetime-local"
        placeholder="End Exam"
        value={end}
        onChange={(e) => setEnd(e.target.value)}
        style={inputStyle}
      />

      <button
        onClick={handleAllot}
        disabled={loading}
        style={{
          ...buttonStyle,
          backgroundColor: "#007bff",
          marginTop: "15px",
          width: "100%",
        }}
      >
        {loading ? "Assigning..." : "Allot Seats"}
      </button>

      {/* Back to Dashboard button */}
      <button
        onClick={handleBack}
        style={{
          ...buttonStyle,
          backgroundColor: "#6c757d",
          marginTop: "10px",
          width: "100%",
        }}
      >
        Back to Dashboard
      </button>

      {error && <div style={{ color: "red", marginTop: "15px" }}>{error}</div>}
      {success && <div style={{ color: "green", marginTop: "15px" }}>{success}</div>}
    </div>
  );
}

// Reusable inline styles
const inputStyle = {
  width: "100%",
  padding: "10px",
  margin: "10px 0",
  borderRadius: "5px",
  border: "1px solid #ccc",
  fontSize: "16px",
  boxSizing: "border-box",
};

const buttonStyle = {
  padding: "12px",
  borderRadius: "5px",
  border: "none",
  color: "#fff",
  fontSize: "16px",
  cursor: "pointer",
};
