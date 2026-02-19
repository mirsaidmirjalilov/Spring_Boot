package com.example.demo.dto_payload.hwDTOs.studentDTOs;

import com.example.demo.entity_domain.hw.Group;

public record StudentResponse(
        Long id,
        String firstName,
        String lastName,
        Integer age,
        Integer birthYear,
        Group group
) {
}
