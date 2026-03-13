package com.example.demo.controller;

import com.example.demo.dto.person.AddressDTO;
import com.example.demo.dto.person.PassportDTO;
import com.example.demo.dto.person.PersonDTO;
import com.example.demo.dto.person.PersonRequest;
import com.example.demo.entity_domain.Person;
import com.example.demo.mapper.PersonMapper;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/person")
public class PersonController {
    private final PersonMapper personMapper;

    public PersonController(PersonMapper personMapper) {
        this.personMapper = personMapper;
    }

    @Operation(summary = "endpoint to create Person manually")
    @GetMapping("/toEntity")
    public Person toEntity() {
        return personMapper.toEntity(
                new PersonDTO("adsa", 34),
                new AddressDTO("adaff", "iwf", "123 sqwr"),
                new PassportDTO("AD", "12341")
        );
    }

    @Operation(summary = "endpoint to create Person from request")
    @GetMapping("/toEntity2")
    public Person toEntity2(@RequestBody PersonRequest request) {
        return personMapper.toEntity2(request.personDTO(),request.addressDTO(),request.passportDTO());
    }

    @Operation(summary = "endpoint to create PersonDTO manually")
    @GetMapping("/toDTO")
    public PersonDTO toDTO() {
        return personMapper.toDTO(
                new Person(
                        "1",
                        "wfnw",
                        "123",
                        "wplfw",
                        "iwhfnwf",
                        "wkof",
                        "1234",
                        "AD"

                )
        );
    }
}
