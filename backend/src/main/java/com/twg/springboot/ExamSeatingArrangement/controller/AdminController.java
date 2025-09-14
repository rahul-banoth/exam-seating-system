/*package com.twg.springboot.ExamSeatingArrangement.controller;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import com.twg.springboot.ExamSeatingArrangement.repository.ExamRepository;
import com.twg.springboot.ExamSeatingArrangement.repository.StudentRepository;
import com.twg.springboot.ExamSeatingArrangement.service.SeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    private final StudentRepository studentRepository;
    private final ExamRepository examRepository;
    private final SeatService seatService;

    public AdminController(StudentRepository studentRepository,
                           ExamRepository examRepository,
                           SeatService seatService) {
        this.studentRepository = studentRepository;
        this.examRepository = examRepository;
        this.seatService = seatService;
    }

    // View all students
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    // View all seat assignments for an exam
    @GetMapping("/seats/exam/{examId}")
    public ResponseEntity<List<SeatAssignment>> getSeatsByExam(@PathVariable Long examId) {
        return ResponseEntity.ok(seatService.getSeatsForExam(examId));
    }

    // Admin dashboard: Remaining rooms and seats for an exam
    @GetMapping("/dashboard/exam/{examId}")
    public ResponseEntity<Map<String, Object>> examDashboard(@PathVariable Long examId) {
        List<SeatAssignment> seats = seatService.getSeatsForExam(examId);

        Map<String, List<String>> roomsSeats = new TreeMap<>();
        int seatsPerRoom = 30;
        for (SeatAssignment seat : seats) {
            roomsSeats.computeIfAbsent(seat.getRoomNo(), k -> new ArrayList<>()).add(seat.getSeatNo());
        }

        List<String> remainingRooms = new ArrayList<>();
        List<String> remainingSeats = new ArrayList<>();
        for (int i = 1; i <= 50; i++) {
            String room = "Room-" + i;
            List<String> assigned = roomsSeats.getOrDefault(room, new ArrayList<>());
            if (assigned.size() < seatsPerRoom) {
                remainingRooms.add(room);
                remainingSeats.add("S" + (assigned.size() + 1) + "-S" + seatsPerRoom);
            }
        }

        Map<String, Object> response = new HashMap<>();
        response.put("remainingRooms", String.join(" - ", remainingRooms));
        response.put("availableSeatsInCurrentRoom", String.join(", ", remainingSeats));
        response.put("totalRemainingSeats", remainingRooms.size() * seatsPerRoom - seats.size());

        return ResponseEntity.ok(response);
    }
}

*/
/*
package com.twg.springboot.ExamSeatingArrangement.controller;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import com.twg.springboot.ExamSeatingArrangement.repository.ExamRepository;
import com.twg.springboot.ExamSeatingArrangement.repository.StudentRepository;
import com.twg.springboot.ExamSeatingArrangement.service.SeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    private final StudentRepository studentRepository;
    private final ExamRepository examRepository;
    private final SeatService seatService;

    public AdminController(StudentRepository studentRepository,
                           ExamRepository examRepository,
                           SeatService seatService) {
        this.studentRepository = studentRepository;
        this.examRepository = examRepository;
        this.seatService = seatService;
    }

    // View all students
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    // View all seat assignments for an exam
    @GetMapping("/seats/exam/{examId}")
    public ResponseEntity<List<SeatAssignment>> getSeatsByExam(@PathVariable Long examId) {
        return ResponseEntity.ok(seatService.getSeatsForExam(examId));
    }

    // Admin dashboard: Remaining rooms and seats for an exam + examType
    @GetMapping("/dashboard/exam/{examId}")
    public ResponseEntity<Map<String, Object>> examDashboard(
            @PathVariable Long examId,
            @RequestParam String examType) {  // <- this is important
        return ResponseEntity.ok(seatService.getExamDashboard(examId, examType));
    }

}

*/


/*
package com.twg.springboot.ExamSeatingArrangement.controller;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import com.twg.springboot.ExamSeatingArrangement.repository.ExamRepository;
import com.twg.springboot.ExamSeatingArrangement.repository.StudentRepository;
import com.twg.springboot.ExamSeatingArrangement.service.SeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    private final StudentRepository studentRepository;
    private final ExamRepository examRepository;
    private final SeatService seatService;

    public AdminController(StudentRepository studentRepository,
                           ExamRepository examRepository,
                           SeatService seatService) {
        this.studentRepository = studentRepository;
        this.examRepository = examRepository;
        this.seatService = seatService;
    }

    // Admin login endpoint
    private static final String ADMIN_EMAIL = "admin@mail.com";
    private static final String ADMIN_PASSWORD = "admin123";

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> loginRequest) {
        String email = loginRequest.get("email");
        String password = loginRequest.get("password");

        Map<String, Object> response = new HashMap<>();
        if (ADMIN_EMAIL.equals(email) && ADMIN_PASSWORD.equals(password)) {
            response.put("status", "success");
            response.put("message", "Admin login successful");
            response.put("email", email);
            return ResponseEntity.ok(response);
        } else {
            response.put("status", "error");
            response.put("message", "Invalid admin credentials");
            return ResponseEntity.status(401).body(response);
        }
    }

    // View all students
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    // View all seat assignments for an exam
    @GetMapping("/seats/exam/{examId}")
    public ResponseEntity<List<SeatAssignment>> getSeatsByExam(@PathVariable Long examId) {
        return ResponseEntity.ok(seatService.getSeatsForExam(examId));
    }

    // Admin dashboard: Remaining rooms and seats for an exam + examType
    @GetMapping("/dashboard/exam/{examId}")
    public ResponseEntity<Map<String, Object>> examDashboard(
            @PathVariable Long examId,
            @RequestParam String examType) {
        return ResponseEntity.ok(seatService.getExamDashboard(examId, examType));
    }
}

*/

package com.twg.springboot.ExamSeatingArrangement.controller;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import com.twg.springboot.ExamSeatingArrangement.repository.ExamRepository;
import com.twg.springboot.ExamSeatingArrangement.repository.StudentRepository;
import com.twg.springboot.ExamSeatingArrangement.service.SeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final StudentRepository studentRepository;
    private final ExamRepository examRepository;
    private final SeatService seatService;

    public AdminController(StudentRepository studentRepository,
                           ExamRepository examRepository,
                           SeatService seatService) {
        this.studentRepository = studentRepository;
        this.examRepository = examRepository;
        this.seatService = seatService;
    }

    // Admin login endpoint
    private static final String ADMIN_EMAIL = "admin@mail.com";
    private static final String ADMIN_PASSWORD = "admin123";

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> loginRequest) {
        String email = loginRequest.get("email");
        String password = loginRequest.get("password");

        Map<String, Object> response = new HashMap<>();
        if (ADMIN_EMAIL.equals(email) && ADMIN_PASSWORD.equals(password)) {
            response.put("status", "success");
            response.put("message", "Admin login successful");
            response.put("email", email);
            return ResponseEntity.ok(response);
        } else {
            response.put("status", "error");
            response.put("message", "Invalid admin credentials");
            return ResponseEntity.status(401).body(response);
        }
    }

    // View all students
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    // View all seat assignments for an exam
    @GetMapping("/seats/exam/{examId}")
    public ResponseEntity<List<SeatAssignment>> getSeatsByExam(@PathVariable Long examId) {
        return ResponseEntity.ok(seatService.getSeatsForExam(examId));
    }

    @GetMapping("/exams")
    public ResponseEntity<List<Exam>> getAllExams() {
        List<Exam> exams = examRepository.findAll();
        if (exams.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(exams);
    }
    
    //register new exam
    @PostMapping("/exams/register")
    public ResponseEntity<Exam> registerExam(@RequestBody Exam exam) {
        if (examRepository.findByExamId(exam.getExamId()).isPresent()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(examRepository.save(exam));
    }
    
    // Update exam by examId
    @PutMapping("/exams/{examId}")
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
    
    
    
    // Admin dashboard: Remaining rooms and seats for an exam + examType
    @GetMapping("/dashboard/exam/{examId}")
    public ResponseEntity<Map<String, Object>> examDashboard(
            @PathVariable Long examId,
            @RequestParam String examType) {
        return ResponseEntity.ok(seatService.getExamDashboard(examId, examType));
    }
}
