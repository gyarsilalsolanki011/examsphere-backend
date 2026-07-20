package com.eleven_dev_cafe.examsphere.controller;

import com.eleven_dev_cafe.examsphere.model.dto.ApiRequestDTO;
import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.UserDTO;
import com.eleven_dev_cafe.examsphere.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponseDTO<UserDTO> register(@RequestBody UserDTO userDTO) {
        return authService.registerUser(userDTO);
    }
    @PostMapping("/login")
    public ApiResponseDTO<UserDTO> login(@RequestBody ApiRequestDTO<String> request) {
        return authService.loginUser(request.getFirstData(), request.getSecondData());
    }
}
