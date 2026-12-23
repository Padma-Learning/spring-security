package com.learn.spring_security.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String greet(HttpServletRequest request){
        return "Hello World";
        //return "Hello World : " + request.getSession().getId();
    }
    @GetMapping("/about")
        public String about(HttpServletRequest request){
            return "Welcome to Spring Boot" + request.getSession().getId();
        }
    }

