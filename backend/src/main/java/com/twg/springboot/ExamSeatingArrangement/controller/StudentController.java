package com.twg.springboot.ExamSeatingArrangement.controller;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import com.twg.springboot.ExamSeatingArrangement.repository.ExamRepository;
import com.twg.springboot.ExamSeatingArrangement.repository.StudentRepository;
import com.twg.springboot.ExamSeatingArrangement.service.SeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")

public class StudentController {

    private final StudentRepository studentRepository;
    private final ExamRepository examRepository;
    private final SeatService seatService;

    public StudentController(StudentRepository studentRepository,
                             ExamRepository examRepository,
                             SeatService seatService) {
        this.studentRepository = studentRepository;
        this.examRepository = examRepository;
        this.seatService = seatService;
    }

    // Register a student
    @PostMapping("/register")
    public ResponseEntity<Student> registerStudent(@RequestBody Student student) {
        Student saved = studentRepository.save(student);
        return ResponseEntity.ok(saved);
    }

    // Update student
    @PutMapping("/update/rollno/{rollNo}")
    public ResponseEntity<Student> updateStudentByRollNo(@PathVariable String rollNo,
                                                         @RequestBody Student student) {
        Student existing = studentRepository.findByRollNo(rollNo)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        existing.setName(student.getName());
        existing.setRollNo(student.getRollNo());
        existing.setSection(student.getSection());
        existing.setBranch(student.getBranch());
        existing.setYear(student.getYear());
        studentRepository.save(existing);
        return ResponseEntity.ok(existing);
    }

    // Delete student
    @DeleteMapping("/delete/rollno/{rollNo}")
    public ResponseEntity<String> deleteStudentByRollNo(@PathVariable String rollNo) {
        Student student = studentRepository.findByRollNo(rollNo)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        studentRepository.delete(student);
        return ResponseEntity.ok("Student deleted successfully");
    }
    // Get student by rollNo
    @GetMapping("/rollno/{rollNo}")
    public ResponseEntity<Student> getStudentByRollNo(@PathVariable String rollNo) {
        Student student = studentRepository.findByRollNo(rollNo)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return ResponseEntity.ok(student);
    }

    // Get all students (admin)
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return ResponseEntity.ok(students);
    }

    // Get seating for a student by rollNo
    @GetMapping("/{rollNo}/seating")
    public ResponseEntity<List<SeatAssignment>> getStudentSeating(@PathVariable String rollNo) {
        List<SeatAssignment> seats = seatService.getSeatByStudentRollNo(rollNo);
        if (seats.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(seats);
    }
}
