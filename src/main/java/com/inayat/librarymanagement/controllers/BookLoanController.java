package com.inayat.librarymanagement.controllers;

import com.inayat.librarymanagement.dtos.response.ApiResponse;
import com.inayat.librarymanagement.dtos.response.BorrowResponse;
import com.inayat.librarymanagement.dtos.response.LoansDto;
import com.inayat.librarymanagement.dtos.response.ReturnResponse;
import com.inayat.librarymanagement.exceptions.LoanNotFoundException;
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

    @PostMapping("/{bookId}/borrow/{memberId}")
    public ResponseEntity<ApiResponse<BorrowResponse>> bookLoan(
            @PathVariable Long bookId,
            @PathVariable Long memberId
    ) {
        var bookLoaned = bookLoanService.loanBook(bookId, memberId);

        return ResponseEntity.status(HttpStatus.CREATED).body(bookLoaned);
    }

    @PostMapping("/{loanId}/return")
    public ResponseEntity<ApiResponse<ReturnResponse>> returnBook(
            @PathVariable Long loanId
    ){
        var bookReturned = bookLoanService.returnBook(loanId);

        return ResponseEntity.status(HttpStatus.CREATED).body(bookReturned);
    }

    @GetMapping
    public ApiResponse<List<LoansDto>> getAllLoans(){
        return bookLoanService.getAllLoans();
    }

    @ExceptionHandler(LoanNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleLoanNotFound(){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ApiResponse<>(false, "Loan not found", null)
        );
    }
}
