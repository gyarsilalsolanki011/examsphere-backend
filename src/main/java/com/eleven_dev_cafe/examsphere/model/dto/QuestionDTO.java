package com.eleven_dev_cafe.examsphere.model.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDTO {

    @NotBlank(message = "Question content is required")
    @Size(
            min = 5,
            max = 1000,
            message = "Question must be between 5 and 1000 characters"
    )
    private String content;

    @NotBlank(message = "Option 1 is required")
    @Size(
            max = 500,
            message = "Option 1 cannot exceed 500 characters"
    )
    private String option1;

    @NotBlank(message = "Option 2 is required")
    @Size(
            max = 500,
            message = "Option 2 cannot exceed 500 characters"
    )
    private String option2;

    @NotBlank(message = "Option 3 is required")
    @Size(
            max = 500,
            message = "Option 3 cannot exceed 500 characters"
    )
    private String option3;

    @NotBlank(message = "Option 4 is required")
    @Size(
            max = 500,
            message = "Option 4 cannot exceed 500 characters"
    )
    private String option4;

    @NotBlank(message = "Answer is required")
    private String answer;

    @NotNull(message = "Exam ID is required")
    @Positive(message = "Exam ID must be a positive number")
    private Long examId;
}
