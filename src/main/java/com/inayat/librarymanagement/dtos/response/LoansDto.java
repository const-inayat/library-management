package com.inayat.librarymanagement.dtos.response;

import com.inayat.librarymanagement.entities.Status;

import java.time.LocalDateTime;

public record LoansDto (
        Long id,
        BookDto book,
        MemberDto member,
        LocalDateTime borrowDate,
        LocalDateTime dueDate,
        LocalDateTime returnedDate,
        Status status
) {
}
