package com.example.student_sample.controller;

import com.example.student_sample.dto.StudentDto;
import com.example.student_sample.entity.Student;
import com.example.student_sample.mapper.StudentMapper;
import com.example.student_sample.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService service;

@Autowired
    private StudentMapper mapper;

    @PostMapping("/add")
    public ResponseEntity<StudentDto> addStudent(@RequestBody Student student){
        Student sts = service.addStudent(student);
        return new ResponseEntity<>(mapper.toDto(sts), HttpStatus.CREATED);
    }


    @GetMapping("/all")
    public ResponseEntity<List<StudentDto>> getAllStudents(){

       List<Student> s =  service.getAllStudentList();

List<StudentDto> std = s.stream().map(mapper::toDto).toList();

       return  new ResponseEntity<>(std,HttpStatus.OK);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<StudentDto> findStudentById(@PathVariable Integer id){

     Student st =   service.findStudentById(id);
     if(st!=null) {
         return new ResponseEntity<>(mapper.toDto(st), HttpStatus.OK);
     }
     else{
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
     }
    }

    @PutMapping("/up/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Integer id,@RequestBody Student student){
      Student student1=  service.updateStudent(id,student);
      return new ResponseEntity<>(mapper.toDto(student1),HttpStatus.OK);

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer id){
        service.deletestudent(id);
       return new ResponseEntity<>( HttpStatus.OK);

    }
}
