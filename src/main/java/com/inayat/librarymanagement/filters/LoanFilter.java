package com.inayat.librarymanagement.filters;

import com.inayat.librarymanagement.entities.Status;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record LoanFilter(
        Status status,
        Long memberId,
        LocalDate dueDate,
        Boolean overdue,
        LocalDateTime loansBetween
) {
}
