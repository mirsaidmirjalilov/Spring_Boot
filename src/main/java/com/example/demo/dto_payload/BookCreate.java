package com.example.demo.dto_payload;

public record BookCreate(
         String name,
         String author,
         Integer year,
         Double price,
         Integer pages
) {
}
