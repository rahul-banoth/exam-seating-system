package com.twg.springboot.ExamSeatingArrangement.dto;

import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;

import java.util.List;

// This DTO is used to send student info + seat assignments together
public class StudentWithSeatsDTO {
    private Student student;
    private List<SeatAssignment> seatAssignments;

    public StudentWithSeatsDTO(Student student, List<SeatAssignment> seatAssignments) {
        this.student = student;
        this.seatAssignments = seatAssignments;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public List<SeatAssignment> getSeatAssignments() {
        return seatAssignments;
    }

    public void setSeatAssignments(List<SeatAssignment> seatAssignments) {
        this.seatAssignments = seatAssignments;
    }
}
