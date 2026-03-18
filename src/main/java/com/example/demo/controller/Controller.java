package com.example.demo.controller;

import com.example.demo.service.SimpleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

@RestController
@RequestMapping("/async")
@RequiredArgsConstructor
public class Controller {
    private final SimpleService service;

//    public ExampleController(SimpleService service) {
//        this.service = service;
//    }

    @GetMapping("/sendMessage")
    public String sendMessage(){
        service.sendMessage();
        return "Xabar jo`natildi";
    }

    @GetMapping("/sentText")
    public String sentText() throws ExecutionException, InterruptedException {
        Future<String> stringFuture = service.sendString();
        return stringFuture.get();
    }
}
