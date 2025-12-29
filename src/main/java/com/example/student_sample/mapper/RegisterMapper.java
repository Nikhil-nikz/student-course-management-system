package com.example.student_sample.mapper;

import com.example.student_sample.dto.RegisterDto;
import com.example.student_sample.entity.RegisterUser;
import org.springframework.stereotype.Component;

@Component
public class RegisterMapper {

    public RegisterDto toDto(RegisterUser user){
        RegisterDto dto = new RegisterDto();

       dto.setId(user.getId());
       dto.setName(user.getName());
       dto.setGender(user.getGender());
       dto.setPassword(user.getPassword());
       dto.setRole(user.getRole());

       return dto;

    }

}
