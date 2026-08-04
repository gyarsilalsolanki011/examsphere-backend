package com.eleven_dev_cafe.examsphere.service.impl;

import com.eleven_dev_cafe.examsphere.exception.ResourceNotExistException;
import com.eleven_dev_cafe.examsphere.mapper.UserMapper;
import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.UserResponseDTO;
import com.eleven_dev_cafe.examsphere.model.entity.User;
import com.eleven_dev_cafe.examsphere.repository.UserRepository;
import com.eleven_dev_cafe.examsphere.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.Principal;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public ApiResponseDTO<UserResponseDTO> getUserByUsername(Principal principal) {
        String authUsername = principal.getName();
        User user = userRepository.findByUsername(authUsername)
                .orElseThrow(() -> new ResourceNotExistException("User not found with username: "+authUsername));

        return new ApiResponseDTO<>(
                true,
                "User retrieved successfully",
                UserMapper.toResponseDTO(user)
        );
    }
}
