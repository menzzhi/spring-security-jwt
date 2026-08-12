package com.franca.authenticationsystemjwt.controller;

import com.franca.authenticationsystemjwt.dto.RegisterUserRequest;
import com.franca.authenticationsystemjwt.models.User;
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
    public ResponseEntity<User> register(@RequestBody RegisterUserRequest request){
        User registered = authService.register(request);
        return ResponseEntity.ok(registered);
    }
}
