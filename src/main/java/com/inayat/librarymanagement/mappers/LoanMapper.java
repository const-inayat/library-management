package com.inayat.librarymanagement.mappers;

import com.inayat.librarymanagement.dtos.response.LoansDto;
import com.inayat.librarymanagement.entities.BookLoan;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LoanMapper {
    LoansDto toDto(BookLoan loan);
}
