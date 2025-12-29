package com.example.student_sample.repository;

import com.example.student_sample.entity.RegisterUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface RegisterRepository extends JpaRepository<RegisterUser,Integer> {
    boolean existsByName(String name);

    Optional<RegisterUser> findByName(String name);
}
