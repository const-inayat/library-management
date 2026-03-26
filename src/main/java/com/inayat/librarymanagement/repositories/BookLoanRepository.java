package com.inayat.librarymanagement.repositories;

import com.inayat.librarymanagement.entities.Book;
import com.inayat.librarymanagement.entities.BookLoan;
import com.inayat.librarymanagement.entities.Member;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.*;

import java.time.LocalDate;
import java.util.Optional;

public interface BookLoanRepository extends JpaRepository<BookLoan, Long>, JpaSpecificationExecutor<BookLoan> {

    boolean existsByBookAndMemberAndReturnedDateIsNull(Book bookId, Member memberId);

    @EntityGraph(attributePaths = {"book", "member"})
    Page<BookLoan> findAll(Specification<BookLoan> spec, Pageable pageable);

    @Modifying
    @Query("""
        UPDATE BookLoan bl
        SET bl.status = 'OVERDUE'
        WHERE bl.dueDate < :today
        AND bl.status = 'BORROWED'
       """)
    int markLoansAsOverdue(LocalDate today);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT bl FROM BookLoan bl WHERE bl.id = :id")
    Optional<BookLoan> findByIdForUpdate(Long id);
}
