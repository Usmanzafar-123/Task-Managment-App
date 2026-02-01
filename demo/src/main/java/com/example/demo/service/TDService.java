package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exception.UserNotFoundException;
import com.example.demo.model.TDtask;
import com.example.demo.repository.TDRepository;

@Service
public class TDService {

    @Autowired
    private TDRepository repository;
    
    public List<TDtask> getAll(){
        return repository.findAll();
    }

    public TDtask createTask(TDtask task){
        return repository.save(task);
    }

    public TDtask getTaskbyID(Long id){
        return repository.findById(id).orElseThrow(() -> new UserNotFoundException("Task " + id + " not found"));
    }

    public TDtask updateTaskStatus(Long id, Boolean status){
        TDtask task = repository.findById(id).orElseThrow(() -> new UserNotFoundException("Task " + id + " not found"));
        task.setCompleted(status);
        return repository.save(task);
    }

}
