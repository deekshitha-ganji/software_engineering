package com.example.taskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point. @SpringBootApplication =
 *   @Configuration + @ComponentScan + @EnableAutoConfiguration
 *
 * Must sit in the ROOT package (com.example.taskmanager) so that component
 * scanning picks up controller/, service/, repository/, entity/, etc.
 */
@SpringBootApplication
public class TaskManagerApplication {
    public static void main(String[] args) {
        SpringApplication.run(TaskManagerApplication.class, args);
    }
}