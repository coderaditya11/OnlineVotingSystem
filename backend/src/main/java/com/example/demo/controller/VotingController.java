package com.example.demo.controller;

import com.example.demo.service.VotingService;
import org.springframework.security.core.Authentication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vote")
@CrossOrigin
public class  VotingController {

    @Autowired
    private VotingService votingService;

    @PostMapping("/{candidateId}")
    public String vote(@PathVariable Long candidateId,
                       Authentication authentication) {

        String username = authentication.getName();
        votingService.vote(username, candidateId);

        return "Vote successful";
    }
}
