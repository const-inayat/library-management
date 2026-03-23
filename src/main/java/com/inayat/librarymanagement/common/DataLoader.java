package com.inayat.librarymanagement.common;

import com.inayat.librarymanagement.entities.Book;
import com.inayat.librarymanagement.repositories.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final BookRepository bookRepository;

    @Override
    public void run(String... args) {
        if (bookRepository.existsByIsbn("ISBN00001"))
            return;

        List<Book> books = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            Book book = new Book();
            book.setTitle("Book " + i);
            book.setAuthor("Author " + i);
            book.setIsbn("ISBN" + String.format("%05d", i));
            book.setTotalCopies((int) (Math.random() * 10) + 1);
            book.setAvailableCopies(book.getTotalCopies());
            books.add(book);
        }

        bookRepository.saveAll(books);
    }
}