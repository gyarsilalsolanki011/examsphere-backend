package com.eleven_dev_cafe.examsphere.service;

import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.UserResponseDTO;

import java.security.Principal;

public interface UserService {
    ApiResponseDTO<UserResponseDTO> getUserByUsername(Principal principal);
}
