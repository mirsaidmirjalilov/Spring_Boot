package com.example.demo.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ErrorDto {
    private final String errorMessage;
    private final String errorPath;
    private final Integer errorCode;
    private final LocalDateTime timestamp;

    public ErrorDto(String errorMessage, String errorPath, Integer errorCode) {
        this.errorMessage = errorMessage;
        this.errorPath = errorPath;
        this.errorCode = errorCode;
        this.timestamp = LocalDateTime.now();
    }
}
