package com.example.student_sample.service;

import com.example.student_sample.dto.CourseRequest;
import com.example.student_sample.entity.Courses;
import com.example.student_sample.entity.Student;
import com.example.student_sample.repository.CourseRepository;
import com.example.student_sample.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;


    public Courses addCourse(Courses courses,int studentid) {

       Student os= studentRepository.findById(studentid).orElseThrow(()->new RuntimeException(" student not found "));
       courses.setStudent(os);

       os.getCourses().add(courses);

          return courseRepository.save(courses);


    }



    public List<Courses> getCourseById(int studentid) {

      List<Courses> c= courseRepository.findByStudentId(studentid);
      return c;
    }




    public Courses updateCourse(int courseid, CourseRequest courses) {

       Optional<Courses> is =  courseRepository.findById(courseid);

       if(is.isPresent()){
           Courses c = is.get();
           c.setCourseName(courses.getCourseName());


           return courseRepository.save(c);
       }
       else {
           return null;
       }


    }


    public void deleteById(int courseid) {
        courseRepository.deleteById(courseid);
    }


}
