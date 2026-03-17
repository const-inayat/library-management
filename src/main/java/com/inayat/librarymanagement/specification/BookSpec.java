package com.inayat.librarymanagement.specification;

import com.inayat.librarymanagement.entities.Book;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

public class BookSpec {
    public static Specification<Book> hasTitle(String title) {
        return (Root<Book> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.like(root.get("title"), "%" + title + "%");
    }

    public static Specification<Book> hasAuthor(String author) {
        return (Root<Book> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.like(root.get("author"), "%" + author + "%");
    }

}
