package com.inayat.librarymanagement.repositories;

import com.inayat.librarymanagement.entities.Book;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long>, JpaSpecificationExecutor<Book> {
    boolean existsByIsbn(String isbn);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT b FROM Book b WHERE b.id = :id")
    Optional<Book> findByIdForUpdate(Long id);

    @Modifying
    @Query("""
    UPDATE Book b
    SET b.availableCopies = b.availableCopies + 1
    WHERE b.id = :id
    AND b.availableCopies < b.totalCopies
""")
    int incrementAvailableCopies(@Param("id") Long id);

    @Modifying
    @Query("""
    UPDATE Book b
    SET b.availableCopies = b.availableCopies - 1
    WHERE b.id = :id AND b.availableCopies > 0
""")
    int decrementAvailableCopies(Long id);

}
