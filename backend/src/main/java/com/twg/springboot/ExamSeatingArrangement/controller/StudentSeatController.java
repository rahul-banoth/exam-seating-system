package com.twg.springboot.ExamSeatingArrangement.controller;

import com.twg.springboot.ExamSeatingArrangement.dto.SeatAssignmentRequest;
import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import com.twg.springboot.ExamSeatingArrangement.repository.ExamRepository;
import com.twg.springboot.ExamSeatingArrangement.repository.StudentRepository;
import com.twg.springboot.ExamSeatingArrangement.service.SeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/seats")
public class StudentSeatController {

    private final SeatService seatService;
    private final StudentRepository studentRepository;
    private final ExamRepository examRepository;

    public StudentSeatController(SeatService seatService,
                                 StudentRepository studentRepository,
                                 ExamRepository examRepository) {
        this.seatService = seatService;
        this.studentRepository = studentRepository;
        this.examRepository = examRepository;
    }

    @PostMapping("/assign")
    public ResponseEntity<?> assignSeat(@RequestBody SeatAssignmentRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        SeatAssignment seatAssignment = seatService.assignSeat(student, exam, request.getSeatNumber());

        return ResponseEntity.ok(seatAssignment);
    }
    @GetMapping("/{rollNo}/seating")
    public ResponseEntity<List<SeatAssignment>> getStudentSeating(@PathVariable String rollNo) {
        List<SeatAssignment> seats = seatService.getSeatByStudentRollNo(rollNo);
        if (seats.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(seats);
    }
}
