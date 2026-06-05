package com.StudentManagementSystem.StudentManagementSystem.ResponseDTo;

import com.StudentManagementSystem.StudentManagementSystem.Enumarated.Gender;
import com.StudentManagementSystem.StudentManagementSystem.Enumarated.StudentStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class StudentResponseDto {

    private Long id;

    private String name;

    private String email;

    private String phone;

    private LocalDate dob;

    private Gender gender;

    private String address;

    private StudentStatus status;
}
