/*package com.twg.springboot.ExamSeatingArrangement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "exams")
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String examId;  // exam_id column

    @Column(nullable = false)
    private String examName; // exam_name column

    private String examType; // optional, e.g., "Midterm", "Final"

    private LocalDateTime startExam; // start date and time
    private LocalDateTime endExam;   // end date and time

    public Exam() {}

    public Exam(String examId, String examName, String examType, LocalDateTime startExam, LocalDateTime endExam) {
        this.examId = examId;
        this.examName = examName;
        this.examType = examType;
        this.startExam = startExam;
        this.endExam = endExam;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getExamId() { return examId; }
    public void setExamId(String examId) { this.examId = examId; }

    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }

    public String getExamType() { return examType; }
    public void setExamType(String examType) { this.examType = examType; }

    public LocalDateTime getStartExam() { return startExam; }
    public void setStartExam(LocalDateTime startExam) { this.startExam = startExam; }

    public LocalDateTime getEndExam() { return endExam; }
    public void setEndExam(LocalDateTime endExam) { this.endExam = endExam; }
}
*/


package com.twg.springboot.ExamSeatingArrangement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "exams")
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "exam_id", nullable = false, unique = true)
    private String examId;  // exam_id column

    @Column(name = "exam_name", nullable = false)
    private String examName; // exam_name column

    public Exam() {}

    public Exam(String examId, String examName) {
        this.examId = examId;
        this.examName = examName;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getExamId() {
        return examId;
    }

    public void setExamId(String examId) {
        this.examId = examId;
    }

    public String getExamName() {
        return examName;
    }

    public void setExamName(String examName) {
        this.examName = examName;
    }
}
