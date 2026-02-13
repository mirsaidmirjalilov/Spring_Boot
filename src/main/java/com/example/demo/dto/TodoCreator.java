package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TodoCreator(
        @NotBlank
        @Size(min = 3, max = 100)
        String title,
        @NotNull
        @Min(1)
        Integer priority
) {
}
