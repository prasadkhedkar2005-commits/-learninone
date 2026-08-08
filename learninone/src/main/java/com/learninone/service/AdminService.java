package com.learninone.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learninone.entity.Admin;
import com.learninone.repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public Admin login(String username, String password) {

        Admin admin =
                adminRepository.findByUsername(username)
                        .orElse(null);

        if (admin != null &&
                admin.getPassword().equals(password)) {

            return admin;
        }

        return null;
    }

    public Admin saveAdmin(Admin admin) {
        return adminRepository.save(admin);
    }
}