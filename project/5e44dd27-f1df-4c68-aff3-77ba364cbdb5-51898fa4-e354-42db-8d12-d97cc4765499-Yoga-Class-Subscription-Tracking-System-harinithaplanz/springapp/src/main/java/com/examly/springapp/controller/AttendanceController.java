package com.examly.springapp.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController




public class AttendanceController {
    @RequestMapping("/api/attendance/{id}")
    public void getAttendanceById(@PathVariable Long id){
        
    }
    
}
