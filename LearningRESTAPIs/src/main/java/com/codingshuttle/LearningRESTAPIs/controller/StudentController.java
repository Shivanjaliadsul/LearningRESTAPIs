package com.codingshuttle.LearningRESTAPIs.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codingshuttle.LearningRESTAPIs.dto.StudentDto;

@RestController
public class StudentController {

    @GetMapping("/student")
    public StudentDto getStudent(){
        return new StudentDto(623L, "Shiv", "shivanjaliadsul19@gmail.com");
    }
    
}

