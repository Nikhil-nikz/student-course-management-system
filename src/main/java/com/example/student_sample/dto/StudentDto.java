package com.example.student_sample.dto;

import com.example.student_sample.entity.Courses;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {

    private int student_id;


    private String name;

    private String email;

    private int age;


    private List<String> courses;

}
