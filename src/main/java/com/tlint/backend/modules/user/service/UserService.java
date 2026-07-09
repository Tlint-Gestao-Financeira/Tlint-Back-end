package com.tlint.backend.modules.user.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tlint.backend.modules.user.dto.CreateUserRequest;
import com.tlint.backend.modules.user.dto.UserResponse;
import com.tlint.backend.modules.user.entity.User;
import com.tlint.backend.modules.user.exception.EmailAlreadyInUseException;
import com.tlint.backend.modules.user.repository.UserRepository;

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
    
    public UserResponse getCurrentUser(User user) {
        return new UserResponse(
            user.getId(),
            user.getName(),
            user.getEmail()
        );
    }

    public long countUsers() {
        return userRepository.count();
    }
}
