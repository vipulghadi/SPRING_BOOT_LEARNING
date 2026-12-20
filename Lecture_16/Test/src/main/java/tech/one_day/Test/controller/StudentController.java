package tech.one_day.Test.controller;

import tech.one_day.Test.dto.StudentRequestDto;
import tech.one_day.Test.dto.StudentResponseDto;
import tech.one_day.Test.entity.StudentEntity;
import tech.one_day.Test.repository.StudentRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.one_day.Test.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    // POST
    @PostMapping
    public StudentResponseDto createStudent(@RequestBody StudentRequestDto dto) {
        return studentService.createStudent(dto);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public StudentResponseDto getStudentById(@PathVariable Long id) {
        return studentService.getStudent(id);
    }
    // GET ALL
    @GetMapping
    public List<StudentResponseDto> getAllStudents() {
        return studentService.getAllStudents();
    }


    // PUT
    @PutMapping("/{id}")
    public StudentResponseDto updateStudent(
            @PathVariable Long id,
            @RequestBody StudentRequestDto dto) {
          return studentService.updateStudent(id,dto);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }
}