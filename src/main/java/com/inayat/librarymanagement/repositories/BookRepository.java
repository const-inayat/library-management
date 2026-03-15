package com.inayat.librarymanagement.repositories;

import com.inayat.librarymanagement.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long>{
    boolean existsByIsbn(String isbn);
}
