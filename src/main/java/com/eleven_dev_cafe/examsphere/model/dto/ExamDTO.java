package com.eleven_dev_cafe.examsphere.model.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamDTO {

    @NotBlank(message = "Exam title is required")
    @Size(
            min = 2,
            max = 150,
            message = "Exam title must be between 2 and 150 characters"
    )
    private String title;

    @Size(
            max = 1000,
            message = "Description cannot exceed 1000 characters"
    )
    private String description;

    @NotNull(message = "Maximum marks are required")
    @Min(
            value = 1,
            message = "Maximum marks must be greater than 0"
    )
    private Integer maxMarks;

    @NotNull(message = "Number of questions is required")
    @Min(
            value = 1,
            message = "Number of questions must be at least 1"
    )
    private Integer numberOfQuestions;

    @NotNull(message = "Duration is required")
    @Min(
            value = 1,
            message = "Duration must be at least 1 minute"
    )
    private Integer duration;

    private boolean active;

    @NotNull(message = "Category ID is required")
    @Positive(message = "Category ID must be a positive number")
    private Long categoryId;
}
