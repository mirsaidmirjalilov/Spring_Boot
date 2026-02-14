package com.example.demo.service.impl;

import com.example.demo.dto.BookCreateDTO;
import com.example.demo.dto.BookResponseDTO;
import com.example.demo.service.BookService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    private final JdbcTemplate jdbcTemplate;

    public BookServiceImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void createBook(BookCreateDTO creator) {
        jdbcTemplate.update("insert into books(name, author) values (?, ?)", creator.name(), creator.author());
        System.out.println("Book created successfully 🎉🎉🎉" );
    }

    @Override
    public List<BookResponseDTO> findAll() {
        List<BookResponseDTO> books = jdbcTemplate.query("select * from books;", (rs, rowNum) -> new BookResponseDTO(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("author")
        ));
        return books.isEmpty() ? Collections.emptyList() : books;
    }
}
