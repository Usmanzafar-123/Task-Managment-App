package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.TDtask;
import com.example.demo.model.Users;
import com.example.demo.repository.TDRepository;
import com.example.demo.repository.UserRepo;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private TDRepository taskRepository;

    public Users createUser(Users users) {

        return userRepo.save(users);
    }

    public TDtask createTaskforUser(Long id, TDtask task) {

        Users user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User " + id + " not found"));
        // task.setUsers(user);

        return taskRepository.save(task);
    }
    
}
