import React, { useState, useEffect } from "react";

const StudentProfile = () => {
  const [students, setStudents] = useState([]);
  const [editingRollNo, setEditingRollNo] = useState(null);
  const [editedStudent, setEditedStudent] = useState({});

  useEffect(() => {
    fetch("http://localhost:8088/api/admin/students")
      .then((res) => res.json())
      .then((data) => setStudents(data))
      .catch((err) => console.error(err));
  }, []);

  const handleEditClick = (student) => {
    setEditingRollNo(student.rollNo);
    setEditedStudent({ ...student });
  };

  const handleChange = (e) => {
    setEditedStudent({ ...editedStudent, [e.target.name]: e.target.value });
  };

  const handleUpdate = async (rollNo) => {
    try {
      const response = await fetch(
        `http://localhost:8088/api/students/update/rollno/${rollNo}`,
        {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify(editedStudent),
        }
      );
      if (!response.ok) throw new Error("Update failed");

      // Update locally
      setStudents(
        students.map((s) => (s.rollNo === rollNo ? editedStudent : s))
      );
      setEditingRollNo(null);
    } catch (err) {
      console.error(err);
      alert("Failed to update student");
    }
  };

  const handleCancel = () => {
    setEditingRollNo(null);
  };

  return (
    <div>
      <h2>Student Profiles</h2>
      <table border="1" cellPadding="10">
        <thead>
          <tr>
            <th>Name</th>
            <th>Roll No</th>
            <th>Section</th>
            <th>Branch</th>
            <th>Year</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {students.map((student) => (
            <tr key={student.rollNo}>
              <td>
                {editingRollNo === student.rollNo ? (
                  <input
                    type="text"
                    name="name"
                    value={editedStudent.name}
                    onChange={handleChange}
                  />
                ) : (
                  student.name
                )}
              </td>
              <td>{student.rollNo}</td>
              <td>
                {editingRollNo === student.rollNo ? (
                  <input
                    type="text"
                    name="section"
                    value={editedStudent.section}
                    onChange={handleChange}
                  />
                ) : (
                  student.section
                )}
              </td>
              <td>
                {editingRollNo === student.rollNo ? (
                  <input
                    type="text"
                    name="branch"
                    value={editedStudent.branch}
                    onChange={handleChange}
                  />
                ) : (
                  student.branch
                )}
              </td>
              <td>
                {editingRollNo === student.rollNo ? (
                  <input
                    type="number"
                    name="year"
                    value={editedStudent.year}
                    onChange={handleChange}
                  />
                ) : (
                  student.year
                )}
              </td>
              <td>
                {editingRollNo === student.rollNo ? (
                  <>
                    <button onClick={() => handleUpdate(student.rollNo)}>
                      Save
                    </button>
                    <button onClick={handleCancel}>Cancel</button>
                  </>
                ) : (
                  <button onClick={() => handleEditClick(student)}>Update</button>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
};

export default StudentProfile;
