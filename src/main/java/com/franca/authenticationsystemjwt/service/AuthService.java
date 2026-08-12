package com.franca.authenticationsystemjwt.service;

import com.franca.authenticationsystemjwt.dto.RegisterUserRequest;
import com.franca.authenticationsystemjwt.models.Address;
import com.franca.authenticationsystemjwt.models.User;
import com.franca.authenticationsystemjwt.repository.AddressRepository;
import com.franca.authenticationsystemjwt.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
                       AddressRepository addressRepository,
                       BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public User register(RegisterUserRequest request) {
        User user = new User(
                request.username(),
                request.email(),
                request.password()
        );

        Address address = new Address(
                request.address().rua(),
                request.address().bairro(),
                request.address().cidade(),
                user
        );

        user.setAddress(address);

        User saved = userRepository.save(user);
        return saved;
    }
}
