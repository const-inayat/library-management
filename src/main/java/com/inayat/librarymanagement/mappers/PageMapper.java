package com.inayat.librarymanagement.mappers;

import com.inayat.librarymanagement.dtos.response.PagedResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class PageMapper {
    public static <T> PagedResponse<T> mapper(Page<T> page){
            return new PagedResponse<>(
                    page.getContent(),
                    page.getNumber(),
                    page.getSize(),
                    page.getTotalElements(),
                    page.getTotalPages()
            );
    }
}
