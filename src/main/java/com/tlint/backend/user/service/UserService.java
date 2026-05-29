package com.tlint.backend.user.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tlint.backend.user.dto.CreateUserRequest;
import com.tlint.backend.user.dto.UserResponse;
import com.tlint.backend.user.entity.User;
import com.tlint.backend.user.exception.EmailAlreadyInUseException;
import com.tlint.backend.user.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse create(CreateUserRequest request) {
        if(userRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyInUseException();
        }

        User user = new User(
            request.name(),
            request.email(),
            passwordEncoder.encode(request.password())
        );

        User savedUser = userRepository.save(user);


        return new UserResponse(
            savedUser.getId(),
            savedUser.getName(),
            savedUser.getEmail()
        );
    }
    
    public UserResponse getCurrentUser() {
        return new UserResponse(
            1L,
            "Matheus",
            "matheus@email.com"
        );
    }

    public long countUsers() {
        return userRepository.count();
    }
}
