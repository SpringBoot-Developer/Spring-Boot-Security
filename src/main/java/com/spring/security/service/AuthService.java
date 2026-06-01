package com.spring.security.service;

import com.spring.security.config.AuthUtil;
import com.spring.security.dto.LoginRequestDto;
import com.spring.security.dto.LoginResponseDto;
import com.spring.security.dto.SignUpRequestDto;
import com.spring.security.dto.SignUpResponseDto;
import com.spring.security.entity.User;
import com.spring.security.exception.UserAlreadyExistsException;
import com.spring.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        User user = (User) authenticate.getPrincipal();

        String token = authUtil.generateAccessToken(user);

        return new LoginResponseDto(token);
    }

    public List<SignUpResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> new SignUpResponseDto(user.getId(), user.getUsername()))
                .toList();
    }

    public SignUpResponseDto signup(SignUpRequestDto signUpRequestDto) {

        if (userRepository.existsByUsername(signUpRequestDto.getUsername())) {
            throw new UserAlreadyExistsException(signUpRequestDto.getUsername());
        }
        User user = userRepository.save(User.builder()
                .username(signUpRequestDto.getUsername())
                .password(passwordEncoder.encode(signUpRequestDto.getPassword()))
                .build());

        return new SignUpResponseDto(user.getId(), user.getUsername());
    }
}