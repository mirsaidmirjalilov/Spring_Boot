package com.example.demo.service.hwservice;

import com.example.demo.dto_payload.hwDTOs.studentDTOs.StudentCreate;
import com.example.demo.dto_payload.hwDTOs.studentDTOs.StudentResponse;
import com.example.demo.entity_domain.hw.Student;

import java.util.List;

public interface StudentService {
    StudentResponse create(StudentCreate studentCreate);

    List<Student> findAll();

    StudentResponse findByFirstName(String name);
}
