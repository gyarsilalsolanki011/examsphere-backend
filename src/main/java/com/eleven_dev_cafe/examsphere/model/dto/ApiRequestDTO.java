package com.eleven_dev_cafe.examsphere.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiRequestDTO<T> {
    @NotBlank
    private T firstData;
    @NotBlank
    private T secondData;
}
