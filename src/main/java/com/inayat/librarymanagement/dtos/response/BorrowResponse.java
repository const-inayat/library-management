package com.inayat.librarymanagement.dtos.response;

import java.time.LocalDate;

public record BorrowResponse(
        Long loanId,
        LocalDate dueDate,
        Integer availableCopies
) {
}
