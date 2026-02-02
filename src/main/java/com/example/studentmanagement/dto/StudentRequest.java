package com.example.studentmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 3, message = "Name must be at least 3 characters")
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 5, message = "Age must be at least 5")
    @Max(value = 25, message = "Age must not exceed 25")
    private Integer age;

    @NotNull(message = "Subject 1 marks are required")
    @Min(value = 0, message = "Marks must be at least 0")
    @Max(value = 100, message = "Marks must not exceed 100")
    private Integer subject1;

    @NotNull(message = "Subject 2 marks are required")
    @Min(value = 0, message = "Marks must be at least 0")
    @Max(value = 100, message = "Marks must not exceed 100")
    private Integer subject2;

    @NotNull(message = "Subject 3 marks are required")
    @Min(value = 0, message = "Marks must be at least 0")
    @Max(value = 100, message = "Marks must not exceed 100")
    private Integer subject3;

    @NotNull(message = "Subject 4 marks are required")
    @Min(value = 0, message = "Marks must be at least 0")
    @Max(value = 100, message = "Marks must not exceed 100")
    private Integer subject4;

    @NotNull(message = "Subject 5 marks are required")
    @Min(value = 0, message = "Marks must be at least 0")
    @Max(value = 100, message = "Marks must not exceed 100")
    private Integer subject5;
}