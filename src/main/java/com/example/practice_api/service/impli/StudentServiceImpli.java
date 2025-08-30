package com.example.practice_api.service.impli;

import com.example.practice_api.dto.StudentDto;
import com.example.practice_api.entity.Student;
import com.example.practice_api.repository.StudentRepository;
import com.example.practice_api.service.StudentService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class StudentServiceImpli implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    public StudentServiceImpli(StudentRepository studentRepository, ModelMapper modelMapper) {
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream()
                .map(student -> new StudentDto(
                        student.getId(),
                        student.getName(),
                        student.getEmail(),
                        student.getField()
                ))
                .toList();

    }

    @Override
    public StudentDto getStudentbyId(Long id) {
       Student student = (Student) studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("student not found with id "+ id));
    StudentDto studentDto = modelMapper.map(student , StudentDto.class);
    return studentDto;
    }
}

