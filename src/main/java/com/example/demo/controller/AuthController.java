package com.example.demo.controller;

import com.example.demo.dto.auth.RegisterRequest;
import com.example.demo.dto.auth.TokenRequest;
import com.example.demo.entity_domain.AuthUser;
import com.example.demo.repository.AuthRoleRepository;
import com.example.demo.repository.AuthUserRepository;
import com.example.demo.security.jwt.JwtTokenUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final JwtTokenUtil jwtTokenUtil;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final AuthUserRepository authUserRepository;
    private final AuthRoleRepository authRoleRepository;

    @PostMapping("/token")
    public String generateToken(@RequestBody TokenRequest tokenRequest) {
        String username = tokenRequest.username();
        String password = tokenRequest.password();
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username, password);
        authenticationManager.authenticate(authenticationToken);
        return jwtTokenUtil.generateToken(username);
    }

    @PostMapping("/register")
    public String registerUser(@RequestBody RegisterRequest registerRequest) {

        AuthUser authUser = AuthUser.builder()
                .fullName(registerRequest.fullName())
                .username(registerRequest.username())
                .password(passwordEncoder.encode(registerRequest.password()))
                .roles(authRoleRepository.findAllById(registerRequest.rolesIds()))
                .build();
        authUserRepository.save(authUser);

        return "User registered successfully!";
    }
}
