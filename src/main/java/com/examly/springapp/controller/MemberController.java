package com.examly.springapp.controller;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Member;
import com.examly.springapp.service.MemberService;


@RestController
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;
    public MemberController(MemberService memberService){
        this.memberService=memberService;
    }
    
    @GetMapping
    public ResponseEntity <List<Member>> getAllMembers(){
        try{
            List<Member> members=memberService.getAllMembers();
            return ResponseEntity.status(HttpStatus.OK).body(members);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }

    @PostMapping
    public ResponseEntity <Member> addMember(@RequestBody Member member){
        try{
            Member savedMember=memberService.addMember(member);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedMember);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity <Member> getMemberById(@PathVariable Long id){
        try{
            Member member=memberService.getMemberById(id);
            return ResponseEntity.status(HttpStatus.OK).body(member);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity <Member> updateMember(@RequestBody Member member, @PathVariable Long id){
        try{
            Member updatemember=memberService.updateMember(member,id);
            return ResponseEntity.status(HttpStatus.OK).body(updatemember);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @GetMapping("/phone/{phone}")
    public ResponseEntity <?> getMembersByPhone(@PathVariable String phone){
        List<Member> members=memberService.getMembersByPhone(phone);
        if(members==null || members.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No member found with phone: "+phone);
        }
        return ResponseEntity.ok(members);
    }
    @GetMapping("/email/{email}")
    public ResponseEntity <List<Member>> getMembersByEmail(@PathVariable String email){
        List<Member> members=memberService.getMembersByEmail(email);
        return ResponseEntity.ok(members);
    }
}
