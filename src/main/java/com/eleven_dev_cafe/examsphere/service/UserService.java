package com.eleven_dev_cafe.examsphere.service;

import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.UserDTO;

public interface UserService {
    ApiResponseDTO<UserDTO> getUserByUsername(String username);
}
