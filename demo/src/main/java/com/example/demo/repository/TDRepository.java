package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.TDtask;

import java.util.List;
import java.util.Optional;


public interface TDRepository extends JpaRepository<TDtask, Long> {

    TDtask save(TDtask task);

    List<TDtask> findAll();

    Optional<TDtask> findById(Long id);

}
