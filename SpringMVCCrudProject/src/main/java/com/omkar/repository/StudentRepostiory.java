package com.omkar.repository;

import com.omkar.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Repository
public class StudentRepostiory {

    Map<Integer, Student> studentDb;

    public StudentRepostiory(Map<Integer, Student> studentDb){
        this.studentDb=studentDb;
    }


    public Student save(Student student){
        studentDb.put(student.getId(),student);
        return student;
    }


    public Student findById(Integer id){
        Student found = studentDb.getOrDefault(id,null);
        return found;

    }

    public List<Student> findAll(){
        return new ArrayList<Student>(studentDb.values());
    }





}
