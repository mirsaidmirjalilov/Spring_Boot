package com.example.demo.controller;

import com.example.demo.dto.BookCreateDTO;
import com.example.demo.dto.BookResponseDTO;
import com.example.demo.interfacee.BookService;
import com.example.demo.property.MailingProperty;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class HomeController {
    @Value("${g58.message}")
    private String message;

    private final MailingProperty mailingProperty;
    private final BookService bookService;

    public HomeController(MailingProperty mailingProperty, BookService bookService) {
        this.mailingProperty = mailingProperty;
        this.bookService = bookService;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<BookResponseDTO> books = bookService.findAll();
        model.addAttribute("books", books);
        return "home";
    }

    @PostMapping("/create-book")
    public String createBook(@ModelAttribute BookCreateDTO bookCreateDTO) {
        bookService.createBook(bookCreateDTO);
        return "create-book";
    }

    @GetMapping("/create-book")
    public String createBookPage() {
        return "create-book";
    }
}
