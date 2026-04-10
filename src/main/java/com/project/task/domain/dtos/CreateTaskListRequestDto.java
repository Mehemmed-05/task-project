package com.project.task.domain.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateTaskListRequestDto {

    @NotBlank(message = "Title is required")
    @Size(max = 50, message = "Maximum {max} characters allowed")
    private String title;

    @Size(max = 1000, message = "Maximum {max} characters allowed")
    private String description;
}
