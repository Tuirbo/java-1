package com.example.panfilovvaleriy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentCardCreateDto {

    @NotBlank(message = "cardNumber must not be blank")
    @Size(min = 3, max = 30, message = "cardNumber must be 3..30 chars")
    public String cardNumber;
}