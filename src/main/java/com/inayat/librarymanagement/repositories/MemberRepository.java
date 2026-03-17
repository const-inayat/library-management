package com.inayat.librarymanagement.repositories;

import com.inayat.librarymanagement.entities.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
