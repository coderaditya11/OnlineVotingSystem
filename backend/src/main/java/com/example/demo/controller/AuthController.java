package com.example.demo.controller;//package com.example.demo.controller;
//
//import com.example.demo.model.User;
//import com.example.demo.security.JwtService;
//import com.example.demo.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/auth")
//@CrossOrigin
//public class AuthController {
//
//    @Autowired
//    private AuthenticationManager authManager;
//
//    @Autowired
//    private JwtService jwtService;
//
//    @Autowired
//    private UserService userService;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    // ✅ REGISTER
//    @PostMapping("/register")
//    public String register(@RequestBody User user) {
//        System.out.println("🔥 REGISTER HIT");
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        userService.registerUser(user);
//        return "Registered";
//    }
//
//    // ✅ LOGIN
//    @PostMapping("/login")
//    public Map<String, String> login(@RequestBody User user) {
//
//        authManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        user.getUsername(),
//                        user.getPassword()
//                )
//        );
//
//        String token = jwtService.generateToken(user.getUsername());
//        return Map.of("token", token);
//    }
//}



import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtService;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
//import sun.security.krb5.internal.ccache.MemoryCredentialsCache;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @PreAuthorize("permitAll()")
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        userService.registerUser(user);
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("USER")
                .build();


        userRepository.save(user);

        return "Registered";
    }

    @PreAuthorize("permitAll()")
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest loginRequest) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );
        String token = jwtService.generateToken(loginRequest.getUsername());
        return new AuthResponse(token);
    }
}

