package com.university.employment;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the University Employment Data Analytics Platform.
 */
@SpringBootApplication
@MapperScan("com.university.employment.mapper")
public class EmploymentPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmploymentPlatformApplication.class, args);
    }
}

