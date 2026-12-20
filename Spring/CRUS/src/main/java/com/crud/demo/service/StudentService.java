package com.crud.demo.service;

import com.crud.demo.model.Student;
import com.crud.demo.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
            this.studentRepository=studentRepository;
    }

    public Student create(Student student){
          return studentRepository.save(student);
    }

    public Optional<Student> get(Long id) {
        return studentRepository.findById(id);
    }


    public List<Student>getStudents(){
        return studentRepository.findAll();
    }

    @Transactional
    public Optional<Student> updateStudent(Long id, Student updatedStudent) {

        return studentRepository.findById(id).map(existingStudent -> {

            existingStudent.setName(updatedStudent.getName());
            existingStudent.setEmail(updatedStudent.getEmail());
            existingStudent.setAge(updatedStudent.getAge());



            return existingStudent;
        });
    }
    
       public boolean DeleteStudent(Long id){
            if (!studentRepository.existsById(id)) {
                return false;
            }

            studentRepository.deleteById(id);
            return true;
    }


}
