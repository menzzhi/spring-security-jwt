package com.franca.authenticationsystemjwt.models;

public enum Role {
    CLIENTE("CLIENTE"),
    ADMIN("ADMIN");

    private String value;

    Role(String value) {
        this.value = value;
    }
}
