package com.franca.authenticationsystemjwt.dto;

public record UserLoginRequest(
        String email,
        String password
) {
}
