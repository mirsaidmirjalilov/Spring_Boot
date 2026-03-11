package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Schema(description = "DTO to create product")
@JsonIgnoreProperties(ignoreUnknown = true)
public record ProductRequest(
        @Schema(description = "name of product", example = "chort")
        @NotBlank(message = "Product name bo`sh bo`lmasligi kerak")
        String name,

        @Schema(description = "price of product", example = "12314", minimum = "1", defaultValue = "987654")
        @Positive
        Integer price
) {
}
