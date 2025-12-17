package com.example.repository;

import com.example.entity.Computer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComputerRepository extends JpaRepository<Computer, Long> {
    // Тут вже є методи save(), findAll(), findById(), delete()
}