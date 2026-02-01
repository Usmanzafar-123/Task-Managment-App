package com.example.demo.controller;

import com.example.demo.model.GreetingRequest;
import com.example.demo.model.GreetingResponse;
import com.example.demo.model.UpdateEmailRequest;
import com.example.demo.service.GreetingService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
public class GreetingController {

    private final GreetingService greetingService;

    // Spring automatically injects the Service here
    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/greet")
    public String sayHello() {
        return greetingService.getGreeting();
    }

    @GetMapping("/greet/json")
    public GreetingResponse sayResponse() {
        return greetingService.getFullGreeting();
    }
    
    @GetMapping("/greet/{name}")
    public GreetingResponse personalizedRespone(
        @PathVariable String name,
        @RequestParam(defaultValue = "Casual") String style
    ){
        return greetingService.getPersonalizedResponse( name, style);
    }

    @PostMapping("/userCreds")
    public GreetingResponse processUser(@RequestBody GreetingRequest greetingRequest) {
        
        return greetingService.processUser(greetingRequest);
    }

    @GetMapping("/getAllUsers")
    public List<GreetingRequest> readAllUsers() {
        return  greetingService.getallUser();
    }

    @GetMapping("/getUserbyName/{name}")
    public GreetingRequest getMethodName(@PathVariable String name) {
        return  greetingService.getUserbyName(name);
    }
    
    @PutMapping("updateEmail/{name}")
    public GreetingRequest putMethodName(@PathVariable String name, @RequestBody UpdateEmailRequest request) {
        
        return greetingService.updateEmail(name,request.email());
    }
    
    
}