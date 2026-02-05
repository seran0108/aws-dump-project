package com.datanuri.awsdump.backend.controller;

import com.datanuri.awsdump.backend.entity.WrongAnswer;
import com.datanuri.awsdump.backend.service.WrongAnswerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wrong-answers")
@RequiredArgsConstructor
public class WrongAnswerController {

    private final WrongAnswerService wrongAnswerService;

    @GetMapping
    public List<WrongAnswer> getAllWrongAnswers() {
        return wrongAnswerService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<WrongAnswer> getWrongAnswerById(@PathVariable Long id) {
        return wrongAnswerService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public WrongAnswer createWrongAnswer(@RequestBody WrongAnswer wrongAnswer) {
        return wrongAnswerService.save(wrongAnswer);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWrongAnswer(@PathVariable Long id) {
        wrongAnswerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
