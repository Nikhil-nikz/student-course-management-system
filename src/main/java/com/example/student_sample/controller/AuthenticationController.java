package com.example.student_sample.controller;

import com.example.student_sample.dto.LoginUserDto;
import com.example.student_sample.dto.RegisterDto;
import com.example.student_sample.entity.RegisterUser;
import com.example.student_sample.mapper.RegisterMapper;
import com.example.student_sample.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/user")
public class AuthenticationController {

@Autowired
    private RegisterService registerService;
@Autowired
private RegisterMapper mapper;


@PostMapping("/register")
    public ResponseEntity<RegisterDto> registerUser(@RequestBody RegisterUser user){
  RegisterUser users = registerService.registerUser(user);
  return new ResponseEntity<>(mapper.toDto(users), HttpStatus.CREATED);

    }


    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody LoginUserDto request) {

        String token = registerService.login(request);

        return ResponseEntity.ok(
                token);


    }

}
