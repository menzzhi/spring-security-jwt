package com.franca.authenticationsystemjwt.service;

import com.franca.authenticationsystemjwt.dto.*;
import com.franca.authenticationsystemjwt.models.Address;
import com.franca.authenticationsystemjwt.models.RefreshToken;
import com.franca.authenticationsystemjwt.models.Role;
import com.franca.authenticationsystemjwt.models.User;
import com.franca.authenticationsystemjwt.repository.AddressRepository;
import com.franca.authenticationsystemjwt.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;

import static org.springframework.security.oauth2.jwt.JwtClaimsSet.builder;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;
    private final RefreshTokenService refreshTokenService;

    public AuthService(UserRepository userRepository,
                       AddressRepository addressRepository,
                       BCryptPasswordEncoder passwordEncoder,
                       JwtEncoder jwtEncoder,
                       RefreshTokenService refreshTokenService) {
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtEncoder = jwtEncoder;
        this.refreshTokenService = refreshTokenService;
    }


    public UserResponse register(RegisterUserRequest request) {
        User user = new User(
                request.username(),
                request.email(),
                passwordEncoder.encode(request.password())
        );

        Address address = new Address(
                request.address().rua(),
                request.address().bairro(),
                request.address().cidade(),
                user
        );

        user.setAddress(address);

        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getUsername(),
                savedUser.getEmail(),
                new AddressResponse(
                        user.getAddress().getRua(),
                        user.getAddress().getBairro(),
                        user.getAddress().getCidade()));
    }

    public TokenResponse login(UserLoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        boolean matches = passwordEncoder.matches(loginRequest.password(), user.getPassword());

        if (!matches){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        int expiresAt = 300;

        JwtClaimsSet payload = builder()
                .issuer("myapi")
                .subject(user.getEmail())
                .claim("scope", Role.CLIENTE)
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(expiresAt))
                .build();

        String tokenValue = jwtEncoder.encode(JwtEncoderParameters.from(payload)).getTokenValue();
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);

        return new TokenResponse(
                tokenValue,
                refreshToken.getToken(),
                refreshToken.getExpiresAt().toEpochMilli());
    }

    public TokenResponse refresh(RefreshTokenRequest tokenRequest){
        RefreshToken refreshToken = refreshTokenService.findByToken(tokenRequest.refreshToken())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        refreshTokenService.verifyExpiration(refreshToken);

        User user = refreshToken.getUser();
        String token = generateAccessToken(user);

        return new TokenResponse(
                token,
                refreshToken.getToken(),
                refreshToken.getExpiresAt().toEpochMilli());
    }

    private String generateAccessToken(User user){

        int expiresAt = 300;

        JwtClaimsSet payload = builder()
                .issuer("myapi")
                .subject(user.getEmail())
                .claim("scope", Role.CLIENTE)
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(expiresAt))
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(payload)).getTokenValue();
    }
}
