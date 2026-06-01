package com.spring.security.controller;

import com.spring.security.dto.SignUpResponseDto;
import com.spring.security.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final AuthService authService;

    @GetMapping()
    public ResponseEntity<List<SignUpResponseDto>> getAllUsers() {
        return ResponseEntity.ok(authService.getAllUsers());
    }
}
