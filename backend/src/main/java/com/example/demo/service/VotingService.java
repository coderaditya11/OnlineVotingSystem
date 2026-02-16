package com.example.demo.service;


import com.example.demo.model.Candidate;
import com.example.demo.model.User;
import com.example.demo.repository.CandidateRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VotingService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CandidateRepository candidateRepository;

    public void vote(String username,Long candidateId){


        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));


        if(Boolean.TRUE.equals(user.getVoted())){
            throw new RuntimeException("User has already voted");
        }

        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        candidate.setVotes(candidate.getVotes() + 1);
        user.setVoted(true);

        candidateRepository.save(candidate);
        userRepository.save(user);
    }
}
