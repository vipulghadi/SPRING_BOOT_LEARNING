package tech.one_day.Test.service;

import tech.one_day.Test.dto.StudentRequestDto;
import tech.one_day.Test.dto.StudentResponseDto;
import tech.one_day.Test.entity.StudentEntity;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    StudentResponseDto createStudent(StudentRequestDto dto);
    StudentResponseDto getStudent(Long id);
    List<StudentResponseDto> getAllStudents();
    StudentResponseDto updateStudent(Long id,StudentRequestDto dto);
    void deleteStudent(Long id);

    StudentEntity isExist(Long id,Boolean isDeleted);
    Optional<StudentEntity> getByEmail(String email, Boolean isDeleted);
}
