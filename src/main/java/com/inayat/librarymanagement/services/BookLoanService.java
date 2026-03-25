package com.inayat.librarymanagement.services;

import com.inayat.librarymanagement.dtos.response.*;
import com.inayat.librarymanagement.entities.BookLoan;
import com.inayat.librarymanagement.entities.Status;
import com.inayat.librarymanagement.exceptions.BookNotFoundException;
import com.inayat.librarymanagement.exceptions.LoanNotFoundException;
import com.inayat.librarymanagement.exceptions.MemberNotFoundException;
import com.inayat.librarymanagement.filters.LoanFilter;
import com.inayat.librarymanagement.mappers.LoanMapper;
import com.inayat.librarymanagement.mappers.PageMapper;
import com.inayat.librarymanagement.repositories.BookLoanRepository;
import com.inayat.librarymanagement.repositories.BookRepository;
import com.inayat.librarymanagement.repositories.MemberRepository;
import com.inayat.librarymanagement.specification.LoanSpec;
import com.inayat.librarymanagement.specification.SpecificationBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class BookLoanService {
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BookLoanRepository loanRepository;

    @Value("${library.fine-per-day}")
    private int finePerDay;

    @Transactional
    public ApiResponse<BorrowResponse> borrow(Long bookId, Long memberId) {
        var book = bookRepository.findByIdForUpdate(bookId).orElseThrow(BookNotFoundException::new);

        var member = memberRepository.findById(memberId).orElseThrow(MemberNotFoundException::new);

        if (!member.isActive())
            throw new IllegalStateException("Member is inactive.");

        if (loanRepository.existsByBookAndMemberAndReturnedDateIsNull(book, member)) {
            throw new IllegalStateException("You already borrowed this book. Please return the book to borrow again.");
        }

        if (book.getAvailableCopies() <= 0){
            throw new IllegalStateException("No copies available at the moment.");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        var loan = new BookLoan();
        loan.setBook(book);
        loan.setMember(member);
        loan.setDueDate(LocalDate.now().plusDays(14));
        loan.setStatus(Status.BORROWED);
        loanRepository.save(loan);

        var borrowResponse = new BorrowResponse(loan.getId(), loan.getDueDate(), book.getAvailableCopies());

        return new ApiResponse<>(true, "Book Loan Successful", borrowResponse);
    }

    @Transactional
    public ApiResponse<ReturnResponse> returnBook(Long loanId) {

        var loan = loanRepository.findById(loanId)
                .orElseThrow(LoanNotFoundException::new);

        if (loan.getReturnedDate() != null)
            throw new IllegalStateException("Book already returned");

        var book = loan.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);

        var now = LocalDateTime.now();
        loan.setReturnedDate(now);

        boolean isOverdue = loan.getDueDate().isBefore(now.toLocalDate());

        if (isOverdue) {
            var daysLate = ChronoUnit.DAYS.between(
                    loan.getDueDate(),
                    now.toLocalDate()
            );
            loan.setFineAmount(finePerDay * Math.max(0, daysLate));
        } else {
            loan.setFineAmount(0);
        }

        loan.setStatus(Status.RETURNED);

        var returnResponse = new ReturnResponse(
                loanId,
                loan.getReturnedDate(),
                book.getAvailableCopies()
        );

        return new ApiResponse<>(
                true,
                "Book returned successfully. Fine: " + loan.getFineAmount(),
                returnResponse
        );
    }

    public ApiResponse<PagedResponse<LoansDto>> getAllLoans(int page, int size, LoanFilter loanFilter, String  sort) {
        var sortBy = Set.of("borrowDate", "returnedDate", "status", "dueDate");
        if (sort == null || sort.isEmpty() || !sortBy.contains(sort))
            sort = "id";

        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sort));

        var specsBuilder = new SpecificationBuilder<BookLoan>();

        specsBuilder.addIfTrue(loanFilter.overdue(), LoanSpec.isOverDue());
        specsBuilder.addIfNotNull(loanFilter.status(), LoanSpec::hasStatus);
        specsBuilder.addIfNotNull(loanFilter.dueDate(), LoanSpec::hasDueDate);
        specsBuilder.addIfNotNull(loanFilter.memberId(), LoanSpec::hasMemberId);

        var specs = specsBuilder.build();

        var loans = loanRepository.findAll(specs, pageRequest);

        var pagedResponse = PageMapper.mapper(loans.map(LoanMapper::toDto));

        return new ApiResponse<>(true, "Book Loans", pagedResponse);
    }

}
