package com.tlint.backend.user.dto;

public record UserResponse (
    Long id,
    String name,
    String email
) {
    
}
