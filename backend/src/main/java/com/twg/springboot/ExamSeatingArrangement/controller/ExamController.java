package com.twg.springboot.ExamSeatingArrangement.controller;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.repository.ExamRepository;
import com.twg.springboot.ExamSeatingArrangement.repository.SeatAssignmentRepository;
import com.twg.springboot.ExamSeatingArrangement.service.SeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/exams")

public class ExamController {

    private final ExamRepository examRepository;
    private final SeatAssignmentRepository seatAssignmentRepository;
    private final SeatService seatService;

    private static final int SEATS_PER_ROOM = 30;

    public ExamController(ExamRepository examRepository,
                          SeatAssignmentRepository seatAssignmentRepository,
                          SeatService seatService) {
        this.examRepository = examRepository;
        this.seatAssignmentRepository = seatAssignmentRepository;
        this.seatService = seatService;
    }

    // Register new exam
    @PostMapping("/register")
    public ResponseEntity<Exam> registerExam(@RequestBody Exam exam) {
        if (examRepository.findByExamId(exam.getExamId()).isPresent()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(examRepository.save(exam));
    }

    // Delete exam by examId
    @DeleteMapping("/{examId}")
    public ResponseEntity<String> deleteExam(@PathVariable String examId) {
        Optional<Exam> optionalExam = examRepository.findByExamId(examId);
        if (optionalExam.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        examRepository.delete(optionalExam.get());
        return ResponseEntity.ok("Exam with ID " + examId + " deleted successfully.");
    }

    // Update exam by examId
    @PutMapping("/{examId}")
    public ResponseEntity<Exam> updateExam(@PathVariable String examId,
                                           @RequestBody Exam updatedExam) {
        Optional<Exam> optionalExam = examRepository.findByExamId(examId);
        if (optionalExam.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Exam existingExam = optionalExam.get();
        existingExam.setExamName(updatedExam.getExamName());
        return ResponseEntity.ok(examRepository.save(existingExam));
    }

    // Get exam details and room allocation
    @GetMapping("/{examId}")
    public ResponseEntity<Map<String, Object>> getExamDetails(@PathVariable String examId) {
        Optional<Exam> optionalExam = examRepository.findByExamId(examId);
        if (optionalExam.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Exam exam = optionalExam.get();

        List<SeatAssignment> seatAssignments = seatAssignmentRepository.findByExam(exam);

        Map<String, List<String>> roomToSeats = seatAssignments.stream()
                .collect(Collectors.groupingBy(
                        SeatAssignment::getRoomNo,
                        Collectors.mapping(SeatAssignment::getSeatNo, Collectors.toList())
                ));

        Map<String, Object> response = new HashMap<>();
        response.put("examId", exam.getExamId());
        response.put("examName", exam.getExamName());

        if (roomToSeats.isEmpty()) {
            response.put("roomsAllotted", "No seats assigned yet");
            response.put("totalAssignedSeats", 0);
            response.put("totalRemainingSeats", 0);
            return ResponseEntity.ok(response);
        }

        List<String> allRooms = new ArrayList<>(roomToSeats.keySet());
        Collections.sort(allRooms);

        String firstRoom = allRooms.get(0);
        String lastRoom = allRooms.get(allRooms.size() - 1);

        response.put("roomsAllotted", firstRoom + " - " + lastRoom);

        List<String> lastRoomSeats = roomToSeats.getOrDefault(lastRoom, new ArrayList<>());
        int lastRoomFilledSeats = lastRoomSeats.size();
        if (lastRoomFilledSeats < SEATS_PER_ROOM) {
            response.put("availableSeatsInCurrentRoom", 
                lastRoomSeats.isEmpty() ? "S01 - S30" : "S" + (lastRoomFilledSeats + 1) + " - S" + SEATS_PER_ROOM);
        }

        int totalAssignedSeats = seatAssignments.size();
        int totalRooms = allRooms.size();
        int totalSeatsCapacity = totalRooms * SEATS_PER_ROOM;
        int totalRemainingSeats = totalSeatsCapacity - totalAssignedSeats;

        response.put("totalAssignedSeats", totalAssignedSeats);
        response.put("totalRemainingSeats", totalRemainingSeats);

        return ResponseEntity.ok(response);
    }
    //get all exams
    @GetMapping
    public ResponseEntity<List<Exam>> getAllExams() {
        List<Exam> exams = examRepository.findAll();
        if (exams.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(exams);
    }

    // Admin dashboard view for exam allocation
    @GetMapping("/{examId}/dashboard")
    public ResponseEntity<Map<String, Object>> getExamDashboard(@PathVariable String examId) {
        Map<String, Object> dashboard = seatService.getExamDashboard(examId);
        return ResponseEntity.ok(dashboard);
    }
}
