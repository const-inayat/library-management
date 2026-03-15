package com.inayat.librarymanagement.dtos.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateBookRequest {
    @NotBlank(message = "Title can not be blank or empty.")
    private String title;

    @NotBlank(message = "Must provide author name.")
    private String author;

    @NotBlank(message = "ISBN can not be blank.")
    private String isbn;

    @NotNull
    @Min(1)
    private Integer totalCopies;
}
