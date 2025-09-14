package com.twg.springboot.ExamSeatingArrangement.dto;

import java.time.LocalDateTime;

public class ExamResponse {
    private Long id;
    private String examName;
    private String roomNo;
    private LocalDateTime examDate;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public ExamResponse(Long id, String examName, String roomNo, LocalDateTime examDate, LocalDateTime startTime, LocalDateTime endTime) {
        this.id = id;
        this.examName = examName;
        this.roomNo = roomNo;
        this.examDate = examDate;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // Getters and setters
}
