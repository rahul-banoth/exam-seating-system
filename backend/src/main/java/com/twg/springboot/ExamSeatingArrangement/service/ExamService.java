package com.twg.springboot.ExamSeatingArrangement.service;

import com.twg.springboot.ExamSeatingArrangement.entity.Exam;
import com.twg.springboot.ExamSeatingArrangement.repository.ExamRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExamService {

    private final ExamRepository examRepository;

    public ExamService(ExamRepository examRepository) {
        this.examRepository = examRepository;
    }

    // Create exam
    public Exam createExam(Exam exam) {
        return examRepository.save(exam);
    }

    // Get all exams
    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }

    // Get exam by DB id
    public Optional<Exam> getExamById(Long id) {
        return examRepository.findById(id);
    }

    // Get exam by examId (string)
    public Optional<Exam> getExamByExamId(String examId) {
        return examRepository.findByExamId(examId);
    }

    // Update exam
    public Optional<Exam> updateExam(Long id, Exam updatedExam) {
        return examRepository.findById(id).map(existing -> {
            existing.setExamId(updatedExam.getExamId());
            existing.setExamName(updatedExam.getExamName());
            return examRepository.save(existing);
        });
    }

    // Delete exam by DB id
    public boolean deleteExamById(Long id) {
        return examRepository.findById(id).map(existing -> {
            examRepository.delete(existing);
            return true;
        }).orElse(false);
    }

    // Delete exam by examId (string)
    public boolean deleteExamByExamId(String examId) {
        return examRepository.findByExamId(examId).map(existing -> {
            examRepository.delete(existing);
            return true;
        }).orElse(false);
    }
}
