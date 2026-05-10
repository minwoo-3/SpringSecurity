package org.example.sprigsecurity.service;

import lombok.RequiredArgsConstructor;
import org.example.sprigsecurity.dto.SignupRequest;
import org.example.sprigsecurity.entity.User;
import org.example.sprigsecurity.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(SignupRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다");
        }

        User user = User.builder()
                .email(request.email())
                .password(passwordEncoder.encode(request.password())) // BCrypt 암호화
                .name(request.name())
                .role(User.Role.ROLE_USER)
                .build();

        userRepository.save(user);
    }
}
