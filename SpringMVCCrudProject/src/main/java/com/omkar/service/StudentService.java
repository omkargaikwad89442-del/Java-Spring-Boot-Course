package com.omkar.service;


import com.omkar.entity.Student;
import com.omkar.repository.StudentRepostiory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    StudentRepostiory studentRepostiory;

    public StudentService(StudentRepostiory studentRepostiory) {
        this.studentRepostiory = studentRepostiory;
    }






    public Student createStudent(Student student){

       return studentRepostiory.save(student);
    }
    public Student getStudentById(Integer id){

        return studentRepostiory.findById(id);

    }

    public List<Student> getAllStudents(){
        return studentRepostiory.findAll();
    }



}
