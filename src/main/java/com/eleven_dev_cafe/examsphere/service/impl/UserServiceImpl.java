package com.eleven_dev_cafe.examsphere.service.impl;

import com.eleven_dev_cafe.examsphere.exception.ResourceNotExistException;
import com.eleven_dev_cafe.examsphere.mapper.UserMapper;
import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.UserDTO;
import com.eleven_dev_cafe.examsphere.model.entity.User;
import com.eleven_dev_cafe.examsphere.repository.UserRepository;
import com.eleven_dev_cafe.examsphere.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public ApiResponseDTO<UserDTO> getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotExistException("User not found"));

        UserDTO userDTO = UserMapper.toDTO(user);

        return new ApiResponseDTO<>(
                true,
                "User retrieved successfully",
                userDTO
        );
    }
}
