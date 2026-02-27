package com.example.demo.service;

import com.example.demo.dto.UserCreator;
import com.example.demo.dto.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {
    UserResponse create(UserCreator creator);

    UserResponse findById(Long id);

    void deleteById(Long id);

    void deleteByIdV2(Long id);

    List<UserResponse> findAll();

    Page<UserResponse> findAll(Pageable pageable);
}
