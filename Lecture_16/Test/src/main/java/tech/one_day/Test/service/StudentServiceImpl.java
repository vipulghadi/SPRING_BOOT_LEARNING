package tech.one_day.Test.service;


import org.springframework.stereotype.Service;
import tech.one_day.Test.dto.StudentRequestDto;
import tech.one_day.Test.dto.StudentResponseDto;
import tech.one_day.Test.entity.StudentEntity;
import tech.one_day.Test.exception.DuplicateResourceException;
import tech.one_day.Test.exception.ResourceNotFoundException;
import tech.one_day.Test.repository.StudentRepository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements  StudentService{
    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    private StudentResponseDto convertTODto(StudentEntity student){
        return new StudentResponseDto(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getIsDeleted()
        );

    }

    @Override
    public StudentResponseDto createStudent(StudentRequestDto dto) {

        //check student with email exist or not if Exist

        Optional<StudentEntity>studentExists=getByEmail(dto.getEmail(),false);
        if(studentExists.isPresent()){
            throw new DuplicateResourceException("student with email already exists");
        }
        StudentEntity savedStudent=studentRepository.save(
                new StudentEntity(dto.getName(), dto.getEmail(), false)
        );
        return convertTODto(savedStudent);
    }

    @Override
    public StudentResponseDto getStudent(Long id){
        StudentEntity student=studentRepository.findById(id).filter(
                s->!s.getIsDeleted())
                .orElseThrow(()->
                    new ResourceNotFoundException("student not found"));
        return convertTODto(student);

    }

    @Override
    public List<StudentResponseDto> getAllStudents(){
        return studentRepository.findByIsDeletedFalse()
                .stream()
                .map(this::convertTODto)
                .toList();
    }

    @Override
    public StudentResponseDto updateStudent(Long id, StudentRequestDto dto){
     StudentEntity student=studentRepository.findById(id).
             filter(s->!s.getIsDeleted()).
             orElseThrow(()->
                 new ResourceNotFoundException("student not found")
             );

     //check wheather email is already present or nor
        Optional<StudentEntity>studentByEmail=getByEmail(dto.getEmail(),false);



        if(studentByEmail.isPresent()){
            System.out.println(studentByEmail.get().getId());
            System.out.println(student.getId());
           if( studentByEmail.get().getId()!=student.getId()){
               throw  new DuplicateResourceException("email already exists");
           }
        }
     student.setName(dto.getName());
     student.setEmail(dto.getEmail());
     StudentEntity updatedStudent = studentRepository.save(student);
        return convertTODto(updatedStudent);
    }

    @Override
    public void deleteStudent(Long id) {

        StudentEntity student = studentRepository.findById(id)
                .filter(s -> !s.getIsDeleted())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found"));

        student.setIsDeleted(true);

        studentRepository.save(student);
    }

    public StudentEntity isExist(Long id,Boolean isDeleted){
        return studentRepository.findById(id)
                .filter((s)->s.getIsDeleted()==isDeleted)
                .orElse(null);

    }

    @Override
    public Optional<StudentEntity> getByEmail(String email,Boolean isDeleted){
        return studentRepository.findByEmail(email)
                .filter((s->s.getIsDeleted()==isDeleted));

    }
}


