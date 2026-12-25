package com.omkar.filterdemo.controller;

import com.omkar.filterdemo.dto.StudentDto;
import com.omkar.filterdemo.service.StudentService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/students")
public class StudentController {

    @Autowired
private StudentService studentService;



@PostMapping

    public ResponseEntity<String> createStudent(@RequestBody StudentDto student, HttpServletResponse response){

      response.setHeader("requestid","55767");
      response.setStatus(HttpServletResponse.SC_NOT_FOUND);
      response.setContentType("application/json");
            studentService.createStudent(student);
           return ResponseEntity.ok("Done student posted");

    }










}
