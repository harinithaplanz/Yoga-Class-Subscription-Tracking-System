package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.service.MembershipTypeService;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {

    @Autowired
    private MembershipTypeService membershipTypeService;

    @PostMapping
    public ResponseEntity<MembershipType> create(@RequestBody MembershipType membershipType) {
        MembershipType saved = membershipTypeService.createMembershipType(membershipType);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> update(@PathVariable Long id, @RequestBody MembershipType membershipType) {
        MembershipType updated = membershipTypeService.updateMembershipType(id, membershipType);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        }
        return ResponseEntity.ok(updated);
    }

    @GetMapping
    public ResponseEntity<List<MembershipType>> getAll() {
        List<MembershipType> list = membershipTypeService.getAllMembershipTypes();
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getById(@PathVariable Long id) {
        MembershipType membershipType = membershipTypeService.getMembershipTypeById(id);
        if (membershipType == null) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        }
        return ResponseEntity.ok(membershipType);
    }


    @GetMapping("/name/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name) {
        List<MembershipType> list = membershipTypeService.getMembershipTypesByName(name);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/price")
    public ResponseEntity<?> getByPriceRange(@RequestParam double min, @RequestParam double max) {
        List<MembershipType> list = membershipTypeService.getMembershipTypesByPriceRange(min, max);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/duration-greater/{duration}")
    public ResponseEntity<?> getByDurationGreater(@PathVariable int duration) {
        List<MembershipType> list = membershipTypeService.getMembershipTypesByDurationGreaterThan(duration);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                                 .body("No membership types found with duration greater than " + duration);
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getByPriceLessThan(@PathVariable double price) {
        List<MembershipType> list = membershipTypeService.getMembershipTypesByPriceLessThan(price);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }
}