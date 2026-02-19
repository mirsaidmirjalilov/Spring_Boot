package com.example.demo.service;

import com.example.demo.dto_payload.BookCreate;
import com.example.demo.dto_payload.BookResponse;
import com.example.demo.entity_domain.Book;
import com.example.demo.repository.book.BookDTO;
import com.example.demo.repository.book.GetBookDTO;

import java.util.List;

public interface BookService {
    BookResponse create(BookCreate bookCreate);

    List<Book> findAll();

    Book findById(Long id);

    BookResponse findByName(String name);

    List<BookResponse> findByParams(String name, Double price);

    List<BookResponse> findByPriceBetween(Double fromPrice, Double toPrice);

    List<BookResponse> findByYearBetween(Integer fromYear, Integer toYear);

    List<GetBookDTO> getBooksByName(String name);

    List<BookDTO> getBooksByName2(String name);
}
