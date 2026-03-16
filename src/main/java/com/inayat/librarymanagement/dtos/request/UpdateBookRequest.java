package com.inayat.librarymanagement.dtos.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateBookRequest(
        @NotBlank
        String title,

        @NotBlank
        String author,

        @Min(1)
        @NotNull
        Integer totalCopies
) {
}
