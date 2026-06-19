package com.dheepak.community_forum.controller;

import com.dheepak.community_forum.dto.request.LoginRequest;
import com.dheepak.community_forum.dto.request.RegisterRequest;
import com.dheepak.community_forum.dto.response.LoginResponse;
import com.dheepak.community_forum.dto.response.RegisterResponse;
import com.dheepak.community_forum.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController
{
    private final UserService userService;

    public AuthController(UserService userService )
    {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@RequestBody @Valid RegisterRequest request)
    {
       RegisterResponse response = userService.register(request);
       return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request)
    {
        LoginResponse response = userService.login(request);
        return ResponseEntity.ok(response);
    }
}
