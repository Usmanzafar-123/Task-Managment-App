package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.demo.model.GreetingRequest;
import com.example.demo.model.GreetingResponse;
import com.example.demo.repository.UserRepository;

@Service
public class GreetingService {

    @Value("${app.name}")
    private String name;

    @Value("${app.greeting}")
    private String greeting;

    private final UserRepository userRepository;

    public GreetingService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public String getGreeting() {
        return name + " Hello World! DI is working ! " + greeting;
    }
    public GreetingResponse getFullGreeting() {
        return new GreetingResponse(
            greeting,
            name,
            "SUCCESS",
            System.currentTimeMillis()
        );
    }
    public GreetingResponse getPersonalizedResponse(String name, String style ){
        if("formal".equalsIgnoreCase(style)){
            greeting = "Formal Greeting " + name + " Happy New Year Sir! ";
        }
        else{
            greeting = "Casual Greeting " + name + " Happy New Year Bro! ";
        }
        return new GreetingResponse(
            greeting,
            name,
            "SUCCESS",
            System.currentTimeMillis()
        );
    }

    public GreetingResponse processUser(GreetingRequest greetingRequest){
        userRepository.saveUser(greetingRequest.userName(),greetingRequest.emailID());
        String name=greetingRequest.userName();
        String email=greetingRequest.emailID();
        greeting="blashh "+name+" "+email+" blaaah";
        return new GreetingResponse(
            greeting,
            name,
            "SUCCESS",
            System.currentTimeMillis()
        );
    }

    public List<GreetingRequest> getallUser(){
        return userRepository.getallUser();
    }

    public GreetingRequest getUserbyName(String name){
        return userRepository.getUserbyName(name);
    }

    public GreetingRequest updateEmail(String name,String email){
        return userRepository.updateEmail(name,email);
    }
}