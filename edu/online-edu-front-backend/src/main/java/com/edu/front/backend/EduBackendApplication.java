package com.edu.front.backend;

import com.edu.front.backend.utils.MD5;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EduBackendApplication {

    public static void main(String[] args) {
        System.out.println(MD5.encrypt("admin"));
        SpringApplication.run(EduBackendApplication.class, args);
    }

}
