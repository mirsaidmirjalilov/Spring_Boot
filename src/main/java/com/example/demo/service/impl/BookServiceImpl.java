package com.example.demo.service.impl;

import com.example.demo.dto_payload.BookCreate;
import com.example.demo.dto_payload.BookResponse;
import com.example.demo.entity_domain.Book;
import com.example.demo.repository.book.BookDTO;
import com.example.demo.repository.book.BookRepository;
import com.example.demo.repository.book.GetBookDTO;
import com.example.demo.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private BookRepository bookRepository;

    @Override
    public BookResponse create(BookCreate bookCreate) {
        Book book = Book.builder()
                .name(bookCreate.name())
                .author(bookCreate.author())
                .year(bookCreate.year())
                .price(bookCreate.price())
                .pages(bookCreate.pages())
                .build();
        Book save = bookRepository.save(book);

        return new BookResponse(
                save.getId(),
                save.getName(),
                save.getAuthor(),
                save.getYear(),
                save.getPrice(),
                save.getPages()
        );
    }

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Book findById(Long id) {
        return bookRepository.findById(id).isPresent() ? bookRepository.findById(id).get() : null;
    }

    @Override
    public BookResponse findByName(String name) {
        // Book book = bookRepository.findByName(name).isPresent() ? bookRepository.findByName(name).get() : null;

       /* return book == null ? null : new BookResponse(
                book.getId(),
                book.getName(),
                book.getAuthor(),
                book.getYear(),
                book.getPrice(),
                book.getPages()
        );*/

        return bookRepository.findByNameIgnoreCase(name)
                .map(book -> new BookResponse(book.getId(), book.getName(), book.getAuthor(), book.getYear(), book.getPrice(), book.getPages()))
                .orElse(null);
    }

    @Override
    public List<BookResponse> findByParams(String name, Double price) {
        return bookRepository.findAllByNameIgnoreCaseStartsWithAndPriceGreaterThanEqual(name, price).stream()
                .map(book -> new BookResponse(
                        book.getId(),
                        book.getName(),
                        book.getAuthor(),
                        book.getYear(),
                        book.getPrice(),
                        book.getPages()
                )).toList();
    }

    @Override
    public List<BookResponse> findByPriceBetween(Double fromPrice, Double toPrice) {
        return bookRepository.findAllByPriceBetween(fromPrice, toPrice).stream()
                .map(book -> new BookResponse(
                        book.getId(),
                        book.getName(),
                        book.getAuthor(),
                        book.getYear(),
                        book.getPrice(),
                        book.getPages()
                )).toList();
    }

    @Override
    public List<BookResponse> findByYearBetween(Integer fromYear, Integer toYear) {
        return bookRepository.findAllByYearBetween(fromYear, toYear).stream()
                .map(book -> new BookResponse(
                        book.getId(),
                        book.getName(),
                        book.getAuthor(),
                        book.getYear(),
                        book.getPrice(),
                        book.getPages()
                )).toList();
    }

    @Override
    public List<GetBookDTO> getBooksByName(String name) {
        return bookRepository.getBooksByName(name);
    }

    @Override
    public List<BookDTO> getBooksByName2(String name) {
        return bookRepository.getBooksByName2(name);
    }
}
