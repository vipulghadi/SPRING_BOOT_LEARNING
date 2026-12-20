package com.tcs.controller;


import com.tcs.entity.Student;
import com.tcs.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private  StudentService studentService;
    public  StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping()
    public ResponseEntity<Student> create( @RequestBody  Student student){
       Student studentResp=studentService.createStudent(student);
       return ResponseEntity.ok(
               studentResp
       );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> get(@PathVariable int id){
        Student studentResp=studentService.getStudent(id);
        return ResponseEntity.ok(studentResp);
    }

    @GetMapping()
    public ResponseEntity<List<Student>> getAll(){
        List<Student> studentResp=studentService.getAllStudents();
        return ResponseEntity.ok(studentResp);
    }


}
