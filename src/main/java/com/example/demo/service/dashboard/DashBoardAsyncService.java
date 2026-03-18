package com.example.demo.service.dashboard;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class DashBoardAsyncService {

    @Async
    public CompletableFuture<String> getUser() throws InterruptedException {
        Thread.sleep(2000);
        return  CompletableFuture.completedFuture("User: Mirsaid");
    }

    @Async
    public CompletableFuture<String> getOrders() throws InterruptedException {
        Thread.sleep(2000);
        return  CompletableFuture.completedFuture("Orders: 5");
    }

    @Async
    public CompletableFuture<String> getPayments() throws InterruptedException {
        Thread.sleep(2000);
        return  CompletableFuture.completedFuture("Payments: Paid");
    }
}
