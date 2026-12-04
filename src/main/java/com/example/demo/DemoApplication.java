package com.example.demo;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DemoApplication {  

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(PlannerService plannerService) {
        return args -> {

            plannerService.processSmartTask("Uhm...I want to wash the dishes at half past six in the evening,uh....yeah.");

            System.out.println("------- Tasks saved to the database --------");
        };
    }

}






