package com.inayat.librarymanagement.dtos.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterMemberRequest(
        @NotBlank(message = "Name can not be blank.")
        @Size(min = 2, message = "Name must be 2 or more characters.")
        String name,

        @Email(message = "Please provide a valid email.")
        @NotBlank(message = "Must provide email address to register.")
        String email
) {
}
