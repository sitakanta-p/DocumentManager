package com.example.documentmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DocumentManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DocumentManagerApplication.class, args);
        System.out.println("Access the application at: http://localhost:8080");
        System.out.println("H2 Database Console: http://localhost:8080/h2-console");
    }
}
