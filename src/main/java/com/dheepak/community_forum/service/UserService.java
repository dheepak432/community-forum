package com.dheepak.community_forum.service;

import com.dheepak.community_forum.dto.request.LoginRequest;
import com.dheepak.community_forum.dto.request.RegisterRequest;
import com.dheepak.community_forum.dto.response.LoginResponse;
import com.dheepak.community_forum.dto.response.RegisterResponse;
import com.dheepak.community_forum.entity.User;
import com.dheepak.community_forum.repository.UserRepository;
import com.dheepak.community_forum.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService
{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil)
    {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    //  LOGIC TO REGISTER USER
    public RegisterResponse register( RegisterRequest request)
    {
        // 1. Check if email exists
        if(userRepository.existsByEmail(request.getEmail()))
        {
            throw new RuntimeException("Email already exists");
        }

        // 2. Check if username exists
        if(userRepository.existsByUsername(request.getUsername()))
        {
            throw new RuntimeException("Username already exists");
        }

        //3. Encodes Password
        String hashedPassword = passwordEncoder.encode(request.getPassword());

        //4. Build User Entity
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPasswordHash(hashedPassword);
        user.setRole("USER");

        //5.Saves to User(table) repository
        User savedUser = userRepository.save(user);

        //6. return response
        return new RegisterResponse(savedUser.getId(), savedUser.getUsername(), savedUser.getEmail(), savedUser.getRole());
    }

    //  LOGIC TO LOGIN USER
    public LoginResponse login (LoginRequest request)
    {
        // 1. Check if email exists or not
        User user = userRepository.findByEmail(request.getEmail())
                            .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. verifies password (compares plain text against hashedPass)
        if(!passwordEncoder.matches(request.getPassword(),user.getPasswordHash()))
        {
            throw new RuntimeException("Invalid Password");
        }

        //JWT generation
        String token = jwtUtil.generateToken(user.getUsername());

        //Returns token with username as response
        return new LoginResponse(user.getUsername(), token);
    }
}
