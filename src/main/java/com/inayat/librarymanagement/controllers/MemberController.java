package com.inayat.librarymanagement.controllers;

import com.inayat.librarymanagement.dtos.request.RegisterMemberRequest;
import com.inayat.librarymanagement.dtos.request.UpdateMemberRequest;
import com.inayat.librarymanagement.dtos.response.ApiResponse;
import com.inayat.librarymanagement.dtos.response.MemberDto;
import com.inayat.librarymanagement.exceptions.MemberNotFoundException;
import com.inayat.librarymanagement.services.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/members")
public class MemberController {
    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<ApiResponse<MemberDto>> registerMember(@Valid @RequestBody RegisterMemberRequest request) {
        var memberDto = memberService.registerMember(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(memberDto);
    }

    @GetMapping
    public ApiResponse<List<MemberDto>> getAllMembers() {
        return memberService.getAllMembers();
    }

    @GetMapping("/{id}")
    public ApiResponse<MemberDto> getMemberById(@PathVariable Long id) {
        return memberService.getMemberById(id);
    }

    @PutMapping("/{id}")
    public ApiResponse<MemberDto> updateMemberById(@PathVariable Long id, @Valid @RequestBody UpdateMemberRequest request) {
        return memberService.updateMember(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMemberById(@PathVariable Long id) {
        memberService.deleteMemberById(id);
        return ResponseEntity.noContent().build();
    }

}
