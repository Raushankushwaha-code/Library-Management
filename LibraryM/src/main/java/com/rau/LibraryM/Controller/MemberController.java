package com.rau.LibraryM.Controller;

import com.rau.LibraryM.Service.MemberService;
import com.rau.LibraryM.entity.Member;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/member")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @PostMapping
    public ResponseEntity<Void> addMember(@RequestBody Member member){
        memberService.addMember(member);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/findAllMembers")
    public ResponseEntity<List<Member>> allMembers(){
        return ResponseEntity.status(HttpStatus.OK).body(memberService.allMembers());
    }

    @DeleteMapping("/delete")
    public void removeMember(@RequestParam Long id){
        memberService.removeMember(id);
    }
}
