package com.example.panfilovvaleriy.controllers;

import com.example.panfilovvaleriy.dto.StudentCardCreateDto;
import com.example.panfilovvaleriy.models.Student;
import com.example.panfilovvaleriy.models.StudentCard;
import com.example.panfilovvaleriy.repositories.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students/{sid}/card")
public class StudentCardController {

    private final StudentRepository students;

    public StudentCardController(StudentRepository students) {
        this.students = students;
    }

    @PutMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void set(@PathVariable Long sid, @Valid @RequestBody StudentCardCreateDto dto) {
        Student s = students.findById(sid).orElseThrow();

        StudentCard card = (s.getCard() == null) ? new StudentCard() : s.getCard();
        card.setCardNumber(dto.cardNumber);
        card.setStudent(s);
        s.setCard(card);

        students.save(s);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long sid) {
        Student s = students.findById(sid).orElseThrow();
        s.setCard(null); // orphanRemoval=true удалит карту
        students.save(s);
    }
}