package com.example.demo.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "example")
public record ExampleYaml(
        String string,
        List<String> languages,
        List<String> languages2,
        Map<String, String> numbers
) {
}
