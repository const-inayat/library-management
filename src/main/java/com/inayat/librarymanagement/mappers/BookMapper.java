package com.inayat.librarymanagement.mappers;

import com.inayat.librarymanagement.dtos.request.CreateBookRequest;
import com.inayat.librarymanagement.dtos.request.UpdateBookRequest;
import com.inayat.librarymanagement.dtos.response.BookDto;
import com.inayat.librarymanagement.entities.Book;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDto toBookRecord(Book book);
    Book toBook(CreateBookRequest request);
    void updateBook(UpdateBookRequest request, @MappingTarget Book book);
}