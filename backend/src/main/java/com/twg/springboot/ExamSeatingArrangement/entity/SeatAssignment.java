/*package com.twg.springboot.ExamSeatingArrangement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "seat_assignments",
       uniqueConstraints = {
           @UniqueConstraint(columnNames = {"exam_id", "seat_no"}),
           @UniqueConstraint(columnNames = {"exam_id", "student_id"})
       })
public class SeatAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relations
    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(optional = false)
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;

    // Extra columns
    @Column(nullable = false)
    private String examName;

    @Column(nullable = false)
    private String examType;

    @Column(nullable = false)
    private String roomNo;

    @Column(nullable = false)
    private String seatNo;

    @Column(nullable = false)
    private String studentRollno;

    @Column(nullable = false)
    private LocalDateTime startExam;

    @Column(nullable = false)
    private LocalDateTime endExam;

    public SeatAssignment() {}

    public SeatAssignment(Student student, Exam exam, String examName, String examType,
                          String roomNo, String seatNo, String studentRollno,
                          LocalDateTime startExam, LocalDateTime endExam) {
        this.student = student;
        this.exam = exam;
        this.examName = examName;
        this.examType = examType;
        this.roomNo = roomNo;
        this.seatNo = seatNo;
        this.studentRollno = studentRollno;
        this.startExam = startExam;
        this.endExam = endExam;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Exam getExam() { return exam; }
    public void setExam(Exam exam) { this.exam = exam; }

    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }

    public String getExamType() { return examType; }
    public void setExamType(String examType) { this.examType = examType; }

    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }

    public String getSeatNo() { return seatNo; }
    public void setSeatNo(String seatNo) { this.seatNo = seatNo; }

    public String getStudentRollno() { return studentRollno; }
    public void setStudentRollno(String studentRollno) { this.studentRollno = studentRollno; }

    public LocalDateTime getStartExam() { return startExam; }
    public void setStartExam(LocalDateTime startExam) { this.startExam = startExam; }

    public LocalDateTime getEndExam() { return endExam; }
    public void setEndExam(LocalDateTime endExam) { this.endExam = endExam; }
}
*/

package com.twg.springboot.ExamSeatingArrangement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "seat_assignments",
       uniqueConstraints = {
           @UniqueConstraint(columnNames = {"exam_id", "exam_type", "start_exam", "seat_no"}),
           @UniqueConstraint(columnNames = {"exam_id", "exam_type", "start_exam", "student_id"})
       })
public class SeatAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relations
    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(optional = false)
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;

    // Extra columns
    @Column(nullable = false)
    private String examName;

    @Column(nullable = false)
    private String examType;  // included in unique constraint

    @Column(nullable = false)
    private String roomNo;

    @Column(nullable = false)
    private String seatNo;

    @Column(nullable = false)
    private String studentRollno;

    @Column(nullable = false)
    private LocalDateTime startExam;

    @Column(nullable = false)
    private LocalDateTime endExam;

    public SeatAssignment() {}

    public SeatAssignment(Student student, Exam exam, String examName, String examType,
                          String roomNo, String seatNo, String studentRollno,
                          LocalDateTime startExam, LocalDateTime endExam) {
        this.student = student;
        this.exam = exam;
        this.examName = examName;
        this.examType = examType;
        this.roomNo = roomNo;
        this.seatNo = seatNo;
        this.studentRollno = studentRollno;
        this.startExam = startExam;
        this.endExam = endExam;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Exam getExam() { return exam; }
    public void setExam(Exam exam) { this.exam = exam; }

    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }

    public String getExamType() { return examType; }
    public void setExamType(String examType) { this.examType = examType; }

    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }

    public String getSeatNo() { return seatNo; }
    public void setSeatNo(String seatNo) { this.seatNo = seatNo; }

    public String getStudentRollno() { return studentRollno; }
    public void setStudentRollno(String studentRollno) { this.studentRollno = studentRollno; }

    public LocalDateTime getStartExam() { return startExam; }
    public void setStartExam(LocalDateTime startExam) { this.startExam = startExam; }

    public LocalDateTime getEndExam() { return endExam; }
    public void setEndExam(LocalDateTime endExam) { this.endExam = endExam; }
}

