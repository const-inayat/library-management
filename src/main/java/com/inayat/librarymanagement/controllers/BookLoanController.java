package com.inayat.librarymanagement.controllers;

import com.inayat.librarymanagement.dtos.request.BorrowRequest;
import com.inayat.librarymanagement.dtos.response.*;
import com.inayat.librarymanagement.exceptions.LoanNotFoundException;
import com.inayat.librarymanagement.filters.LoanFilter;
import com.inayat.librarymanagement.services.BookLoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("loans")
public class BookLoanController {
    private final BookLoanService bookLoanService;

    @PostMapping
    public ResponseEntity<ApiResponse<BorrowResponse>> borrow(@RequestBody BorrowRequest request) {
        var borrowResponse = bookLoanService.borrow(request.bookId(), request.memberId());

        return ResponseEntity.status(HttpStatus.CREATED).body(borrowResponse);
    }

    @PostMapping("/{loanId}/return")
    public ResponseEntity<ApiResponse<ReturnResponse>> returnBook(
            @PathVariable Long loanId
    ){
        var bookReturned = bookLoanService.returnBook(loanId);

        return ResponseEntity.status(HttpStatus.CREATED).body(bookReturned);
    }

    @GetMapping
    public ApiResponse<PagedResponse<LoansDto>> getAllLoans(
            @RequestParam int page,
            @RequestParam int size,
            LoanFilter loanFilter,
            @RequestParam(required = false) String sort
    ){
        return bookLoanService.getAllLoans(page,  size, loanFilter, sort);
    }

    @ExceptionHandler(LoanNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleLoanNotFound(){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ApiResponse<>(false, "Loan not found", null)
        );
    }
}
