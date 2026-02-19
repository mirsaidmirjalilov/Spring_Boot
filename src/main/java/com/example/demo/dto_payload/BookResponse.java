package com.example.demo.dto_payload;

public record BookResponse(
        Long id,
        String name,
        String author,
        Integer year,
        Double price,
        Integer pages
) {
}
