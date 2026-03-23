package com.inayat.librarymanagement.services;

import com.inayat.librarymanagement.dtos.request.BookFilterDto;
import com.inayat.librarymanagement.dtos.request.CreateBookRequest;
import com.inayat.librarymanagement.dtos.request.UpdateBookRequest;
import com.inayat.librarymanagement.dtos.response.ApiResponse;
import com.inayat.librarymanagement.dtos.response.BookDto;
import com.inayat.librarymanagement.dtos.response.PagedResponse;
import com.inayat.librarymanagement.entities.Book;
import com.inayat.librarymanagement.exceptions.BookNotFoundException;
import com.inayat.librarymanagement.mappers.BookMapper;
import com.inayat.librarymanagement.mappers.PageMapper;
import com.inayat.librarymanagement.repositories.BookRepository;
import com.inayat.librarymanagement.specification.BookSpec;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookMapper bookMapper;
    private final BookRepository bookRepository;

    @Transactional
    public ApiResponse<BookDto> addBook(CreateBookRequest request) {
        var book = bookMapper.toBook(request);

        book.setAvailableCopies(request.totalCopies());

        var savedBook = bookRepository.save(book);

        var data = bookMapper.toDto(savedBook);

        return new ApiResponse<>(true, "Book added to library successfully.", data);
    }

    public ApiResponse<PagedResponse<BookDto>> getAllBooks(int page, int size, BookFilterDto filter, String sortBy) {
        if (!Set.of("title", "author").contains(sortBy)) {
            sortBy = "createdAt";
        }

        PageRequest pageRequest = PageRequest.of(page, size,  Sort.by(sortBy));

        Specification<Book> spec = Specification.where((root, query, cb) -> cb.conjunction());

        if (filter.title() != null) {
            spec = spec.and(BookSpec.hasTitle(filter.title()));
        }

        if (filter.author() != null) {
            spec = spec.and(BookSpec.hasAuthor(filter.author()));
        }

        var books = bookRepository.findAll(spec, pageRequest);

        var pagedResponse = PageMapper.mapper(books.map(bookMapper::toDto));

        return new ApiResponse<>(true, "Fetched all books successfully.", pagedResponse);
    }

    public ApiResponse<BookDto> getBookById(Long id) {
        var book = bookRepository.findById(id).orElseThrow(BookNotFoundException::new);

        return new ApiResponse<>(
                true,
                "Book found successfully.",
                bookMapper.toDto(book));
    }

    @Transactional
    public ApiResponse<BookDto> updateBookById(Long id, UpdateBookRequest request) {
        var book = bookRepository.findById(id).orElseThrow(BookNotFoundException::new);

        int borrowedCopies = request.totalCopies() - book.getAvailableCopies();

        if (request.totalCopies() < borrowedCopies) {
            throw new IllegalStateException(
                    "Total copies cannot be less than borrowed copies"
            );
        }

        bookMapper.updateBook(request, book);
        book.setAvailableCopies(request.totalCopies() - borrowedCopies);

        var savedBook = bookRepository.save(book);

        return new ApiResponse<>(
                true,
                "Book updated successfully.",
                bookMapper.toDto(savedBook)
        );
    }

    @Transactional
    public void deleteBookById(Long id) {
        var book = bookRepository.findById(id).orElseThrow(BookNotFoundException::new);
        bookRepository.delete(book);
    }
}
