package com.example.demo.service.dashboard;

import com.example.demo.DTO.DashBordResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Service
@RequiredArgsConstructor
public class DashBoardService {
    private final DashBoardAsyncService dashBordAsyncService;

    public DashBordResponse getDashBordResponse() throws InterruptedException, ExecutionException {
        CompletableFuture<String> user = dashBordAsyncService.getUser();
        CompletableFuture<String> payments = dashBordAsyncService.getPayments();
        CompletableFuture<String> orders = dashBordAsyncService.getOrders();

        CompletableFuture.allOf(user, payments, orders).join();

        return new DashBordResponse(
                user.get(),
                orders.get(),
                payments.get()
        );
    }
}
