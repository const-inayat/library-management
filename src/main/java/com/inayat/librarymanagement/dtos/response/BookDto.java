package com.inayat.librarymanagement.dtos.response;

public record BookDto(
        Long id,
        String title,
        String author,
        String isbn,
        Integer totalCopies,
        Integer availableCopies
) {
}