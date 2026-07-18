package com.eleven_dev_cafe.examsphere.service.impl;

import com.eleven_dev_cafe.examsphere.exception.DuplicateDataException;
import com.eleven_dev_cafe.examsphere.mapper.UserMapper;
import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.UserDTO;
import com.eleven_dev_cafe.examsphere.model.entity.User;
import com.eleven_dev_cafe.examsphere.repository.UserRepository;
import com.eleven_dev_cafe.examsphere.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    @Override
    public ApiResponseDTO<UserDTO> registerUser(UserDTO userDTO) {
        if (userRepository.findByUsername(userDTO.getUsername()).isPresent()) {
            throw new DuplicateDataException("User already exists");
        }

        try {
            User user = UserMapper.toEntity(userDTO);
            this.userRepository.save(user);

            return new ApiResponseDTO<>(
                    true,
                    "User registered successfully",
                    UserMapper.toDTO(user)

            );
        } catch (Exception e) {
            return new ApiResponseDTO<>(
                    false,
                    "Failed to register user",
                    null
            );
        }

    }

    @Override
    public ApiResponseDTO<UserDTO> loginUser(String username, String password) {

        return null;
    }
}
