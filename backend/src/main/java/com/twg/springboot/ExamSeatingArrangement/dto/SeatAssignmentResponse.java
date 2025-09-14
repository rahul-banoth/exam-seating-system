/*
package com.twg.springboot.ExamSeatingArrangement.dto;

import java.time.LocalDateTime;

public class SeatAssignmentResponse {
    private Long examId;
    private String examName;
    private LocalDateTime examDate;
    private String roomNo;
    private String seatNumber;

    public SeatAssignmentResponse(Long examId, String examName, LocalDateTime examDate, String roomNo, String seatNumber) {
        this.examId = examId;
        this.examName = examName;
        this.examDate = examDate;
        this.roomNo = roomNo;
        this.seatNumber = seatNumber;
    }

    // Getters and setters
    public Long getExamId() { return examId; }
    public void setExamId(Long examId) { this.examId = examId; }
    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }
    public LocalDateTime getExamDate() { return examDate; }
    public void setExamDate(LocalDateTime examDate) { this.examDate = examDate; }
    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
}
*/

package com.twg.springboot.ExamSeatingArrangement.dto;

import java.time.LocalDateTime;

public class SeatAssignmentResponse {

    private String roomNo;
    private String seatNumber;
    private LocalDateTime examDate;
    private String examName;

    public SeatAssignmentResponse(String roomNo, String seatNumber, LocalDateTime examDate, String examName) {
        this.roomNo = roomNo;
        this.seatNumber = seatNumber;
        this.examDate = examDate;
        this.examName = examName;
    }

    // Getters & Setters
    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public LocalDateTime getExamDate() { return examDate; }
    public void setExamDate(LocalDateTime examDate) { this.examDate = examDate; }
    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }
}
