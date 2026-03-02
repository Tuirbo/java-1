package com.example.panfilovvaleriy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentCreateDto {

    @NotBlank(message = "fullName must not be blank")
    @Size(min = 2, max = 100, message = "fullName must be 2..100 chars")
    public String fullName;
}