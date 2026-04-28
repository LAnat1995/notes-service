package com.github.lanat.notesservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NotesServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(NotesServiceApplication.class, args);
        System.out.println("Я Вас категорически приветствую!");
    }
}
