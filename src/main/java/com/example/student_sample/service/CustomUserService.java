package com.example.student_sample.service;

import com.example.student_sample.entity.RegisterUser;
import com.example.student_sample.repository.RegisterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserService implements UserDetailsService {

@Autowired
    private RegisterRepository repository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
RegisterUser user = repository.findByName(username).orElseThrow(()->new RuntimeException(" user not found "));

return  org.springframework.security.core.userdetails.User
        .withUsername(user.getName())
        .password(user.getPassword())
        .roles(user.getRole().name())
        .build();


    }
}
