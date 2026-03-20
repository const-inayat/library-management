package com.inayat.librarymanagement.services;

import com.inayat.librarymanagement.dtos.response.ApiResponse;
import com.inayat.librarymanagement.dtos.response.BorrowResponse;
import com.inayat.librarymanagement.dtos.response.LoansDto;
import com.inayat.librarymanagement.dtos.response.ReturnResponse;
import com.inayat.librarymanagement.entities.BookLoan;
import com.inayat.librarymanagement.entities.Status;
import com.inayat.librarymanagement.exceptions.BookNotFoundException;
import com.inayat.librarymanagement.exceptions.LoanNotFoundException;
import com.inayat.librarymanagement.exceptions.MemberNotFoundException;
import com.inayat.librarymanagement.filters.LoanFilter;
import com.inayat.librarymanagement.mappers.LoanMapper;
import com.inayat.librarymanagement.repositories.BookLoanRepository;
import com.inayat.librarymanagement.repositories.BookRepository;
import com.inayat.librarymanagement.repositories.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class BookLoanService {
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BookLoanRepository loanRepository;

    @Transactional
    public ApiResponse<BorrowResponse> loanBook(Long bookId, Long memberId) {
        var book = bookRepository.findByIdForUpdate(bookId).orElseThrow(BookNotFoundException::new);

        var member = memberRepository.findById(memberId).orElseThrow(MemberNotFoundException::new);

        if (book.getAvailableCopies() <= 0){
            throw new IllegalStateException("No copies available");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        var loan = new BookLoan();
        loan.setBook(book);
        loan.setMember(member);
        loan.setDueDate(LocalDateTime.now().plusDays(14));
        loan.setStatus(Status.BORROWED);
        loanRepository.save(loan);

        var borrowedBook = new BorrowResponse(loan.getId(), loan.getDueDate(), book.getAvailableCopies());

        return new ApiResponse<>(true, "Book Loan Successful", borrowedBook);
    }

    @Transactional
    public ApiResponse<ReturnResponse> returnBook(Long loanId){
        var  loan = loanRepository.findById(loanId).orElseThrow(LoanNotFoundException::new);

        if (loan.getReturnedDate() != null)
            throw new IllegalStateException("Book already returned");

       var book = loan.getBook();
       book.setAvailableCopies(book.getAvailableCopies() + 1);

       loan.setReturnedDate(LocalDateTime.now());
       loan.setStatus(Status.RETURNED);

       var returnResponse = new ReturnResponse(
               loanId,
               loan.getReturnedDate(),
               book.getAvailableCopies()
       );

       return new ApiResponse<>(true, "Booked returned successfully", returnResponse);
    }

    public ApiResponse<List<LoansDto>> getAllLoans() {
        var sortBy = Set.of();


//        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sortBy));

        var loans = loanRepository.findAll();

        var loansDto = new ArrayList<LoansDto>();
        loans.forEach(loan ->{
            loansDto.add(LoanMapper.toDto(loan));
        });

        return new ApiResponse<>(true, "Book Loans", loansDto);
    }

}
