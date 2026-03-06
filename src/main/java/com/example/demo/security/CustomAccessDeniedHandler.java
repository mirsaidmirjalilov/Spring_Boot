package com.example.demo.security;

import com.example.demo.dto.ErrorDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;


@Component
public class CustomAccessDeniedHandler implements AccessDeniedHandler {
    private final ObjectMapper objectMapper;

    public CustomAccessDeniedHandler(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws ServletException, IOException {
        accessDeniedException.printStackTrace();
        String errorPath = request.getRequestURI();
        String errorMessage = "Custom...Sizda bu url uchun ROLE mavjud emas."; // accessDeniedException.getMessage();
        Integer errorCode = 403; // Forbidden
        ErrorDto errorDto = new ErrorDto(errorMessage, errorPath, errorCode);
        response.setStatus(errorCode);
        ServletOutputStream outputStream = response.getOutputStream();
        objectMapper.writeValue(outputStream, errorDto);
    }
}
