package com.StudentManagementSystem.StudentManagementSystem.Service;


import com.StudentManagementSystem.StudentManagementSystem.ModelMapper.EntityToStudentResponseDTo;
import com.StudentManagementSystem.StudentManagementSystem.Repository.StudentRepository;
import com.StudentManagementSystem.StudentManagementSystem.RequestDto.StudentRequestDto;
import com.StudentManagementSystem.StudentManagementSystem.ResponseDTo.StudentResponseDto;
import com.StudentManagementSystem.StudentManagementSystem.StudentEntity.Student;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{

    private  final  ModelMapper modelMapper;

    private final StudentRepository repository;

    private final EntityToStudentResponseDTo entityToStudentResponseDTo;

    @Override
    public StudentResponseDto createStudent(StudentRequestDto requestDto) {

        Student student = modelMapper.map(requestDto,Student.class);

        Student saveStudent = repository.save(student);
        return modelMapper.map(saveStudent,StudentResponseDto.class);
    }

    @Override
    public List<StudentResponseDto> getAllStudents() {

        List<Student> student = repository.findAll();

        return entityToStudentResponseDTo.convertListofStufentsToResponseDto(student);

    }

    @Override
    public StudentResponseDto getStudentById(Long id) {

        Student student = repository.findById(id).orElseThrow(()-> new RuntimeException("Student id "+id+"  not found"));
        return modelMapper.map(student,StudentResponseDto.class);
    }

    @Override
    public StudentResponseDto updateStudent(Long id, StudentRequestDto requestDto) {
        Student student = repository.findById(id).orElseThrow(()-> new RuntimeException("Student id "+id+"  not found"));
       student.setName(requestDto.getName());
       student.setEmail(requestDto.getEmail());
       student.setPhone(requestDto.getPhone());
       student.setDob(requestDto.getDob());
       student.setGender(requestDto.getGender());
       student.setAddress(requestDto.getAddress());

       Student updated =repository.save(student);
       StudentResponseDto responseDto= modelMapper.map(updated,StudentResponseDto.class);


        return responseDto;
    }

    @Override
    public void deleteStudenById(Long id) {

        Student student = repository.findById(id).orElseThrow(()-> new RuntimeException("Student id "+id+" is not found"));

        repository.delete(student);


        /*   OR

         if(!repository.existsById(id))
        {
            throw new RuntimeException("Student id "+id+" is not found"));
        }
        repository.deleteById(id);

         */
    }
}
