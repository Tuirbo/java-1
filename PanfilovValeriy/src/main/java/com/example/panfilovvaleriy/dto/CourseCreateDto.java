package com.example.panfilovvaleriy.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CourseCreateDto {

    @NotBlank(message = "title must not be blank")
    @Size(min = 2, max = 100, message = "title must be 2..100 chars")
    public String title;

    @NotNull(message = "durationHours must not be null")
    @Min(value = 1, message = "durationHours must be >= 1")
    public Integer durationHours;
}