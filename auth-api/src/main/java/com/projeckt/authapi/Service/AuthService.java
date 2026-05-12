package com.projeckt.authapi.Service;

import com.projeckt.authapi.DTO.AuthDTO.AuthRequest;
import com.projeckt.authapi.DTO.AuthDTO.AuthResponse;
import com.projeckt.authapi.Entity.User;
import com.projeckt.authapi.Exeption.InvalidCredentialsException;
import com.projeckt.authapi.Exeption.UserAlreadyExistsException;
import com.projeckt.authapi.Repository.UserRepository;
import com.projeckt.authapi.Security.JwtService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public void register(AuthRequest authRequest){

        if (userRepository.existsByEmail(authRequest.email())){
            throw new UserAlreadyExistsException("User already exists.");
        }
        User user = new User();
        user.setEmail(authRequest.email());
        user.setPasswordHash(passwordEncoder.encode(authRequest.password()));
        userRepository.save(user);
    }

    public AuthResponse login(AuthRequest userRequest){
        User user = userRepository.findByEmail(userRequest.email())
                .orElseThrow(()->new InvalidCredentialsException("Invalid email or password"));
        if (!passwordEncoder.matches(userRequest.password(), user.getPasswordHash())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        return new AuthResponse(jwtService.generateToken(user));

}}
