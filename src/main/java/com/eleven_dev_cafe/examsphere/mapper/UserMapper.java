package com.eleven_dev_cafe.examsphere.mapper;

import com.eleven_dev_cafe.examsphere.model.dto.UserDTO;
import com.eleven_dev_cafe.examsphere.model.dto.UserResponseDTO;
import com.eleven_dev_cafe.examsphere.model.entity.User;
import com.eleven_dev_cafe.examsphere.model.enums.Role;
import com.eleven_dev_cafe.examsphere.util.PasswordUtil;

import java.time.LocalDateTime;
import java.util.Collections;

public class UserMapper {
    public static UserDTO toDTO(User user) {
        if (user == null) {
            return null;
        }
        return UserDTO.builder()
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .password(PasswordUtil.hashPassword(user.getPassword()))
                .email(user.getEmail())
                .phone(user.getPhone())
                .build();
    }

    public static User toEntity(UserDTO userDTO) {
        if (userDTO == null) {
            return null;
        }
        return User.builder()
                .username(userDTO.getUsername())
                .firstName(userDTO.getFirstName())
                .lastName(userDTO.getLastName())
                .password(PasswordUtil.hashPassword(userDTO.getPassword()))
                .email(userDTO.getEmail())
                .phone(userDTO.getPhone())
                .roles(userDTO.getRoles() != null ? userDTO.getRoles() : Collections.singletonList(Role.USER))
                .enabled(true)
                .createdAt(LocalDateTime.now())
                .build();
    }

    public static UserResponseDTO toResponseDTO(User user) {
        if (user == null) {
            return null;
        }
        return UserResponseDTO.builder()
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .enabled(user.isEnabled())
                .roles(user.getRoles())
                .build();
    }
}
