package com.tcs.repository;

import com.tcs.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Repository
public class StudentRepository {
    Map<Integer, Student> studentDB;

    public StudentRepository(){
        studentDB=new HashMap<>();
    }

    public Student save(Student student){
        studentDB.put(student.getId(),student);
        return student;
    }
    public Student get(Integer id){
        return studentDB.getOrDefault(id,null);
    }
    public List<Student> getAll(){
        return new ArrayList<>(studentDB.values());
    }
}
