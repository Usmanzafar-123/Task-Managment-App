package com.example.demo.controller;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.model.jwtRequest;
import com.example.demo.model.jwtResponse;
import com.example.demo.service.JwtService;

@RestController
@RequestMapping("/api/registration")
public class RegistrationController {

    @Autowired
    private JwtService jwtUtil;

    @PostMapping("/login")
    public jwtResponse loginUser(@RequestBody jwtRequest request) {
        if(request.username().equals("admin") && request.password().equals("password")) {
            String token = jwtUtil.generateToken(request.username());
        return new jwtResponse(token);
        } else {
            throw new RuntimeException("Invalid Login Credentials");
        }
    }
    
}
