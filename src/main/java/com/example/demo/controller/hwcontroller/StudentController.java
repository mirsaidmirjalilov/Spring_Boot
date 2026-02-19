package com.example.demo.controller.hwcontroller;

import com.example.demo.dto_payload.hwDTOs.studentDTOs.StudentCreate;
import com.example.demo.dto_payload.hwDTOs.studentDTOs.StudentResponse;
import com.example.demo.entity_domain.hw.Student;
import com.example.demo.service.hwservice.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentController {
    private final StudentService studentService;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponse createStudent(@RequestParam StudentCreate creator) {
        return studentService.create(creator);
    }

    @GetMapping("/findAll")
    @ResponseStatus(HttpStatus.OK)
    public List<Student> findAllStudents() {
        return studentService.findAll();
    }

    @GetMapping("/findByFirstName")
    @ResponseStatus(HttpStatus.OK)
    public StudentResponse findByFirstName(@RequestParam String name) {
        return studentService.findByFirstName(name);
    }
}
