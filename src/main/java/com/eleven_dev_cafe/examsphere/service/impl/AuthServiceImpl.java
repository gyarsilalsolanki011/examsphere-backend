package com.eleven_dev_cafe.examsphere.service.impl;

import com.eleven_dev_cafe.examsphere.exception.DuplicateDataException;
import com.eleven_dev_cafe.examsphere.exception.ResourceNotExistException;
import com.eleven_dev_cafe.examsphere.jwt.JwtHelper;
import com.eleven_dev_cafe.examsphere.mapper.UserMapper;
import com.eleven_dev_cafe.examsphere.model.dto.ApiResponseDTO;
import com.eleven_dev_cafe.examsphere.model.dto.UserDTO;
import com.eleven_dev_cafe.examsphere.model.entity.User;
import com.eleven_dev_cafe.examsphere.repository.UserRepository;
import com.eleven_dev_cafe.examsphere.service.AuthService;
import com.eleven_dev_cafe.examsphere.util.PasswordUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtHelper jwtHelper;

    @Override
    public ApiResponseDTO<String> registerUser(UserDTO userDTO) {
        if (userRepository.findByUsername(userDTO.getUsername()).isPresent()) {
            throw new DuplicateDataException("User already exists");
        }

        try {
            User user = UserMapper.toEntity(userDTO);
            this.userRepository.save(user);

            return new ApiResponseDTO<>(
                    true,
                    "User registered successfully",
                    "Username: " + user.getUsername() + ", Email: " + user.getEmail()

            );
        } catch (Exception e) {
            return new ApiResponseDTO<>(
                    false,
                    "Failed to register user",
                    e.getMessage()
            );
        }

    }

    @Override
    public ApiResponseDTO<String> loginUser(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotExistException("User not found with username: " + username));

        if (PasswordUtil.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid password");
        }

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );
        String token = jwtHelper.generateToken(authentication);

        return new ApiResponseDTO<>(
                true,
                "User logged in successfully",
                token
        );

    }
}
