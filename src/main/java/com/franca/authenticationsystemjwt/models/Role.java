package com.franca.authenticationsystemjwt.models;

public enum Role {
    CLIENTE(1L),
    ADMIN(2L);

    private Long roleId;

    Role(Long roleId) {
        this.roleId = roleId;
    }
}
