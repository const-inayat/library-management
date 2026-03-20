package com.inayat.librarymanagement.dtos.response;

import java.time.LocalDateTime;

public record ReturnResponse(
        Long id,
        LocalDateTime returnedDate,
        Integer availableCopies
) {
}
