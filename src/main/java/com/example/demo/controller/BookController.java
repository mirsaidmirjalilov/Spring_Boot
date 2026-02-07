package com.example.demo.controller;

import com.example.demo.dto.BookCreateDto;
import org.springframework.beans.factory.annotation.Value;
/// import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class BookController {
    /// private final JdbcTemplate jdbcTemplate;

//    public BookController(JdbcTemplate jdbcTemplate) {
//        this.jdbcTemplate = jdbcTemplate;
//    }
    @GetMapping("/book/create")
    public String createBookPage() {
        return "createBook";
    }

    @PostMapping("/book/create")
    @ResponseBody
    public String createBook(@ModelAttribute BookCreateDto bookCreateDto) {
        System.out.println("dto: " + bookCreateDto);
        return "Done";
    }
}
