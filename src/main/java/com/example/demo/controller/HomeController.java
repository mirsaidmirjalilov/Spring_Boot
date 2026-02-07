package com.example.demo.controller;

import com.example.demo.property.MailingProperty;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @Value("${g58.message}")
    private String message;

    private final MailingProperty mailingProperty;

    public HomeController(MailingProperty mailingProperty) {
        this.mailingProperty = mailingProperty;
    }

    @GetMapping("/")
    public String home(Model model) {
        System.out.println(mailingProperty);
        model.addAttribute("message", message);
        return "home";
    }
}
