package com.example.panfilovvaleriy.controllers;

import com.example.panfilovvaleriy.dto.StudentCreateDto;
import com.example.panfilovvaleriy.models.Course;
import com.example.panfilovvaleriy.models.Student;
import com.example.panfilovvaleriy.repositories.CourseRepository;
import com.example.panfilovvaleriy.repositories.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository students;
    private final CourseRepository courses;

    public StudentController(StudentRepository students, CourseRepository courses) {
        this.students = students;
        this.courses = courses;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@Valid @RequestBody StudentCreateDto dto) {
        Student s = new Student();
        s.setFullName(dto.fullName);
        return students.save(s);
    }

    @GetMapping
    public List<Student> all() {
        return students.findAll();
    }

    @GetMapping("/{id}")
    public Student one(@PathVariable Long id) {
        return students.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @Valid @RequestBody StudentCreateDto dto) {
        Student s = students.findById(id).orElseThrow();
        s.setFullName(dto.fullName);
        return students.save(s);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        students.deleteById(id);
    }

    @PutMapping("/{sid}/courses/{cid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addCourse(@PathVariable Long sid, @PathVariable Long cid) {
        Student s = students.findById(sid).orElseThrow();
        Course c = courses.findById(cid).orElseThrow();
        s.getCourses().add(c);
        students.save(s);
    }

    @DeleteMapping("/{sid}/courses/{cid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeCourse(@PathVariable Long sid, @PathVariable Long cid) {
        Student s = students.findById(sid).orElseThrow();
        Course c = courses.findById(cid).orElseThrow();
        s.getCourses().remove(c);
        students.save(s);
    }
}