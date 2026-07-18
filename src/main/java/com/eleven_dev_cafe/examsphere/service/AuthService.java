package com.eleven_dev_cafe.examsphere.service;

import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.UserDTO;

public interface AuthService {
    ApiResponseDTO<UserDTO> registerUser(UserDTO userDTO);
    ApiResponseDTO<UserDTO> loginUser(String username, String password);
}
