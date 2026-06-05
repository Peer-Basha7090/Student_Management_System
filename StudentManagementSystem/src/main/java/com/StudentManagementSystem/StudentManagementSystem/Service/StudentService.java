package com.StudentManagementSystem.StudentManagementSystem.Service;

import com.StudentManagementSystem.StudentManagementSystem.RequestDto.StudentRequestDto;
import com.StudentManagementSystem.StudentManagementSystem.ResponseDTo.StudentResponseDto;

import java.util.List;

public interface StudentService {

     public StudentResponseDto createStudent(StudentRequestDto requestDto);

     public List<StudentResponseDto> getAllStudents();

     public StudentResponseDto getStudentById(Long id);

     public  StudentResponseDto updateStudent(Long id,StudentRequestDto requestDto);

     public  void deleteStudenById(Long id);
}
