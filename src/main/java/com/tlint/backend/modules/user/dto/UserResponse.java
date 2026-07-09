package com.tlint.backend.modules.user.dto;

public record UserResponse (
    Long id,
    String name,
    String email
) {
    
}
