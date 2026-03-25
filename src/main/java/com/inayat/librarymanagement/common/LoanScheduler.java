package com.inayat.librarymanagement.common;

import com.inayat.librarymanagement.repositories.BookLoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class LoanScheduler {
    private final BookLoanRepository loanRepository;

    @Scheduled(cron = "0 */10 * * * ?")
    @Transactional
    public void markOverdue(){
        int updated = loanRepository.markLoansAsOverdue(LocalDate.now());

        System.out.println("Overdue loans updated: " + updated);
    }
}
