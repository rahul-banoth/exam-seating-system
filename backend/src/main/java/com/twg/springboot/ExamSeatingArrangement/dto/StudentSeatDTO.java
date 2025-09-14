package com.twg.springboot.ExamSeatingArrangement.dto;

import java.time.LocalDateTime;

public class StudentSeatDTO {
    private String examName;
    private LocalDateTime examDate;
    private String roomNo;
    private String seatNumber;

    public StudentSeatDTO() {}

    public StudentSeatDTO(String examName, LocalDateTime examDate, String roomNo, String seatNumber) {
        this.examName = examName;
        this.examDate = examDate;
        this.roomNo = roomNo;
        this.seatNumber = seatNumber;
    }

    // Getters & Setters
    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }

    public LocalDateTime getExamDate() { return examDate; }
    public void setExamDate(LocalDateTime examDate) { this.examDate = examDate; }

    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
}
