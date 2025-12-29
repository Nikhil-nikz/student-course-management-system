package com.example.student_sample.dto;

import com.example.student_sample.entity.Role;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RegisterDto {

    private int id;

    private String name;

    private String gender;

    private String password;

@Enumerated(EnumType.STRING)
    private Role role;
}
