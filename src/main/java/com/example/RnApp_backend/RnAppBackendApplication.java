package com.example.RnApp_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = {"com.example.rnappbackend.entity", "com.example.RnApp_backend.entity"})
@EnableJpaRepositories(basePackages = {"com.example.RnApp_backend.repository", "com.example.rnappbackend.repository"})
public class RnAppBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(RnAppBackendApplication.class, args);
    }
}