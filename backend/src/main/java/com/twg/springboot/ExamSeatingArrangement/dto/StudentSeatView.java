package com.twg.springboot.ExamSeatingArrangement.dto;

import java.time.LocalDateTime;

public class StudentSeatView {

    private String examName;
    private Long examId;
    private LocalDateTime examDate;
    private String roomNo;
    private String seatNumber;

    public StudentSeatView(String examName, Long examId, LocalDateTime examDate, String roomNo, String seatNumber) {
        this.examName = examName;
        this.examId = examId;
        this.examDate = examDate;
        this.roomNo = roomNo;
        this.seatNumber = seatNumber;
    }

    // Getters and Setters
    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }
    public Long getExamId() { return examId; }
    public void setExamId(Long examId) { this.examId = examId; }
    public LocalDateTime getExamDate() { return examDate; }
    public void setExamDate(LocalDateTime examDate) { this.examDate = examDate; }
    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
}
