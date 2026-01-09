package com.appdevix.appdevix_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class AppDevixApplication {

    public static void main(String[] args) {
        SpringApplication.run(AppDevixApplication.class, args);
    }

}
