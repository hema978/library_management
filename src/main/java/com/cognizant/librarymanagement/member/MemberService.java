package com.cognizant.librarymanagement.member;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member registerMember(Member member) {
        return memberRepository.save(member);
    }

    public Member updateMember(Integer memberId, Member member) {

        Member existingMember = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member Not Found"));

        existingMember.setName(member.getName());
        existingMember.setEmail(member.getEmail());
        existingMember.setPhone(member.getPhone());
        existingMember.setMembershipDate(member.getMembershipDate());
        existingMember.setStatus(member.getStatus());

        return memberRepository.save(existingMember);
    }

    public Member getMemberDetails(Integer memberId) {
        return memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member Not Found"));
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
}
