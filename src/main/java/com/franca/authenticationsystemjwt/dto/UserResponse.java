package com.franca.authenticationsystemjwt.dto;

public record UserResponse(
        String username,
        String email,
        AddressResponse address
) {
}
