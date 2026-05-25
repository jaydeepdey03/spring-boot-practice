package com.jaydeep.learnspringboot.auth.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jaydeep.learnspringboot.auth.dto.AuthResponse;
import com.jaydeep.learnspringboot.auth.dto.LoginRequest;
import com.jaydeep.learnspringboot.auth.dto.RegisterRequest;
import com.jaydeep.learnspringboot.auth.entity.UserEntity;
import com.jaydeep.learnspringboot.auth.repository.UserRepository;
import com.jaydeep.learnspringboot.common.dto.RoleDTO;
import com.jaydeep.learnspringboot.security.JwtService;

@Service
public class AuthService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository repository, PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager, JwtService jwtService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public void register(RegisterRequest request) {
        UserEntity user = new UserEntity();

        user.setUsername(request.getUsername());

        user.setPassword(
                passwordEncoder.encode(request.getPassword()));

        user.setRole(RoleDTO.USER);

        repository.save(user);

    }

    public AuthResponse login(LoginRequest loginRequest) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginRequest.getUsername(),
                loginRequest.getPassword()));

        String token = jwtService.generateToken(loginRequest.getUsername());
        return new AuthResponse(token);

    }
}
