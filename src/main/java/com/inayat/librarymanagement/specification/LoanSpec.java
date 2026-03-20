package com.inayat.librarymanagement.specification;

import com.inayat.librarymanagement.entities.BookLoan;
import com.inayat.librarymanagement.entities.Member;
import com.inayat.librarymanagement.entities.Status;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class LoanSpec {
    public static Specification<BookLoan> hasStatus(Status status){
        return (root, cq, cb) -> cb.equal(root.get("status"), status);
    }

    public static Specification<BookLoan> hasMemberId(Member member){
        return (root, cq, cb) -> cb.equal(root.get("member"), member);
    }

    public static Specification<BookLoan> isOverDue(){
        return (root, cq, cb) -> cb.equal(root.get("overdue"), LocalDate.now());
    }

//    public static Specification<BookLoan> loansBetween(LocalDate startDate, LocalDate endDate){
//
//    }
}
