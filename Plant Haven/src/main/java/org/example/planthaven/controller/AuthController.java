package org.example.planthaven.controller;

import lombok.RequiredArgsConstructor;
import org.example.planthaven.dto.request.UserRegisterRequest;
import org.example.planthaven.dto.response.UserResponse;
import org.example.planthaven.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public UserResponse register(@RequestBody UserRegisterRequest req) {
        return authService.register(req);
    }
}
