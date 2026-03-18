package com.example.demo.controller;

import com.example.demo.DTO.DashBordResponse;
import com.example.demo.service.dashboard.DashBoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashBordController {
    private final DashBoardService dashBoardService;

    @GetMapping("/dashboard")
    public DashBordResponse dashboard() throws ExecutionException, InterruptedException {
        return dashBoardService.getDashBordResponse();
    }
}
