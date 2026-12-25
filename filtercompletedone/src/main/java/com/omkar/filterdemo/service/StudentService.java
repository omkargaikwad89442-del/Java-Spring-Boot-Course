package com.omkar.filterdemo.service;


import com.omkar.filterdemo.dto.StudentDto;
import org.springframework.stereotype.Service;

@Service
public class StudentService {


    public String createStudent(StudentDto student){
        System.out.println("Student name :"+student.getName());
        System.out.println("Student age :"+student.getAge());
        System.out.println("Student Id :"+student.getId());

//        try{
//            Thread.sleep(5000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }


        return "created student ";
    }




}
