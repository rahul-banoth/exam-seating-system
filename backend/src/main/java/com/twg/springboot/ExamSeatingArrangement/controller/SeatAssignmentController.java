/*package com.twg.springboot.ExamSeatingArrangement.controller;

import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.service.SeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/seats")
@CrossOrigin(origins = "http://localhost:3000")
public class SeatAssignmentController {

    private final SeatService seatService;

    public SeatAssignmentController(SeatService seatService) {
        this.seatService = seatService;
    }

    // AUTO assign seats for an exam
    @PostMapping("/auto-assign")
    public ResponseEntity<String> autoAssignSeats(@RequestParam Long examId,
                                                  @RequestParam String examType,
                                                  @RequestParam String start,
                                                  @RequestParam String end) {
        LocalDateTime startExam = LocalDateTime.parse(start);
        LocalDateTime endExam = LocalDateTime.parse(end);

        seatService.autoAssignSeats(examId, examType, startExam, endExam);
        return ResponseEntity.ok("Seats assigned successfully for examId = " + examId);
    }

    // Get seats by examId
    @GetMapping("/exam/{examId}")
    public ResponseEntity<List<SeatAssignment>> getSeatsForExam(@PathVariable String examId) {
        Exam exam = examRepository.findByExamId(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        List<SeatAssignment> seats = seatAssignmentRepository.findByExam(exam);
        return ResponseEntity.ok(seats);
    }

    // Get seats by student roll number
    @GetMapping("/students/{rollNo}")
    public ResponseEntity<List<SeatAssignment>> getSeatByRollNo(@PathVariable String rollNo) {
        List<SeatAssignment> seats = seatService.getSeatByRollNo(rollNo);
        return ResponseEntity.ok(seats);
    }

    // Admin dashboard for an exam (by exam code, e.g., CS103)
    @GetMapping("/dashboard/{examCode}")
    public ResponseEntity<Map<String, Object>> getExamDashboard(@PathVariable String examCode) {
        Map<String, Object> dashboard = seatService.getExamDashboardByExamCode(examCode);
        return ResponseEntity.ok(dashboard);
    }
}
*/

package com.twg.springboot.ExamSeatingArrangement.controller;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.service.SeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/seats")
public class SeatAssignmentController {

    private final SeatService seatService;

    public SeatAssignmentController(SeatService seatService) {
        this.seatService = seatService;
    }

    // AUTO assign seats for an exam
    @PostMapping("/auto-assign")
    public ResponseEntity<String> autoAssignSeats(@RequestParam Long examId,
                                                  @RequestParam String examType,
                                                  @RequestParam String start,
                                                  @RequestParam String end) {
        LocalDateTime startExam = LocalDateTime.parse(start);
        LocalDateTime endExam = LocalDateTime.parse(end);

        seatService.autoAssignSeats(examId, examType, startExam, endExam);
        return ResponseEntity.ok("Seats assigned successfully for examId = " + examId);
    }
    
    @GetMapping("/student/{rollNo}")
    public ResponseEntity<List<SeatAssignment>> getSeatForStudent(@PathVariable String rollNo) {
        List<SeatAssignment> seats = seatService.getSeatByStudentRollNo(rollNo);
        if (seats.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(seats);
    }

    // Get seats for an exam by exam code (examId or examCode like CS103)
    @GetMapping("/exam/{examCode}")
    public ResponseEntity<List<SeatAssignment>> getSeatsForExam(@PathVariable String examCode) {
        List<SeatAssignment> seats = seatService.getSeatsByExamCode(examCode);
        return ResponseEntity.ok(seats);
    }

    // Get seats by student roll number
    @GetMapping("/exam/{examCode}")
    public ResponseEntity<List<SeatAssignment>> getSeatsForExam(@PathVariable String examCode) {
        List<SeatAssignment> seats = seatService.getSeatsByExamCode(examCode);
        return ResponseEntity.ok(seats);
    }

    // Admin dashboard for an exam (by exam code, e.g., CS103)
    @GetMapping("/dashboard/{examCode}")
    public ResponseEntity<Map<String, Object>> getExamDashboard(@PathVariable String examCode) {
        Map<String, Object> dashboard = seatService.getExamDashboardByExamCode(examCode);
        return ResponseEntity.ok(dashboard);
    }
}
