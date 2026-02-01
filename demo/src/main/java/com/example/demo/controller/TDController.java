package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.TDtask;
import com.example.demo.model.Users;
import com.example.demo.service.TDService;
import com.example.demo.service.UserService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
@RequestMapping("/api/task")
public class TDController {

    @Autowired
    private TDService service;

    @Autowired
    private UserService userService;

    @GetMapping
    public List<TDtask> getAllTask() {

        return service.getAll();
    }

    @PostMapping
    public TDtask createTask(@RequestBody TDtask task) {

        return service.createTask(task);
    }
    
    @GetMapping("/{id}")
    public TDtask getTaskbyID(@PathVariable Long id) {

        return service.getTaskbyID(id);
    }

    @PutMapping("/{id}")
    public TDtask updateTaskStatus(@PathVariable Long id, @RequestBody Boolean status) {
        
        return service.updateTaskStatus(id, status);
    }

    @PostMapping("/users")
    public Users createUser(@RequestBody Users users) {

        return userService.createUser(users);
    }

    @PostMapping("/users/{id}/tasks")
    public TDtask postMethodName(@PathVariable Long id, @RequestBody TDtask task) {
        
        return userService.createTaskforUser(id, task);
    }
    
    
    
    
    
}
