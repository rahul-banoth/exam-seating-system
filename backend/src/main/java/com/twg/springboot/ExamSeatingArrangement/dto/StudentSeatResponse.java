package com.twg.springboot.ExamSeatingArrangement.dto;

import java.time.LocalDateTime;

public class StudentSeatResponse {

    private String seatNumber;
    private ExamInfo exam;

    public StudentSeatResponse() {}

    public StudentSeatResponse(String seatNumber, ExamInfo exam) {
        this.seatNumber = seatNumber;
        this.exam = exam;
    }

    // Getters & Setters
    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public ExamInfo getExam() {
        return exam;
    }

    public void setExam(ExamInfo exam) {
        this.exam = exam;
    }

    // Nested class for exam details
    public static class ExamInfo {
        private Long examId;
        private String examName;
        private LocalDateTime examDate;
        private String roomNo;
        private LocalDateTime startExam;
        private LocalDateTime endExam;

        public ExamInfo() {}

        public ExamInfo(Long examId, String examName, LocalDateTime examDate, String roomNo,
                        LocalDateTime startExam, LocalDateTime endExam) {
            this.examId = examId;
            this.examName = examName;
            this.examDate = examDate;
            this.roomNo = roomNo;
            this.startExam = startExam;
            this.endExam = endExam;
        }

        // Getters & Setters
        public Long getExamId() {
            return examId;
        }

        public void setExamId(Long examId) {
            this.examId = examId;
        }

        public String getExamName() {
            return examName;
        }

        public void setExamName(String examName) {
            this.examName = examName;
        }

        public LocalDateTime getExamDate() {
            return examDate;
        }

        public void setExamDate(LocalDateTime examDate) {
            this.examDate = examDate;
        }

        public String getRoomNo() {
            return roomNo;
        }

        public void setRoomNo(String roomNo) {
            this.roomNo = roomNo;
        }

        public LocalDateTime getStartExam() {
            return startExam;
        }

        public void setStartExam(LocalDateTime startExam) {
            this.startExam = startExam;
        }

        public LocalDateTime getEndExam() {
            return endExam;
        }

        public void setEndExam(LocalDateTime endExam) {
            this.endExam = endExam;
        }
    }
}
