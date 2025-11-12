package com.example.prototypeapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PrototypeAppApplication {

    // This is the starting point for your entire application
    public static void main(String[] args) {
        // This static method runs the Spring application,
        // scans all your controllers, services, and repositories,
        // and starts the embedded Tomcat web server.
        SpringApplication.run(PrototypeAppApplication.class, args);
    }
}