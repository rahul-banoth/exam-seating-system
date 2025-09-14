package com.twg.springboot.ExamSeatingArrangement.dto;

public class SeatAssignmentRequest {
    private Long studentId;
    private Long examId;
    private String seatNumber;

    // Getters and Setters
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public Long getExamId() { return examId; }
    public void setExamId(Long examId) { this.examId = examId; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
}
