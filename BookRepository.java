package com.example.bookapi.repository;

import com.example.bookapi.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // No need to write any code – Spring Data JPA provides built-in methods
}
