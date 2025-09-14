
import React, { useState } from "react";
import { Navigate, useNavigate } from "react-router-dom";

export default function AdminDashboard() {
  const admin = JSON.parse(localStorage.getItem("admin"));
  const navigate = useNavigate();

  const [examId, setExamId] = useState("");
  const [examType, setExamType] = useState("");
  const [dashboard, setDashboard] = useState(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  if (!admin) return <Navigate to="/admin/login" />;

  const handleLogout = () => {
    localStorage.removeItem("admin");
    navigate("/admin/login");
  };

  const handleGetDetails = async () => {
    setDashboard(null);
    setError("");
    setLoading(true);

    if (!examId.trim() || !examType.trim()) {
      setError("Both Exam ID and Exam Type are required.");
      setLoading(false);
      return;
    }

    try {
      const apiUrl = `http://localhost:8088/api/admin/dashboard/exam/${examId}?examType=${encodeURIComponent(
        examType
      )}`;

      const res = await fetch(apiUrl, {
        method: "GET",
        headers: { "Content-Type": "application/json" },
      });

      if (!res.ok) {
        const errData = await res.json();
        throw new Error(errData.message || "Failed to fetch dashboard");
      }

      const data = await res.json();
      setDashboard(data);
    } catch (err) {
      setError("Failed to fetch: " + err.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ width: "600px", margin: "40px auto", fontFamily: "Arial, sans-serif" }}>
      {/* Nav */}
      <div
        style={{
          display: "flex",
          justifyContent: "space-between",
          alignItems: "center",
          padding: "10px",
          backgroundColor: "#007bff",
          color: "white",
          borderRadius: "5px",
          marginBottom: "20px",
        }}
      >
        <div>
          <button
            onClick={() => navigate("/admin/exams")}
            style={{
              marginRight: "10px",
              padding: "6px 12px",
              borderRadius: "4px",
              border: "none",
              cursor: "pointer",
            }}
          >
            Exams
          </button>
          <button
            onClick={() => navigate("/admin/assign-seats")}
            style={{
              padding: "6px 12px",
              borderRadius: "4px",
              border: "none",
              cursor: "pointer",
            }}
          >
            Assign Seats
          </button>
        </div>

        <button
          style={{
            backgroundColor: "#dc3545",
            padding: "6px 12px",
            borderRadius: "4px",
            border: "none",
            color: "white",
            cursor: "pointer",
          }}
          onClick={handleLogout}
        >
          Logout
        </button>
      </div>

      {/* Input for exam dashboard */}
      <div>
        <input
          type="text"
          placeholder="Exam ID (e.g., 2)"
          value={examId}
          onChange={(e) => setExamId(e.target.value)}
          style={{ padding: "8px", margin: "5px", width: "45%" }}
        />
        <input
          type="text"
          placeholder="Exam Type (e.g., Mid Exam / Sem Exam)"
          value={examType}
          onChange={(e) => setExamType(e.target.value)}
          style={{ padding: "8px", margin: "5px", width: "45%" }}
        />
        <br />
        <button
          style={{
            padding: "8px 16px",
            margin: "10px 0",
            backgroundColor: "#28a745",
            color: "white",
            border: "none",
            borderRadius: "4px",
            cursor: "pointer",
          }}
          onClick={handleGetDetails}
          disabled={loading}
        >
          {loading ? "Loading..." : "Get Details"}
        </button>
      </div>

      {/* Error */}
      {error && <div style={{ color: "red", marginTop: "10px" }}>{error}</div>}

      {/* Dashboard */}
      {dashboard && !loading && (
        <div>
          <h3>Exam Dashboard</h3>
          <table style={{ borderCollapse: "collapse", width: "100%", marginTop: "20px" }}>
            <tbody>
              <tr>
                <th style={{ border: "1px solid #ccc", padding: "8px" }}>Exam ID</th>
                <td style={{ border: "1px solid #ccc", padding: "8px" }}>{dashboard.examId}</td>
              </tr>
              <tr>
                <th style={{ border: "1px solid #ccc", padding: "8px" }}>Exam Type</th>
                <td style={{ border: "1px solid #ccc", padding: "8px" }}>{dashboard.examType}</td>
              </tr>
              <tr>
                <th style={{ border: "1px solid #ccc", padding: "8px" }}>Exam Name</th>
                <td style={{ border: "1px solid #ccc", padding: "8px" }}>{dashboard.examName}</td>
              </tr>
              <tr>
                <th style={{ border: "1px solid #ccc", padding: "8px" }}>Remaining Rooms</th>
                <td style={{ border: "1px solid #ccc", padding: "8px" }}>{dashboard.remainingRooms}</td>
              </tr>
              <tr>
                <th style={{ border: "1px solid #ccc", padding: "8px" }}>Available Seats in Current Room</th>
                <td style={{ border: "1px solid #ccc", padding: "8px" }}>
                  {dashboard.availableSeatsInCurrentRoom}
                </td>
              </tr>
              <tr>
                <th style={{ border: "1px solid #ccc", padding: "8px" }}>Total Remaining Seats</th>
                <td style={{ border: "1px solid #ccc", padding: "8px" }}>{dashboard.totalRemainingSeats}</td>
              </tr>
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}


