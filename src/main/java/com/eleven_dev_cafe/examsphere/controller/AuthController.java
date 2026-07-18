package com.eleven_dev_cafe.examsphere.controller;

import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.UserDTO;
import com.eleven_dev_cafe.examsphere.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PutMapping("/register")
    public ApiResponseDTO<UserDTO> register(UserDTO userDTO) {
        return authService.registerUser(userDTO);
    }
    @GetMapping("/login")
    public ApiResponseDTO<UserDTO> login(String username, String password) {
        return authService.loginUser(username, password);
    }
}
