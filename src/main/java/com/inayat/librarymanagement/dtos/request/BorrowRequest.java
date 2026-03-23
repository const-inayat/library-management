package com.inayat.librarymanagement.dtos.request;

public record BorrowRequest(
        Long bookId,
        Long memberId
) {
}
