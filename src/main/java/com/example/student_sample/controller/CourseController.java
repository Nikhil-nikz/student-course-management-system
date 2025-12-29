package com.example.student_sample.controller;

import com.example.student_sample.dto.CourseRequest;
import com.example.student_sample.entity.Courses;
import com.example.student_sample.entity.Student;
import com.example.student_sample.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService service;

@PostMapping("/student/{studentid}")
    public ResponseEntity<Courses> addCourse(@RequestBody Courses courses, @PathVariable int studentid){
        return new ResponseEntity<>( service.addCourse(courses,studentid), HttpStatus.CREATED);

    }


    @GetMapping("/student/{studentid}")
    public ResponseEntity<List<String>> getCourseById(@PathVariable int studentid){
List<Courses> cc = service.getCourseById(studentid);

if(cc!=null) {

    List<String> requests = cc.stream().map(Courses::getCourseName).toList();

    return new ResponseEntity<>(requests,HttpStatus.OK);
    
}
else{
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);

}
    }



    @PutMapping("/update/{courseid}")
    public ResponseEntity<Courses> updateCourse(@PathVariable int courseid, @RequestBody CourseRequest courses){

        return new ResponseEntity<>(service.updateCourse(courseid, courses), HttpStatus.OK);
    }



@DeleteMapping("/delete/{courseid}")
    public ResponseEntity<?> deleteCourse(@PathVariable int courseid){
    service.deleteById(courseid);
    return new ResponseEntity<>("course deleted successfully",HttpStatus.OK);
    }


}
