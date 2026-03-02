package com.example.panfilovvaleriy.controllers;

import com.example.panfilovvaleriy.dto.CourseCreateDto;
import com.example.panfilovvaleriy.models.Course;
import com.example.panfilovvaleriy.repositories.CourseRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseRepository courses;

    public CourseController(CourseRepository courses) {
        this.courses = courses;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Course create(@Valid @RequestBody CourseCreateDto dto) {
        Course c = new Course();
        c.setTitle(dto.title);
        c.setDurationHours(dto.durationHours);
        return courses.save(c);
    }

    @GetMapping
    public List<Course> all() {
        return courses.findAll();
    }

    @GetMapping("/{id}")
    public Course one(@PathVariable Long id) {
        return courses.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Course update(@PathVariable Long id, @Valid @RequestBody CourseCreateDto dto) {
        Course c = courses.findById(id).orElseThrow();
        c.setTitle(dto.title);
        return courses.save(c);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        courses.deleteById(id);
    }
}