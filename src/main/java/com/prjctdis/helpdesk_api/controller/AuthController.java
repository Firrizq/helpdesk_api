package com.prjctdis.helpdesk_api.controller;

import com.prjctdis.helpdesk_api.config.JwtUtil;
import com.prjctdis.helpdesk_api.model.AuthRequest;
import com.prjctdis.helpdesk_api.model.AuthResponse;
import com.prjctdis.helpdesk_api.service.MyUserDetailService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final MyUserDetailService userDetailService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(
            MyUserDetailService userDetailService,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil) {
        this.userDetailService = userDetailService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req) {
        UserDetails user = userDetailService.loadUserByUsername(req.getUsername());
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        String token = jwtUtil.generateToken(user.getUsername());
        return new AuthResponse(token);
    }
}