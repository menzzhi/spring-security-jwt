package com.franca.authenticationsystemjwt.dto;

public record TokenResponse(
        String accessToken,
        String refreshToken,
        long refreshTokenExpiresAt
) {
}
