package com.example.demo.interfacee;

import com.example.demo.dto.BookCreateDTO;
import com.example.demo.dto.BookResponseDTO;

import java.util.List;

public interface BookService {
    void createBook(BookCreateDTO creator);

    List<BookResponseDTO> findAll();
}
