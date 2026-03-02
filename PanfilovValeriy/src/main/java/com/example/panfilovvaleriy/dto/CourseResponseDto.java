package com.example.panfilovvaleriy.dto;

public class CourseResponseDto {
    public Long id;
    public String title;
    public Integer durationHours;

    public CourseResponseDto(Long id, String title, Integer durationHours) {
        this.id = id;
        this.title = title;
        this.durationHours = durationHours;
    }
}