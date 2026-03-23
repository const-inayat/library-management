package com.inayat.librarymanagement.specification;

import com.inayat.librarymanagement.entities.BookLoan;
import com.inayat.librarymanagement.entities.Status;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class LoanSpec {
    public static Specification<BookLoan> hasStatus(Status status){
        return (root, cq, cb) -> cb.equal(root.get("status"), status);
    }

    public static Specification<BookLoan> hasMemberId(Long memberId){
        return (root, cq, cb) -> cb.equal(root.get("member"), memberId);
    }

    public static Specification<BookLoan> hasDueDate(LocalDate dueDate){
        return (root, cq, cb) -> cb.equal(root.get("dueDate"), dueDate);
    }

    public static Specification<BookLoan> isOverDue(){
        return (root, cq, cb) -> cb.and(
                cb.lessThan(root.get("dueDate"), LocalDate.now()),
                cb.equal(root.get("status"), Status.BORROWED)
        );
    }

}
