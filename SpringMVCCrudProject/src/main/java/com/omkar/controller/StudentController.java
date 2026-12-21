package com.omkar.controller;


import com.omkar.entity.Student;
import com.omkar.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }




    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
       Student studentRes= studentService.createStudent(student);
       if(studentRes==null){
           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
       }
       return ResponseEntity.status(HttpStatus.CREATED).body(studentRes);

    }


    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable("id") int id){
          Student resp = studentService.getStudentById(id);

          if(resp==null){
              return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
          }
          return ResponseEntity.status(HttpStatus.OK).body(resp);


    }

    @GetMapping
    public ResponseEntity<List<Student> >getAllStudents(){
       List<Student> students =studentService.getAllStudents();
       if(students.isEmpty()){
           return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
       }
       return ResponseEntity.ok(students);

    }






}
