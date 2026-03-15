package com.inayat.librarymanagement.services;

import com.inayat.librarymanagement.dtos.request.CreateBookRequest;
import com.inayat.librarymanagement.dtos.response.ApiResponse;
import com.inayat.librarymanagement.dtos.response.BookDto;
import com.inayat.librarymanagement.exceptions.BookNotFoundException;
import com.inayat.librarymanagement.mappers.BookMapper;
import com.inayat.librarymanagement.repositories.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookMapper bookMapper;
    private final BookRepository bookRepository;

    public ApiResponse<BookDto> addBook(CreateBookRequest request){
        if(bookRepository.existsByIsbn(request.getIsbn())){
            throw new IllegalStateException("Book with ISBN already exists");
        }

        var book = bookMapper.toBook(request);

        book.setAvailableCopies(request.getTotalCopies());

        var savedBook  = bookRepository.save(book);

        var data = bookMapper.toBookRecord(savedBook);

        return new ApiResponse<>(true, "Books added to library successfully.", data);
    }

    public ApiResponse<List<BookDto>> getAllBooks(){
        var books = bookRepository.findAll();

        var bookRecords = books.stream()
                .map(bookMapper::toBookRecord)
                .toList();

        return new ApiResponse<>(true, "Fetched all books successfully.", bookRecords);
    }

    public  ApiResponse<BookDto> getBookById(Long id){
        var book = bookRepository.findById(id).orElseThrow(BookNotFoundException::new);

        return new ApiResponse<>(true, "Book found successfully.", bookMapper.toBookRecord(book));
    }
}
