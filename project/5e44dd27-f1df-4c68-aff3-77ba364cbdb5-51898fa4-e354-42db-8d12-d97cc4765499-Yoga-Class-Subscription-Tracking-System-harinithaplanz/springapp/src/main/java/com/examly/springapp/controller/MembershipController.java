package com.examly.springapp.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController




public class MembershipController {
    @RequestMapping("/api/membership/{id}")
    public void getMembershipById(@PathVariable Long id){

    }
    
}
