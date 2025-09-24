package com.gnanu.spar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.gnanu.spar.model.*;
import com.gnanu.spar.service.*;

@Controller
public class SparController {
    
    @Autowired
    private PasswordService passwordService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/")
    public String index() {
        return "redirect:/signup";
    }
    
    @GetMapping("/signup")
    public String signup(Model model) {
        model.addAttribute("signupRequest", new SignupRequest());
        return "signup";
    }
    
    @PostMapping("/signup")
    public String processSignup(@ModelAttribute SignupRequest request, Model model) {
        try {
            userService.signup(request.getName(), request.getEmail(), request.getPassword(), request.getRotationNumber());
            return "redirect:/login";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("signupRequest", request);
            return "signup";
        }
    }
    
    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("loginRequest", new LoginRequest());
        return "login";
    }
    
    @PostMapping("/login")
    public String processLogin(@ModelAttribute LoginRequest request, Model model) {
        boolean success = userService.login(request.getEmail(), request.getPassword(), request.getRotationNumber());
        if (success) {
            return "dashboard";
        }
        model.addAttribute("error", "Invalid credentials");
        model.addAttribute("loginRequest", request);
        return "login";
    }
}