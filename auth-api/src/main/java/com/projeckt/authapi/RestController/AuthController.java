package com.projeckt.authapi.RestController;

import com.projeckt.authapi.DTO.AuthDTO.AuthRequest;
import com.projeckt.authapi.DTO.AuthDTO.AuthResponse;
import com.projeckt.authapi.Exeption.UserAlreadyExistsException;
import com.projeckt.authapi.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.security.auth.login.LoginException;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody AuthRequest authRequest)
            throws UserAlreadyExistsException {
        authService.register(authRequest);

        return ResponseEntity.status(HttpStatus.CREATED).build();

    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest)
            throws LoginException {
        authService.login(authRequest);
        return ResponseEntity.ok(authService.login(authRequest));


    }

}
