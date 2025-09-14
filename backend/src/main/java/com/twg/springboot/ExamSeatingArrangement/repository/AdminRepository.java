package com.twg.springboot.ExamSeatingArrangement.repository;

import com.twg.springboot.ExamSeatingArrangement.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByEmail(String email);
}
