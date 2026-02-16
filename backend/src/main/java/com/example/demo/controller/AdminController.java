package com.example.demo.controller;


import com.example.demo.model.Candidate;
import com.example.demo.model.User;
import com.example.demo.repository.CandidateRepository;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {


    private final CandidateRepository candidateRepository;

    private final UserService userService;

    public AdminController(CandidateRepository candidateRepository, UserService userService) {
        this.candidateRepository = candidateRepository;
        this.userService = userService;
    }

    @GetMapping("/results")
    public List<Candidate> getResults(){
        return candidateRepository.findAll()
                .stream()
                .sorted((a,b) -> b.getVotes() - a.getVotes())
                .toList();
    }

    @GetMapping("/users")
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @PutMapping("/users/{id}/toggle")
    public void toggleUser(@PathVariable Long id){
        userService.toggleUser(id);
    }


}
