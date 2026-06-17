package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryManagementSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(LibraryManagementSystemApplication.class, args);
        System.out.println("===========================================");
        System.out.println("  Library Management System Started!");
        System.out.println("  API: http://localhost:8080");
        System.out.println("===========================================");
    }
}
