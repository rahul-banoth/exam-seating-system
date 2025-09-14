package com.twg.springboot.ExamSeatingArrangement.repository;

import com.twg.springboot.ExamSeatingArrangement.entity.SeatAssignment;
import com.twg.springboot.ExamSeatingArrangement.entity.Student;
import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatAssignmentRepository extends JpaRepository<SeatAssignment, Long> {

    boolean existsByExamAndSeatNumber(Exam exam, String seatNumber);

    boolean existsByExamAndStudent(Exam exam, Student student);

    List<SeatAssignment> findByExam(Exam exam);

    List<SeatAssignment> findByStudent(Student student);
}
