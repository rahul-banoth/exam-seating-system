package com.twg.springboot.ExamSeatingArrangement.service;

import com.twg.springboot.ExamSeatingArrangement.entity.Admin;
import com.twg.springboot.ExamSeatingArrangement.repository.AdminRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public Admin registerAdmin(Admin admin) {
        return adminRepository.save(admin); // uses getters/setters internally
    }

    public Admin getAdminByEmail(String email) {
        return adminRepository.findByEmail(email);
    }
}
