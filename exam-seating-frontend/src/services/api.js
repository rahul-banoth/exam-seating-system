// src/services/api.js
const BASE = "http://localhost:8088";

function basicAuthHeader(email, password) {
  const token = btoa(`${email}:${password}`);
  return { Authorization: `Basic ${token}` };
}

export async function getStudents() {
  const res = await fetch(`${BASE}/api/students`);
  return res.json();
}

export async function createStudent(student) {
  const res = await fetch(`${BASE}/api/students`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(student),
  });
  return res.json();
}

export async function updateStudent(id, student) {
  const res = await fetch(`${BASE}/api/students/${id}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(student),
  });
  return res.json();
}

export async function deleteStudent(id) {
  return fetch(`${BASE}/api/students/${id}`, { method: "DELETE" });
}

export async function getSeatByRoll(rollNo) {
  const res = await fetch(`${BASE}/api/seats/student/${encodeURIComponent(rollNo)}`);
  if (res.status === 404) return null;
  return res.json();
}

export async function getExams() {
  const res = await fetch(`${BASE}/api/exams`);
  return res.json();
}

export async function createExam(exam, adminCreds) {
  const res = await fetch(`${BASE}/api/exams`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      ...basicAuthHeader(adminCreds.email, adminCreds.password),
    },
    body: JSON.stringify(exam),
  });
  return res.json();
}

export async function updateExam(id, exam, adminCreds) {
  const res = await fetch(`${BASE}/api/exams/${id}`, {
    method: "PUT",
    headers: {
      "Content-Type": "application/json",
      ...basicAuthHeader(adminCreds.email, adminCreds.password),
    },
    body: JSON.stringify(exam),
  });
  return res.json();
}

export async function deleteExam(id, adminCreds) {
  return fetch(`${BASE}/api/exams/${id}`, {
    method: "DELETE",
    headers: basicAuthHeader(adminCreds.email, adminCreds.password),
  });
}

export async function assignSeat(examId, studentId, adminCreds) {
  const res = await fetch(`${BASE}/api/seats/assign/${examId}/${studentId}`, {
    method: "POST",
    headers: basicAuthHeader(adminCreds.email, adminCreds.password),
  });
  return res.json();
}

export async function getAvailability(examId, adminCreds) {
  const res = await fetch(`${BASE}/api/seats/availability/${examId}`, {
    headers: basicAuthHeader(adminCreds.email, adminCreds.password),
  });
  return res.json();
}

export async function getAllAdmins(adminCreds) {
  const res = await fetch(`${BASE}/api/admins`, {
    headers: basicAuthHeader(adminCreds.email, adminCreds.password),
  });
  return res.json();
}

export async function registerAdmin(adminPayload, adminCreds) {
  const res = await fetch(`${BASE}/api/admins/register`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      ...basicAuthHeader(adminCreds.email, adminCreds.password),
    },
    body: JSON.stringify(adminPayload),
  });
  return res.json();
}
