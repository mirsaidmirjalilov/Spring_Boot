package com.example.demo.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class SimpleService {

    private final ExecutorService executorService =  Executors.newFixedThreadPool(10);

    @Async
    public void sendMessage() {
        log.info("sendMessage is starting. Time: {}", new Date());

        try {
            TimeUnit.SECONDS.sleep(5);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        log.info("sendMessage is sent. Time: {}", new Date());
        /// throw new RuntimeException("Xatolik sodir buldi............");
    }

    @Async
    public Future<String> sendString() {
        return executorService.submit(() -> {
            log.info("sendString is starting. Time: {}", new Date());
            Thread.sleep(2000);
            log.info("sendString is sent. Time: {}", new Date());
            return "String sent";
        });
    }
}
