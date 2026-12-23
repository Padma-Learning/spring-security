package com.learn.spring_security.controller;

import com.learn.spring_security.model.entity.User;

import com.learn.spring_security.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    @Autowired
    AuthenticationManager authenticationManager;
    @PostMapping("/register")
    public User register(@RequestBody User user){

    return userService.saveUser(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody User user){
        Authentication authentication=authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
        if(authentication.isAuthenticated())
            return "Success";
        else
            return "Login Failed";

    }

}
