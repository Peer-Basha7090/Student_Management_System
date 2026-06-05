package com.StudentManagementSystem.StudentManagementSystem.ModelMapper;

import com.StudentManagementSystem.StudentManagementSystem.ResponseDTo.StudentResponseDto;
import com.StudentManagementSystem.StudentManagementSystem.StudentEntity.Student;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EntityToStudentResponseDTo {

    private final ModelMapper modelMapper;

   public StudentResponseDto ConvertToResponseDTO(Student student)
   {
            return modelMapper.map(student,StudentResponseDto.class);
   }

   public List<StudentResponseDto> convertListofStufentsToResponseDto(List<Student> students)
   {
       return students.stream().map(this::ConvertToResponseDTO).toList();
   }
}
