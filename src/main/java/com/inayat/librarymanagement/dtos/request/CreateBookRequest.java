package com.inayat.librarymanagement.dtos.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateBookRequest(
    @NotBlank(message = "Title can not be blank or empty.")
    String title,

    @NotBlank(message = "Must provide author name.")
    String author,

    @NotBlank(message = "ISBN can not be blank.")
    String isbn,

    @NotNull
    @Min(1)
    Integer totalCopies
){}
