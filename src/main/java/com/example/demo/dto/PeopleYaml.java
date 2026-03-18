package com.example.demo.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "people")
public record PeopleYaml(
        List<PersonProperties> person
) {
}
