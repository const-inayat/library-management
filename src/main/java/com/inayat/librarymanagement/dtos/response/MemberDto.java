package com.inayat.librarymanagement.dtos.response;

import java.time.LocalDateTime;

public record MemberDto(
        Long id,
        String name,
        String email,
        LocalDateTime membershipDate
) {
}
