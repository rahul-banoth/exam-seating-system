// src/pages/AdminExams.js
import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

export default function AdminExams() {
  const navigate = useNavigate();
  const [exams, setExams] = useState([]);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const [newExam, setNewExam] = useState({ examId: "", examName: "" });
  const [adding, setAdding] = useState(false);
  const [editingExamId, setEditingExamId] = useState(null);
  const [editExamData, setEditExamData] = useState({});

  // Fetch all exams
  const fetchExams = async () => {
    setLoading(true);
    setError("");
    try {
      const res = await fetch("http://localhost:8088/api/admin/exams", {
        headers: { "Content-Type": "application/json" },
      });
      if (!res.ok) throw new Error("Failed to fetch exams");
      const data = await res.json();
      setExams(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchExams();
  }, []);

  // Add Exam
  const handleAddExam = async () => {
    if (!newExam.examId || !newExam.examName) {
      alert("All fields are required!");
      return;
    }
    try {
      const res = await fetch("http://localhost:8088/api/admin/exams/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(newExam),
      });
      if (!res.ok) throw new Error("Failed to add exam");
      alert("Exam added successfully!");
      setNewExam({ examId: "", examName: "" });
      setAdding(false);
      fetchExams();
    } catch (err) {
      alert(err.message);
    }
  };

  // Start editing an exam
  const startEdit = (exam) => {
    setEditingExamId(exam.examId);
    setEditExamData({ ...exam });
  };

  // Update exam
  const handleUpdateExam = async () => {
    if (!editExamData.examId || !editExamData.examName) {
      alert("Exam ID and Name are required!");
      return;
    }
    try {
      const res = await fetch(`http://localhost:8088/api/admin/exams/${editingExamId}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(editExamData),
      });
      if (!res.ok) throw new Error("Failed to update exam");
      alert("Exam updated successfully!");
      setEditingExamId(null);
      setEditExamData({});
      fetchExams();
    } catch (err) {
      alert(err.message);
    }
  };

  return (
    <div style={{ padding: "20px", fontFamily: "Arial, sans-serif" }}>
      <h2 style={{ marginBottom: "20px" }}> Exam Details</h2>

      <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: "20px" }}>
        <button
          onClick={() => navigate("/admin/dashboard")}
          style={{
            padding: "8px 16px",
            backgroundColor: "#007bff",
            color: "white",
            border: "none",
            borderRadius: "5px",
            cursor: "pointer",
          }}
        >
          Back to Dashboard
        </button>
        {!adding && (
          <button
            onClick={() => setAdding(true)}
            style={{
              padding: "8px 16px",
              backgroundColor: "#28a745",
              color: "white",
              border: "none",
              borderRadius: "5px",
              cursor: "pointer",
            }}
          >
            Add Exam
          </button>
        )}
      </div>

      {error && <p style={{ color: "red" }}>{error}</p>}
      {loading && <p>Loading...</p>}

      {/* Add Exam Form */}
      {adding && (
        <div
          style={{
            marginBottom: "20px",
            border: "1px solid #ccc",
            padding: "15px",
            borderRadius: "8px",
            backgroundColor: "#f9f9f9",
          }}
        >
          <h3 style={{ marginBottom: "10px" }}>Add New Exam</h3>
          <input
            type="text"
            placeholder="Exam ID"
            value={newExam.examId}
            onChange={(e) => setNewExam({ ...newExam, examId: e.target.value })}
            style={{ marginRight: "10px", padding: "6px", width: "150px" }}
          />
          <input
            type="text"
            placeholder="Exam Name"
            value={newExam.examName}
            onChange={(e) => setNewExam({ ...newExam, examName: e.target.value })}
            style={{ marginRight: "10px", padding: "6px", width: "250px" }}
          />
          <button
            onClick={handleAddExam}
            style={{ marginRight: "10px", padding: "6px 12px", backgroundColor: "#28a745", color: "white", border: "none", borderRadius: "5px", cursor: "pointer" }}
          >
            Register
          </button>
          <button
            onClick={() => setAdding(false)}
            style={{ padding: "6px 12px", backgroundColor: "#6c757d", color: "white", border: "none", borderRadius: "5px", cursor: "pointer" }}
          >
            Cancel
          </button>
        </div>
      )}

      {/* Exams Table */}
      <table style={{ borderCollapse: "collapse", width: "100%", fontSize: "14px" }}>
        <thead style={{ backgroundColor: "#007bff", color: "white" }}>
          <tr>
            <th style={{ border: "1px solid #ccc", padding: "8px" }}>Sr. No</th>
            <th style={{ border: "1px solid #ccc", padding: "8px" }}>Exam ID</th>
            <th style={{ border: "1px solid #ccc", padding: "8px" }}>Exam Name</th>
            <th style={{ border: "1px solid #ccc", padding: "8px" }}>Actions</th>
          </tr>
        </thead>
        <tbody>
          {exams.map((exam, index) => (
            <tr key={exam.examId} style={{ backgroundColor: index % 2 === 0 ? "#f2f2f2" : "#ffffff" }}>
              <td style={{ border: "1px solid #ccc", padding: "8px", textAlign: "center" }}>{exam.id || index + 1}</td>
              <td style={{ border: "1px solid #ccc", padding: "8px" }}>
                {editingExamId === exam.examId ? (
                  <input
                    value={editExamData.examId}
                    onChange={(e) => setEditExamData({ ...editExamData, examId: e.target.value })}
                    style={{ padding: "4px", width: "100px" }}
                  />
                ) : (
                  exam.examId
                )}
              </td>
              <td style={{ border: "1px solid #ccc", padding: "8px" }}>
                {editingExamId === exam.examId ? (
                  <input
                    value={editExamData.examName}
                    onChange={(e) => setEditExamData({ ...editExamData, examName: e.target.value })}
                    style={{ padding: "4px", width: "200px" }}
                  />
                ) : (
                  exam.examName
                )}
              </td>
              <td style={{ border: "1px solid #ccc", padding: "8px", textAlign: "center" }}>
                {editingExamId === exam.examId ? (
                  <button
                    onClick={handleUpdateExam}
                    style={{ padding: "5px 10px", backgroundColor: "#28a745", color: "white", border: "none", borderRadius: "4px", cursor: "pointer" }}
                  >
                    Update
                  </button>
                ) : (
                  <button
                    onClick={() => startEdit(exam)}
                    style={{ padding: "5px 10px", backgroundColor: "#ffc107", color: "white", border: "none", borderRadius: "4px", cursor: "pointer" }}
                  >
                    Edit
                  </button>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
