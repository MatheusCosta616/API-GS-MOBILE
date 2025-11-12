package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse register(AuthRegisterDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        
        user = userRepository.save(user);
        
        String token = jwtService.generateToken(user.getId());
        AuthUser authUser = new AuthUser(user.getId(), user.getName(), user.getEmail());
        
        return new AuthResponse(token, authUser);
    }

    public AuthResponse login(AuthLoginDto dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenciais inválidas"));
        
        if (!passwordEncoder.matches(dto.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Credenciais inválidas");
        }
        
        String token = jwtService.generateToken(user.getId());
        AuthUser authUser = new AuthUser(user.getId(), user.getName(), user.getEmail());
        
        return new AuthResponse(token, authUser);
    }
}
