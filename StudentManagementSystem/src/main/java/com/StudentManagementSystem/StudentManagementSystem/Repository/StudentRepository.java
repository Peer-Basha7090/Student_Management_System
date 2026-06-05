package com.StudentManagementSystem.StudentManagementSystem.Repository;

import com.StudentManagementSystem.StudentManagementSystem.StudentEntity.Student;
import org.springframework.data.annotation.ReadOnlyProperty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
}
