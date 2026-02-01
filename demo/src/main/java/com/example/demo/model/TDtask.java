package com.example.demo.model;
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "tasks")
@Data // Lombok: Generates getters, setters, and toString
public class TDtask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Task description is required")
    private String description;

    private boolean completed = false;
    @ManyToOne
    @JoinColumn(name = "user_id") // This creates the column in the DB
    @JsonBackReference // The "Child" side
    private Users users;
}