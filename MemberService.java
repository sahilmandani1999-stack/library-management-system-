package com.library.service;

import com.library.exception.LibraryException;
import com.library.exception.ResourceNotFoundException;
import com.library.model.Member;
import com.library.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member registerMember(Member member) {
        if (memberRepository.existsByEmail(member.getEmail())) {
            throw new LibraryException("Member with email '" + member.getEmail() + "' already exists");
        }
        member.setStatus(Member.MemberStatus.ACTIVE);
        member.setMembershipExpiry(LocalDate.now().plusYears(1));
        if (member.getMembershipType() == null) {
            member.setMembershipType(Member.MembershipType.STANDARD);
        }
        return memberRepository.save(member);
    }

    @Transactional(readOnly = true)
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member", "id", id));
    }

    @Transactional(readOnly = true)
    public Member getMemberByMembershipId(String membershipId) {
        return memberRepository.findByMembershipId(membershipId)
                .orElseThrow(() -> new ResourceNotFoundException("Member", "membershipId", membershipId));
    }

    public Member updateMember(Long id, Member memberDetails) {
        Member member = getMemberById(id);
        member.setFirstName(memberDetails.getFirstName());
        member.setLastName(memberDetails.getLastName());
        member.setEmail(memberDetails.getEmail());
        member.setPhone(memberDetails.getPhone());
        member.setAddress(memberDetails.getAddress());
        return memberRepository.save(member);
    }

    public Member updateStatus(Long id, Member.MemberStatus status) {
        Member member = getMemberById(id);
        member.setStatus(status);
        return memberRepository.save(member);
    }

    public void deleteMember(Long id) {
        memberRepository.delete(getMemberById(id));
    }

    @Transactional(readOnly = true)
    public List<Member> searchMembers(String keyword) {
        return memberRepository.searchMembers(keyword);
    }

    @Transactional(readOnly = true)
    public List<Member> getActiveMembers() {
        return memberRepository.findByStatus(Member.MemberStatus.ACTIVE);
    }

    public Member validateMemberForBorrowing(Long memberId) {
        Member member = getMemberById(memberId);
        if (member.getStatus() != Member.MemberStatus.ACTIVE) {
            throw new LibraryException("Member is " + member.getStatus() + ". Only ACTIVE members can borrow.");
        }
        if (member.getMembershipExpiry() != null && member.getMembershipExpiry().isBefore(LocalDate.now())) {
            throw new LibraryException("Member's membership has expired.");
        }
        return member;
    }

    public int getBorrowLimit(Member.MembershipType type) {
        return switch (type) {
            case STUDENT -> 2;
            case STANDARD -> 3;
            case PREMIUM -> 5;
        };
    }
}
