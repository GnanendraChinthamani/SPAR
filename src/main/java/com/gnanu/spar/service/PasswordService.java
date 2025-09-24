package com.gnanu.spar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gnanu.spar.encoder.PasswordEncoder;

@Service
public class PasswordService {
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public String encodePassword(String password) {
        return passwordEncoder.encode(password);
    }
    
    public boolean verifyPassword(String password, String encodedPassword) {
        return passwordEncoder.verify(password, encodedPassword);
    }
}