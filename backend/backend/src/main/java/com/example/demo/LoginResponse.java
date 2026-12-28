package com.example.demo;

public record LoginResponse(
        String message,
        Long userId,
        Long institutionId,
        String institutionName,
        String email,
        String role,
        String accessToken,
        String tokenType
) {}