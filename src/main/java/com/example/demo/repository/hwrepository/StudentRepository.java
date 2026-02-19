package com.example.demo.repository.hwrepository;

import com.example.demo.dto_payload.hwDTOs.studentDTOs.StudentResponse;
import com.example.demo.entity_domain.hw.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    StudentResponse findByFirstName(String firstName);
}
