package com.inayat.librarymanagement.exceptions;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ConstraintMessageResolver {
    private static final Map<String, String> CONSTRAINT_MESSAGES = Map.of(
            "books.isbn", "Book with this ISBN already exists",
            "members.email", "Email already registered"
    );

    public String resolveMessage(String errorMessage) {
        for (var entry : CONSTRAINT_MESSAGES.entrySet()) {
            if (errorMessage.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        return "Database constraint violation";
    }
}
