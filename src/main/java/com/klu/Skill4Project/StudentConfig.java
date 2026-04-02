package com.klu.Skill4Project;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentConfig {

    @Bean
    public Student student() {
        Student s = new Student(102, "John", "AI", 4);
        s.setCourse("Artificial Intelligence");
        s.setYear(4);
        return s;
    }
}