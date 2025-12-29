package com.example.student_sample.utils;

import com.example.student_sample.service.CustomUserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

@Autowired
    private CustomUserService userService;
@Autowired
private JwtTokenProvider provider;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
String token = null;
String username = null;

        if(authHeader!=null && authHeader.contains("Bearer")){
             token = authHeader.substring(7);
            username = provider.extractUsername(token);


    }

        if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){

          UserDetails details=  userService.loadUserByUsername(username);

if(provider.isTokenValid(token,details.getUsername())){

    UsernamePasswordAuthenticationToken tokens = new UsernamePasswordAuthenticationToken(
            details,
            null,
            details.getAuthorities()
    );
SecurityContextHolder.getContext().setAuthentication(tokens);

}

        }
        filterChain.doFilter(request, response);


}


}
