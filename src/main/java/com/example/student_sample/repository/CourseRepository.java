package com.example.student_sample.repository;

import com.example.student_sample.entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Courses,Integer> {

 List<Courses> findByStudentId(int id);

}
