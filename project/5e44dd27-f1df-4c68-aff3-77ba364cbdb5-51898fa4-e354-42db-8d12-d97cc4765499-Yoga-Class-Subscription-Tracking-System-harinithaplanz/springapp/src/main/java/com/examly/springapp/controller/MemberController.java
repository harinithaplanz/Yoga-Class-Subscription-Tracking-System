package com.examly.springapp.controller;

import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;


import com.examly.springapp.model.Member;
import com.examly.springapp.service.MemberService;


@RestController
@RequestMapping("/api")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @GetMapping("/members/page/{page}/{size}")
    public List<Member> getMembersWithPagination(
        @PathVariable int page,
        @PathVariable int size){
    

        return memberService.getMembersWithPagination(page,size);

    }
    @PostMapping("/members")
    public ResponseEntity<Member> createMember(@RequestBody Member member){
        Member saved = memberService.createMember(member);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    
    @GetMapping("/members/{id}")
    public ResponseEntity<Member> getMemberID(@PathVariable long id){
        Member member = memberService.getMemberById(id);
        return new ResponseEntity<>(member, HttpStatus.OK);
    }
    @PutMapping("/members/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable long id,
    @RequestBody Member member){
        Member updated = memberService.updateMember(id, member);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
    
    
}
