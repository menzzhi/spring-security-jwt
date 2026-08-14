package com.franca.authenticationsystemjwt.dto;

public record AccessTokenResponse(
        String accessToken,
        int expiresAt
) {
}
