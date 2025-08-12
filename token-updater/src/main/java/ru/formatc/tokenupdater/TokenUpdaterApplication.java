package ru.formatc.tokenupdater;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TokenUpdaterApplication {

    public static void main(String[] args) {
        SpringApplication.run(TokenUpdaterApplication.class, args);
    }

}
