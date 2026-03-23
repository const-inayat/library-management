package com.inayat.librarymanagement.dtos.response;

import com.inayat.librarymanagement.entities.Status;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record LoansDto (
        Long id,
        Long bookId,
        Long memberId,
        LocalDateTime borrowDate,
        LocalDate dueDate,
        LocalDateTime returnedDate,
        Status status
) {
}
