package com.example.practice_api.service;

import com.example.practice_api.dto.StudentDto;

import java.util.List;

public interface StudentService {
    List<StudentDto> getAllStudents() ;

    StudentDto getStudentbyId(Long id);
}
