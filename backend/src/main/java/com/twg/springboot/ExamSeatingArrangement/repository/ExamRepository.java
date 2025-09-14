package com.twg.springboot.ExamSeatingArrangement.repository;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {
    Optional<Exam> findByExamId(String examId);
}
