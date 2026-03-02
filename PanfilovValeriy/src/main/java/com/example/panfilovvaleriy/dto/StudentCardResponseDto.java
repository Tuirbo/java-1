package com.example.panfilovvaleriy.dto;

public class StudentCardResponseDto {
    public Long id;
    public String cardNumber;

    public StudentCardResponseDto(Long id, String cardNumber) {
        this.id = id;
        this.cardNumber = cardNumber;
    }
}