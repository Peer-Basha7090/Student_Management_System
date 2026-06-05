package com.StudentManagementSystem.StudentManagementSystem.Controller;

import com.StudentManagementSystem.StudentManagementSystem.RequestDto.StudentRequestDto;
import com.StudentManagementSystem.StudentManagementSystem.ResponseDTo.StudentResponseDto;
import com.StudentManagementSystem.StudentManagementSystem.Service.StudentService;
import com.StudentManagementSystem.StudentManagementSystem.Service.StudentServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Student")
@RequiredArgsConstructor
public class StudentController {

    private  final StudentService studentService;

    @GetMapping("/getAllStudents")
    public ResponseEntity<List<StudentResponseDto>> getAllstudents()
    {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PostMapping("/addStudent")
    public  ResponseEntity<StudentResponseDto> createStudent(@Valid  @RequestBody StudentRequestDto requestDto)
    {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.createStudent(requestDto));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<StudentResponseDto> getByid(@PathVariable Long id)
    {
        return  ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent(@PathVariable Long id,@Valid @RequestBody StudentRequestDto studentRequestDto)
    {
        return  ResponseEntity.ok(
                studentService.updateStudent(id, studentRequestDto));
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id)
    {
        studentService.deleteStudenById(id);
        return "Student id "+id+" is Successfully Deleted.. ";
    }
}
