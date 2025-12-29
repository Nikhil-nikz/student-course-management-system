package com.example.student_sample.service;

import com.example.student_sample.entity.Student;
import com.example.student_sample.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student addStudent(Student student){

        if(student.getCourses()!=null){
            student.getCourses().forEach(c->c.setStudent(student));
        }
      return   studentRepository.save(student);
    }


    public List<Student> getAllStudentList() {
       return studentRepository.findAll();
    }


    public Student findStudentById(Integer id) {
      Optional<Student> s =  studentRepository.findById(id);

      if(s.isPresent()){
          Student s1 = s.get();
          return s1;
      }
      else{
          return null;
      }

    }

    public Student updateStudent(Integer id, Student student) {

       Optional<Student> st = studentRepository.findById(id);

       if(st.isPresent()){
           Student s1 = st.get();
           s1.setAge(student.getAge());
           s1.setName(student.getName());
           s1.setEmail(student.getEmail());

s1.getCourses().clear();

           if(student.getCourses()!=null) {
               student.getCourses().forEach(c -> {

                   c.setStudent(s1);
                   s1.getCourses().add(c);

               });

           }
           studentRepository.save(s1);

           return s1;
       }
       else {
           return null;
       }



    }

    public void deletestudent(Integer id) {
        studentRepository.deleteById(id);
    }



}
