package com.franca.authenticationsystemjwt.dto;

public record RegisterAddressRequest(
        String rua,
        String bairro,
        String cidade
) {
}
