// src/pages/Home.js
import React, { useState } from "react";


export default function Home() {
  const [roll, setRoll] = useState("");
  const [result, setResult] = useState([]);
  const [error, setError] = useState("");

  const handleGetSeating = async () => {
    setError("");
    setResult([]);

    const trimmedRoll = roll.trim();
    if (!trimmedRoll) {
      setError("Enter roll number");
      return;
    }

    try {
		const response = await fetch(
		  `http://localhost:8088/api/students/${trimmedRoll}/seating`
		);


      if (!response.ok) {
        if (response.status === 404) {
          setError("Student with this roll number not found or no seat assigned.");
        } else {
          setError("Server error: Failed to fetch data");
        }
        return;
      }

      const data = await response.json();
      if (!data || data.length === 0) {
        setError("No seat assigned for this student.");
      } else {
        setResult(data);
      }
    } catch (e) {
      setError("Server error: " + e.message);
    }
  };

  return (
    <div style={{ padding: 20 }}>
      <h2>Enter the roll to get the seating</h2>
      <input
        placeholder="Enter roll no"
        value={roll}
        onChange={(e) => setRoll(e.target.value)}
        style={{ padding: 8, width: 200, marginRight: 8 }}
      />
      <button onClick={handleGetSeating} style={{ padding: "8px 16px" }}>
        Get Seating
      </button>

      {error && <div style={{ color: "red", marginTop: 12 }}>{error}</div>}

      {result.length > 0 && (
        <table
          border="1"
          cellPadding="8"
          style={{ marginTop: 20, borderCollapse: "collapse" }}
        >
          <thead>
            <tr>
              <th>Student Roll No</th>
              <th>Exam Name</th>
              <th>Exam Type</th>
              <th>Room No</th>
              <th>Seat No</th>
              <th>Start Exam</th>
              <th>End Exam</th>
            </tr>
          </thead>
          <tbody>
            {result.map((seat) => (
              <tr key={seat.id}>
                <td>{seat.studentRollno}</td>
                <td>{seat.examName}</td>
                <td>{seat.examType}</td>
                <td>{seat.roomNo}</td>
                <td>{seat.seatNo}</td>
                <td>{new Date(seat.startExam).toLocaleString()}</td>
                <td>{new Date(seat.endExam).toLocaleString()}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}
