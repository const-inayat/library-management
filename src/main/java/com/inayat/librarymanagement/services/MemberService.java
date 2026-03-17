package com.inayat.librarymanagement.services;

import com.inayat.librarymanagement.dtos.request.RegisterMemberRequest;
import com.inayat.librarymanagement.dtos.request.UpdateMemberRequest;
import com.inayat.librarymanagement.dtos.response.ApiResponse;
import com.inayat.librarymanagement.dtos.response.MemberDto;
import com.inayat.librarymanagement.exceptions.MemberNotFoundException;
import com.inayat.librarymanagement.mappers.MemberMapper;
import com.inayat.librarymanagement.repositories.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    private final MemberMapper memberMapper;

    @Transactional
    public ApiResponse<MemberDto> registerMember(RegisterMemberRequest request) {
        var member = memberMapper.toEntity(request);

        var savedMember = memberRepository.save(member);

        return new ApiResponse<>(true, "Member registered successfully", memberMapper.toDto(savedMember));
    }

    public ApiResponse<List<MemberDto>> getAllMembers() {
        var members = memberRepository.findAll();

        var memberDto = members.stream()
                .map(memberMapper::toDto)
                .toList();

        return new ApiResponse<>(true, "All members fetched successfully", memberDto);
    }

    @Transactional
    public ApiResponse<MemberDto> getMemberById(Long id) {
        var member = memberRepository.findById(id).orElseThrow(MemberNotFoundException::new);

        var memberDto = memberMapper.toDto(member);

        return new ApiResponse<>(true, "Member fetched successfully", memberDto);
    }

    @Transactional
    public ApiResponse<MemberDto> updateMember(Long id, UpdateMemberRequest request) {
        var member = memberRepository.findById(id).orElseThrow(MemberNotFoundException::new);

        memberMapper.update(request, member);

        return new ApiResponse<>(true, "Member updated successfully", memberMapper.toDto(member));
    }

    @Transactional
    public void deleteMemberById(Long id) {
        var member = memberRepository.findById(id).orElseThrow(MemberNotFoundException::new);

        memberRepository.delete(member);
    }


}
