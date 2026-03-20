package com.inayat.librarymanagement.dtos.response;

import java.time.LocalDateTime;

public record BorrowResponse(
        Long loanId,
        LocalDateTime dueDate,
        Integer availableCopies
) {
}
