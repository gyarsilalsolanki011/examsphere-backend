package com.eleven_dev_cafe.examsphere.model.dto;

import com.eleven_dev_cafe.examsphere.model.enums.Role;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO {
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private boolean enabled;
    private List<Role> roles;
}
