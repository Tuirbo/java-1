package com.example.panfilovvaleriy.dto;

import java.util.List;

public class StudentResponseDto {
    public Long id;
    public String fullName;
    public StudentCardResponseDto card;     // one-to-one
    public List<Long> courseIds;            // many-to-many

    public StudentResponseDto(Long id, String fullName, StudentCardResponseDto card, List<Long> courseIds) {
        this.id = id;
        this.fullName = fullName;
        this.card = card;
        this.courseIds = courseIds;
    }
}