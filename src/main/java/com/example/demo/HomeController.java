package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Hello Everyone, Greetings from Tharun Kumar Karnati Deployed a Spring Boot Application on Tomcat!!";
    }
}

