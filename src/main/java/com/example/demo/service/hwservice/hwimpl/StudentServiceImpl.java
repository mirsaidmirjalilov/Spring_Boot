package com.example.demo.service.hwservice.hwimpl;

import com.example.demo.dto_payload.hwDTOs.studentDTOs.StudentCreate;
import com.example.demo.dto_payload.hwDTOs.studentDTOs.StudentResponse;
import com.example.demo.entity_domain.hw.Group;
import com.example.demo.entity_domain.hw.Student;
import com.example.demo.repository.hwrepository.StudentRepository;
import com.example.demo.service.hwservice.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository repository;

    @Override
    public StudentResponse create(StudentCreate studentCreate) {
        Student student = Student.builder()
                .firstName(studentCreate.firstName())
                .lastName(studentCreate.lastName())
                .age(studentCreate.age())
                .birthYear(studentCreate.birthYear())
                .group(new Group())
                .build();

        Student save = repository.save(student);

        return new StudentResponse(
                save.getId(),
                save.getFirstName(),
                save.getLastName(),
                save.getAge(),
                save.getBirthYear(),
                save.getGroup()
        );
    }

    @Override
    public List<Student> findAll() {
        return repository.findAll();
    }

    @Override
    public StudentResponse findByFirstName(String name) {
        return repository.findByFirstName(name);
    }
}
