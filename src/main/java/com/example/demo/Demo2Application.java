package com.example.demo;   // <-- MUST be this

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Demo2Application {   // name can be anything
    public static void main(String[] args) {
        SpringApplication.run(Demo2Application.class, args);
    }
}