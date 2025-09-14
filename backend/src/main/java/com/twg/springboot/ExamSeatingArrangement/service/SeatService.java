/*package com.twg.springboot.ExamSeatingArrangement.service;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import com.twg.springboot.ExamSeatingArrangement.repository.ExamRepository;
import com.twg.springboot.ExamSeatingArrangement.repository.SeatAssignmentRepository;
import com.twg.springboot.ExamSeatingArrangement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class SeatService {

    private final SeatAssignmentRepository seatAssignmentRepository;
    private final StudentRepository studentRepository;
    private final ExamRepository examRepository;

    private static final int SEATS_PER_ROOM = 30; // Adjust if needed
    private static final int TOTAL_ROOMS = 50;    // Adjust if needed

    public SeatService(SeatAssignmentRepository seatAssignmentRepository,
                       StudentRepository studentRepository,
                       ExamRepository examRepository) {
        this.seatAssignmentRepository = seatAssignmentRepository;
        this.studentRepository = studentRepository;
        this.examRepository = examRepository;
    }

    // AUTO seat assignment for all students in an exam
    public void autoAssignSeats(Long examId, String examType,
                                LocalDateTime startExam, LocalDateTime endExam) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        List<Student> students = studentRepository.findAll();
        int i = 0;

        for (Student student : students) {
            String roomNo = "Room-" + ((i / SEATS_PER_ROOM) + 1); // seats per room
            String seatNo = "S" + String.format("%02d", (i % SEATS_PER_ROOM) + 1);

            SeatAssignment seat = new SeatAssignment();
            seat.setStudent(student);
            seat.setExam(exam);
            seat.setExamName(exam.getExamName());
            seat.setExamType(examType);
            seat.setRoomNo(roomNo);
            seat.setSeatNo(seatNo);
            seat.setStudentRollno(student.getRollNo());
            seat.setStartExam(startExam);
            seat.setEndExam(endExam);

            seatAssignmentRepository.save(seat);
            i++;
        }
    }

    // Fetch seats for an exam
    public List<SeatAssignment> getSeatsByExamCode(String examCode) {
        Exam exam = examRepository.findByExamId(examCode)
                .orElseThrow(() -> new RuntimeException("Exam not found: " + examCode));
        return seatAssignmentRepository.findByExam(exam);
    }

    // Fetch seats by student roll number
    public List<SeatAssignment> getSeatByRollNo(String rollNo) {
        return seatAssignmentRepository.findByStudent_RollNo(rollNo);
    }
    
    public List<SeatAssignment> getSeatByStudentRollNo(String rollNo) {
        return seatAssignmentRepository.findByStudent_RollNo(rollNo);
    }
    
    

   
    // Fetch dashboard for admin by exam code
    public Map<String, Object> getExamDashboardByExamCode(String examCode) {

        Exam exam = examRepository.findByExamId(examCode)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        List<SeatAssignment> seatAssignments = seatAssignmentRepository.findByExam(exam);

        Map<String, List<String>> roomToSeats = seatAssignments.stream()
                .collect(Collectors.groupingBy(
                        SeatAssignment::getRoomNo,
                        Collectors.mapping(SeatAssignment::getSeatNo, Collectors.toList())
                ));

        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("examId", exam.getExamId());
        dashboard.put("examName", exam.getExamName());

        if (roomToSeats.isEmpty()) {
            dashboard.put("availableSeatsInCurrentRoom", "N/A");
            dashboard.put("remainingRooms", "Room-1 - Room-" + TOTAL_ROOMS);
            dashboard.put("totalRemainingSeats", TOTAL_ROOMS * SEATS_PER_ROOM);
            return dashboard;
        }

        List<String> allAssignedRooms = new ArrayList<>(roomToSeats.keySet());
        Collections.sort(allAssignedRooms);

        // Last assigned room info
        String lastAssignedRoom = allAssignedRooms.get(allAssignedRooms.size() - 1);
        List<String> seatsInLastRoom = roomToSeats.getOrDefault(lastAssignedRoom, new ArrayList<>());

        dashboard.put("availableSeatsInCurrentRoom",
                "S" + (seatsInLastRoom.size() + 1) + "-S" + SEATS_PER_ROOM);

        // Remaining rooms that are completely empty after the last assigned room
        int lastAssignedRoomNo = Integer.parseInt(lastAssignedRoom.replace("Room-", ""));
        if (lastAssignedRoomNo < TOTAL_ROOMS) {
            dashboard.put("remainingRooms",
                    "Room-" + (lastAssignedRoomNo + 1) + " - Room-" + TOTAL_ROOMS);
        } else {
            dashboard.put("remainingRooms", "None");
        }

        int totalAssignedSeats = seatAssignments.size();
        int totalSeatsCapacity = TOTAL_ROOMS * SEATS_PER_ROOM;
        int totalRemainingSeats = totalSeatsCapacity - totalAssignedSeats;

        dashboard.put("totalRemainingSeats", totalRemainingSeats);

        return dashboard;
    }
}
*/

package com.twg.springboot.ExamSeatingArrangement.service;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import com.twg.springboot.ExamSeatingArrangement.repository.ExamRepository;
import com.twg.springboot.ExamSeatingArrangement.repository.SeatAssignmentRepository;
import com.twg.springboot.ExamSeatingArrangement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class SeatService {

    private final SeatAssignmentRepository seatAssignmentRepository;
    private final StudentRepository studentRepository;
    private final ExamRepository examRepository;

    private static final int SEATS_PER_ROOM = 30;
    private static final int TOTAL_ROOMS = 50;

    public SeatService(SeatAssignmentRepository seatAssignmentRepository,
                       StudentRepository studentRepository,
                       ExamRepository examRepository) {
        this.seatAssignmentRepository = seatAssignmentRepository;
        this.studentRepository = studentRepository;
        this.examRepository = examRepository;
    }

    // AUTO seat assignment for all students in an exam session
    public void autoAssignSeats(Long examId, String examType,
                                LocalDateTime startExam, LocalDateTime endExam) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        List<Student> students = studentRepository.findAll();
        Collections.shuffle(students, new Random());
        int i = 0;

        for (Student student : students) {
            String roomNo;
            String seatNo;

            // Loop to avoid duplicate seat in same exam session
            do {
                roomNo = "Room-" + ((i / SEATS_PER_ROOM) + 1);
                seatNo = "S" + String.format("%02d", (i % SEATS_PER_ROOM) + 1);
                i++;
            } while (seatAssignmentRepository.existsByExamAndRoomNoAndSeatNoAndExamTypeAndStartExam(
                    exam, roomNo, seatNo, examType, startExam));

            SeatAssignment seat = new SeatAssignment();
            seat.setStudent(student);
            seat.setExam(exam);
            seat.setExamName(exam.getExamName());
            seat.setExamType(examType);
            seat.setRoomNo(roomNo);
            seat.setSeatNo(seatNo);
            seat.setStudentRollno(student.getRollNo());
            seat.setStartExam(startExam);
            seat.setEndExam(endExam);

            seatAssignmentRepository.save(seat);
        }
    }

    // Fetch seats for an exam by examId + examType
    public List<SeatAssignment> getSeatsByExamIdAndType(Long examId, String examType) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));
        return seatAssignmentRepository.findByExamAndExamType(exam, examType);
    }

    // Fetch seats by student roll number
    public List<SeatAssignment> getSeatByStudentRollNo(String rollNo) {
        return seatAssignmentRepository.findByStudent_RollNo(rollNo);
    }

    // Dashboard for examId + examType
    public Map<String, Object> getExamDashboard(Long examId, String examType) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        List<SeatAssignment> seatAssignments = seatAssignmentRepository.findByExamAndExamType(exam, examType);

        Map<String, List<String>> roomToSeats = seatAssignments.stream()
                .collect(Collectors.groupingBy(
                        SeatAssignment::getRoomNo,
                        Collectors.mapping(SeatAssignment::getSeatNo, Collectors.toList())
                ));

        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("examId", exam.getExamId());
        dashboard.put("examName", exam.getExamName());
        dashboard.put("examType", examType);

        int totalAssignedSeats = seatAssignments.size();
        int totalSeatsCapacity = TOTAL_ROOMS * SEATS_PER_ROOM;
        int totalRemainingSeats = totalSeatsCapacity - totalAssignedSeats;
        dashboard.put("totalRemainingSeats", totalRemainingSeats);

        // Determine last partially filled room
        String lastAssignedRoom = "Room-1";
        int seatsInLastRoom = 0;
        if (!roomToSeats.isEmpty()) {
            List<String> allRooms = new ArrayList<>(roomToSeats.keySet());
            Collections.sort(allRooms, Comparator.comparingInt(r -> Integer.parseInt(r.replace("Room-", ""))));
            lastAssignedRoom = allRooms.get(allRooms.size() - 1);
            seatsInLastRoom = roomToSeats.get(lastAssignedRoom).size();
        }

        // Available seats in current room
        if (seatsInLastRoom < SEATS_PER_ROOM) {
            String availableSeats = "S" + (seatsInLastRoom + 1) + "-S" + SEATS_PER_ROOM;
            dashboard.put("availableSeatsInCurrentRoom", lastAssignedRoom + " " + availableSeats);
        } else {
            dashboard.put("availableSeatsInCurrentRoom", "None");
        }

        // Remaining completely empty rooms after last assigned room
        int lastRoomNumber = Integer.parseInt(lastAssignedRoom.replace("Room-", ""));
        if (lastRoomNumber < TOTAL_ROOMS) {
            dashboard.put("remainingRooms", "Room-" + (lastRoomNumber + 1) + " - Room-" + TOTAL_ROOMS);
        } else {
            dashboard.put("remainingRooms", "None");
        }

        return dashboard;
    }
}
