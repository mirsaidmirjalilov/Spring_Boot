package com.example.demo.dto.auth;

public record TokenRequest(
        String username,
        String password
) {
}
