package com.example.demo.model;
import java.util.List;

import com.example.demo.model.Users;

import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Table;
import lombok.Data;


@Table(name = "projects")
@Data
@Entity
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String projectName;

    @ManyToMany
    @JoinTable(
      name = "user_projects", 
      joinColumns = @JoinColumn(name = "project_id"), 
      inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<Users> members;
}
