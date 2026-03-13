package com.example.demo.dto.person;

public record PersonRequest(
     PersonDTO personDTO,
     AddressDTO addressDTO,
     PassportDTO passportDTO
) {
}
