package com.example.RnApp_backend.repository;

import com.example.rnappbackend.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    // JpaRepository provides CRUD methods automatically
}
