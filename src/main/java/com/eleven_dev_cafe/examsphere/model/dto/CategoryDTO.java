package com.eleven_dev_cafe.examsphere.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDTO {

    @NotBlank(message = "Category title is required")
    @Size(
            min = 2,
            max = 100,
            message = "Category title must be between 2 and 100 characters"
    )
    private String title;

    @Size(
            max = 500,
            message = "Description cannot exceed 500 characters"
    )
    private String description;
}