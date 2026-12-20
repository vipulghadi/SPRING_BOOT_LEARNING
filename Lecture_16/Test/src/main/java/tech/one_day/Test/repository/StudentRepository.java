package tech.one_day.Test.repository;

import tech.one_day.Test.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    List<StudentEntity> findByIsDeletedFalse();
    Optional<StudentEntity> findByEmail(String email);

}