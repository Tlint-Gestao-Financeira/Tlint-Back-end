package com.tlint.backend.auth.dto;

import com.tlint.backend.user.dto.UserResponse;

public record AuthResponse(

    String accessToken,
    String tokenType,
    UserResponse user
) {
}