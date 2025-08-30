package com.example.practice_api.controller;

import com.example.practice_api.dto.StudentDto;

import com.example.practice_api.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class StudentControl {


    private final StudentService studentService;

    public StudentControl(StudentService studentService) {
        this.studentService = studentService;
    }

    /* public StudentControl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
*/

    @GetMapping("/ashish")
    public StudentDto getStudent1() {
        return new StudentDto(45L,"Ashish Verma","ashu369@gmail.com","Backend Engineer");
    }

    @GetMapping("/ashis/{id}")
    public StudentDto getStudenbyId() {
        return new StudentDto(55L,"Ashish Verma"  ,"ashu369@gmail.com" , "Backend Engineer");
    }

   /* @GetMapping("/student")
    public List<Student> getStudent() {
         return studentRepository.findAll();
    }*/

    @GetMapping("/student")
    public List<StudentDto> getAllStudent() {
        return studentService.getAllStudents();

    }

    @GetMapping("/students/{id}")
    public StudentDto getStudentbyId(@PathVariable Long id){
       return studentService.getStudentbyId(id);
    }

    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody) {

    }
}
