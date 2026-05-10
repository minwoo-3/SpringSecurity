package org.example.sprigsecurity.controller;

import lombok.RequiredArgsConstructor;
import org.example.sprigsecurity.dto.AuthResponse;
import org.example.sprigsecurity.dto.LoginRequest;
import org.example.sprigsecurity.dto.SignupRequest;
import org.example.sprigsecurity.entity.User;
import org.example.sprigsecurity.repository.UserRepository;
import org.example.sprigsecurity.security.JwtUtil;
import org.example.sprigsecurity.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserService userService;
    private final UserRepository userRepository;

    // 회원가입
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest request) {
        userService.register(request);
        return ResponseEntity.ok("회원가입 완료");
    }

    // 로그인 → JWT 발급
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        User user = userRepository.findByEmail(request.email()).orElseThrow();
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        return ResponseEntity.ok(new AuthResponse(token, user.getEmail(), user.getName()));
    }
}
