package com.examly.springapp.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;

@Service
public class MemberServiceImpl implements MemberService {
    private final MemberRepo memberRepo;

    public MemberServiceImpl(MemberRepo memberRepo){
        this.memberRepo=memberRepo;
    }
    public List<Member> getAllMembers(){
        return memberRepo.findAll();
    }

    public Member addMember(Member member){
        member.setPhone(member.getPhone().trim());
        return memberRepo.save(member);
    }

    public Member getMemberById(Long id){
        Optional<Member> member=memberRepo.findById(id);
        if(member.isPresent()){
            return member.get();
        }else{
            throw new RuntimeException("Member not found");
        }
    }
    public Member updateMember(Member updatedmember,Long id){
        Member existingmember=memberRepo.findById(id)
        .orElseThrow(()->new RuntimeException("Member not found"));

        existingmember.setName((updatedmember.getName()));
        existingmember.setPhone((updatedmember.getPhone()));
        existingmember.setEmail((updatedmember.getEmail()));

        return memberRepo.save(existingmember);
    }

    public List<Member> getMembersByPhone(String phone){
        return memberRepo.findByPhone(phone);
    }

    public List<Member> getMembersByEmail(String email){
        return memberRepo.findByEmail(email);
    }
}
