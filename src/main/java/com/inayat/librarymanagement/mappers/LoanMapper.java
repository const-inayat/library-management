package com.inayat.librarymanagement.mappers;


import com.inayat.librarymanagement.dtos.response.LoansDto;
import com.inayat.librarymanagement.entities.BookLoan;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {
    public static LoansDto toDto(BookLoan loan) {
        return new LoansDto(
                loan.getId(),
                loan.getBook().getId(),
                loan.getMember().getId(),
                loan.getBorrowDate(),
                loan.getDueDate(),
                loan.getReturnedDate(),
                loan.getStatus()
        );
    }
}
