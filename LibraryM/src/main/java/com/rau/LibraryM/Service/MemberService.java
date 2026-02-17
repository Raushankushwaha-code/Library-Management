package com.rau.LibraryM.Service;

import com.rau.LibraryM.entity.Member;
import com.rau.LibraryM.repo.MemberRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    @Autowired
    private MemberRepo memberRepo;

    public void addMember(Member member){
        if (member == null){
            return;
        }

        memberRepo.save(member);
    }

    public void removeMember(Long id){
        Member member=memberRepo.findById(id).orElseThrow(()-> new RuntimeException("Member not Found with ID: "+id));
        if (member == null){
            return;
        }
        memberRepo.deleteById(id);
    }

    public List<Member> allMembers(){

        return memberRepo.findAll();
    }
}
