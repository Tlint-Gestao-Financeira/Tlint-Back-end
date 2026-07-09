package com.tlint.backend.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tlint.backend.auth.dto.AuthResponse;
import com.tlint.backend.auth.dto.LoginRequest;
import com.tlint.backend.auth.exception.InvalidCredentialsException;
import com.tlint.backend.modules.user.dto.UserResponse;
import com.tlint.backend.modules.user.entity.User;
import com.tlint.backend.modules.user.repository.UserRepository;
import com.tlint.backend.security.JwtService;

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

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new InvalidCredentialsException();
        }

        String token = jwtService.generateToken(user);

        UserResponse userResponse = new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail());

        return new AuthResponse(
                token,
                "Bearer",
                userResponse);
    }
}
