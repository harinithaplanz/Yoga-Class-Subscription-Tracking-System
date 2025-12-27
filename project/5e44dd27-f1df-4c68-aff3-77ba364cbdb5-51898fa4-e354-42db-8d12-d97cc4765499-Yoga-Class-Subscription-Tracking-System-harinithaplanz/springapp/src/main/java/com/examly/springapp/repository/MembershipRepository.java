package com.examly.springapp.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Membership;

@Repository


public interface MembershipRepository  extends JpaRepository<Membership, Long> {
}