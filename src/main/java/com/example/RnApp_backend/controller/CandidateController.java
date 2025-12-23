package com.example.RnApp_backend.controller;

import com.example.rnappbackend.entity.Candidate;
import com.example.RnApp_backend.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
@CrossOrigin(origins = "*") 
public class CandidateController {
    
    @Autowired
    private CandidateRepository candidateRepository;
    
    @GetMapping
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }
    
    @PostMapping
    public Candidate createCandidate(@RequestBody Candidate candidate) {
        return candidateRepository.save(candidate);
    }
    
    @GetMapping("/{id}")
    public Candidate getCandidateById(@PathVariable Long id) {
        return candidateRepository.findById(id).orElse(null);
    }
    
    @DeleteMapping("/{id}")
    public void deleteCandidate(@PathVariable Long id) {
        candidateRepository.deleteById(id);
    }

     @PutMapping("/{id}")
    public Candidate updateCandidate(@PathVariable Long id, @RequestBody Candidate candidateDetails) {
        return candidateRepository.findById(id)
            .map(candidate -> {
                candidate.setName(candidateDetails.getName());
                candidate.setEmail(candidateDetails.getEmail());
                candidate.setPhone(candidateDetails.getPhone());
                return candidateRepository.save(candidate);
            })
            .orElse(null); // or throw exception if candidate not found
    }
}