package com.twg.springboot.ExamSeatingArrangement.service;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import com.twg.springboot.ExamSeatingArrangement.repository.SeatAssignmentRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class SeatAssignmentService {

    private final SeatAssignmentRepository seatAssignmentRepository;

    private static final int TOTAL_ROOMS = 50;
    private static final int SEATS_PER_ROOM = 70;

    public SeatAssignmentService(SeatAssignmentRepository seatAssignmentRepository) {
        this.seatAssignmentRepository = seatAssignmentRepository;
    }

    // ✅ Assign seat automatically across rooms (skip students already assigned)
    public SeatAssignment assignSeat(Student student, Exam exam) {
        // Skip if student already has a seat
        boolean alreadyAssigned = seatAssignmentRepository.existsByExamAndStudent(exam, student);
        if (alreadyAssigned) {
            throw new RuntimeException("Student " + student.getRollNo() + " already has a seat for exam " + exam.getExamName());
        }

        for (int roomNo = 1; roomNo <= TOTAL_ROOMS; roomNo++) {
            String currentRoom = "Room-" + roomNo;

            for (int seatIndex = 1; seatIndex <= SEATS_PER_ROOM; seatIndex++) {
                String seatNo = "S" + seatIndex;

                if (!seatAssignmentRepository.existsByExamAndRoomNoAndSeatNo(exam, currentRoom, seatNo)) {
                    SeatAssignment assignment = new SeatAssignment(
                            exam,
                            student,
                            exam.getExamName(),
                            "Midterm",
                            exam.getStartExam(),
                            exam.getEndExam(),
                            currentRoom,
                            seatNo
                    );
                    return seatAssignmentRepository.save(assignment);
                }
            }
        }
        throw new RuntimeException("All rooms are full for exam: " + exam.getExamName());
    }

    // ✅ Admin: Get availability summary as ranges
    public Map<String, Object> getAvailabilitySummary(Exam exam) {
        Map<String, Object> result = new HashMap<>();

        int totalRemainingSeats = 0;
        int firstAvailableRoom = -1;
        int lastRoom = -1;
        int firstAvailableSeat = -1;
        int lastAvailableSeat = -1;

        for (int room = 1; room <= TOTAL_ROOMS; room++) {
            String roomNo = "Room-" + room;
            int usedSeats = seatAssignmentRepository.countByExamAndRoomNo(exam, roomNo);

            if (usedSeats < SEATS_PER_ROOM) {
                totalRemainingSeats += (SEATS_PER_ROOM - usedSeats);

                if (firstAvailableRoom == -1) firstAvailableRoom = room;
                lastRoom = room;

                if (firstAvailableSeat == -1) firstAvailableSeat = usedSeats + 1;
                lastAvailableSeat = SEATS_PER_ROOM;
            }
        }

        result.put("availableSeatsInCurrentRoom",
                firstAvailableSeat == -1 ? "None"
                        : "S" + firstAvailableSeat + "-S" + lastAvailableSeat);

        result.put("remainingRooms",
                firstAvailableRoom == -1 ? "None"
                        : "Room-" + firstAvailableRoom + "-Room-" + lastRoom);

        result.put("totalRemainingSeats", totalRemainingSeats);

        return result;
    }
}
