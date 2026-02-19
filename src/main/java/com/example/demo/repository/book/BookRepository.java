package com.example.demo.repository.book;

import com.example.demo.entity_domain.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book,Long> {
    Optional<Book> findByName(String name);

    Optional<Book> findByNameIgnoreCase(String name);

    List<Book> findAllByNameIgnoreCaseStartsWithAndPriceGreaterThanEqual(String name, Double price);

    List<Book> findAllByPriceBetween(Double priceAfter, Double priceBefore);

    List<Book> findAllByYearBetween(Integer yearAfter, Integer yearBefore);

    @Query("select new com.example.demo.repository.book.BookDTO(b.id, b.name,b.author) from Book b where b.name ilike %:name% ")
//    @Query(value = "select b.id, b.name, b.author from books b where b.name ilike concat('%', :name, '%')", nativeQuery = true)
//    @Query(name = "Book.getBooksByName")
    List<GetBookDTO> getBooksByName(@Param("name") String name);

    @Query(name = "Book.getBooksByName")
    List<BookDTO> getBooksByName2(@Param("name") String name);
}
