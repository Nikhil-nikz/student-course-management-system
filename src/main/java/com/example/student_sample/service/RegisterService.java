package com.example.student_sample.service;

import com.example.student_sample.dto.LoginUserDto;
import com.example.student_sample.entity.RegisterUser;
import com.example.student_sample.repository.RegisterRepository;
import com.example.student_sample.utils.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RegisterService {
    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private CustomUserService userService;

    @Autowired
    private JwtTokenProvider provider;

    @Autowired
    private RegisterRepository repository;

    public RegisterUser registerUser(RegisterUser user) {

       if(repository.existsByName(user.getName())){
           throw new RuntimeException("user already exists");
       }

       else{
         user.setPassword(encoder.encode(user.getPassword()));
            return   repository.save(user);
        }


    }

    public String login(LoginUserDto request) {

        // Authenticate user (Spring Security handles password check)
        manager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getName(),
                        request.getPassword()));

        //  Load user details
        RegisterUser user = repository.findByName(request.getName()).orElseThrow(()->new RuntimeException(" user not found "));

        //  Generate JWT
        return provider.generateToken(user.getName());
    }


}
