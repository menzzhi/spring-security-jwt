package com.franca.authenticationsystemjwt.controller;

import com.franca.authenticationsystemjwt.dto.AccessTokenResponse;
import com.franca.authenticationsystemjwt.dto.RegisterUserRequest;
import com.franca.authenticationsystemjwt.dto.UserLoginRequest;
import com.franca.authenticationsystemjwt.dto.UserResponse;
import com.franca.authenticationsystemjwt.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody RegisterUserRequest request){
        UserResponse registered = authService.register(request);
        return ResponseEntity.ok(registered);
    }

    @PostMapping("/login")
    public ResponseEntity<AccessTokenResponse> login(@RequestBody UserLoginRequest loginRequest){
        AccessTokenResponse login = authService.login(loginRequest);
        return ResponseEntity.ok(login);
    }
}
