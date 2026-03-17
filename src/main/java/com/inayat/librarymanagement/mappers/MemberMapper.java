package com.inayat.librarymanagement.mappers;

import com.inayat.librarymanagement.dtos.request.RegisterMemberRequest;
import com.inayat.librarymanagement.dtos.request.UpdateMemberRequest;
import com.inayat.librarymanagement.dtos.response.MemberDto;
import com.inayat.librarymanagement.entities.Member;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface MemberMapper {
    MemberDto toDto(Member member);
    Member toEntity(RegisterMemberRequest request);
    void update(UpdateMemberRequest request, @MappingTarget Member member);
}