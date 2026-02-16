package com.example.demo.service;

import com.example.demo.model.Candidate;
import com.example.demo.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    public Candidate addCandidate(Candidate candidate){
        candidate.setVotes(0);
        return candidateRepository.save(candidate);
    }

    public List<Candidate> getAllCandidates(){
        return candidateRepository.findAll();
    }

    public Candidate getById(Long id){
        return candidateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));
    }

    public void deleteCandidate(Long id){
        candidateRepository.deleteById(id);
    }

    public void resetVotes() {
        List<Candidate> candidates = candidateRepository.findAll();

        for (Candidate c : candidates) {
            c.setVotes(0);
        }

        candidateRepository.saveAll(candidates);
    }

}

