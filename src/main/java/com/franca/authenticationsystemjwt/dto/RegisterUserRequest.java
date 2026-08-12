package com.franca.authenticationsystemjwt.dto;

public record RegisterUserRequest(
        String username,
        String email,
        String password,
        RegisterAddressRequest address
) {
}
