package com.example.student_sample.mapper;

import com.example.student_sample.dto.StudentDto;
import com.example.student_sample.entity.Courses;
import com.example.student_sample.entity.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class StudentMapper {

    public StudentDto toDto(Student student) {
        StudentDto dto = new StudentDto();

        dto.setStudent_id(student.getId());
        dto.setAge(student.getAge());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());

        List<String> courses = student.getCourses().stream().map(Courses::getCourseName).toList();
        dto.setCourses(courses);

        return dto;
    }

    public Student toEntity(StudentDto dto) {

        Student s = new Student();

        s.setId(dto.getStudent_id());
        s.setAge(dto.getAge());
        s.setEmail(dto.getEmail());
        s.setName(dto.getName());

        if (dto.getCourses() != null) {

            List<Courses> courseList = dto.getCourses().stream()
                    .map(name -> {

                        Courses c = new Courses();

                        c.setCourseName(name);
                        c.setStudent(s);
                        return c;

                    })
                    .toList();


            s.setCourses(courseList);
        }

return s;

    }

}


