package com.gnanu.spar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.gnanu.spar.encoder.PasswordEncoder;
import com.gnanu.spar.encoder.SparPasswordEncoder;
import com.gnanu.spar.model.User;
import com.gnanu.spar.repository.UserRepository;

@Service
public class UserService {
    
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public User signup(String name, String email, String password, int rotationNumber) throws Exception {
        logger.info("SIGNUP - User: {}, Email: {}, Rotation: {}", name, email, rotationNumber);
        
        if (userRepository.findByEmail(email) != null) {
            throw new Exception("Email already exists");
        }
        
        SparPasswordEncoder customEncoder = new SparPasswordEncoder(rotationNumber);
        
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(customEncoder.encode(password));
        user.setRotationNumber(rotationNumber);
        
        User savedUser = userRepository.save(user);
        logger.info("SIGNUP SUCCESS - User ID: {}, Stored Password: {}", savedUser.getId(), savedUser.getPassword());
        
        return savedUser;
    }
    
    public boolean login(String email, String password, int rotationNumber) {
        logger.info("LOGIN ATTEMPT - Email: {}, Rotation: {}", email, rotationNumber);
        
        User user = userRepository.findByEmail(email);
        if (user == null) {
            logger.warn("LOGIN FAILED - User not found: {}", email);
            return false;
        }
        
        logger.info("LOGIN - Found user: {}, Stored rotation: {}, Stored password: {}", 
                   user.getName(), user.getRotationNumber(), user.getPassword());
        
        boolean rotationMatch = user.getRotationNumber() == rotationNumber;
        
        SparPasswordEncoder customEncoder = new SparPasswordEncoder(rotationNumber);
        boolean passwordMatch = customEncoder.verify(password, user.getPassword());
        
        logger.info("LOGIN VALIDATION - Rotation match: {}, Password match: {}", rotationMatch, passwordMatch);
        
        return rotationMatch && passwordMatch;
    }
}