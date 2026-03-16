package com.inayat.librarymanagement.controllers;

import com.inayat.librarymanagement.dtos.request.CreateBookRequest;
import com.inayat.librarymanagement.dtos.request.UpdateBookRequest;
import com.inayat.librarymanagement.dtos.response.ApiResponse;
import com.inayat.librarymanagement.dtos.response.BookDto;
import com.inayat.librarymanagement.services.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @PostMapping
    public ResponseEntity<ApiResponse<BookDto>> addBook(@Valid @RequestBody CreateBookRequest request) {
        ApiResponse<BookDto> body = bookService.addBook(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<BookDto>>> getAllBooks() {
        return ResponseEntity.ok().body(bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookDto>> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok().body(bookService.getBookById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BookDto>> updateBookById(@PathVariable Long id, @Valid @RequestBody UpdateBookRequest request) {
        return ResponseEntity.ok().body(bookService.updateBookById(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBookById(@PathVariable Long id) {
        return ResponseEntity.ok().body(bookService.deleteBookById(id));
    }
}
