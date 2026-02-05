package com.datanuri.awsdump.backend.service;

import com.datanuri.awsdump.backend.entity.WrongAnswer;
import com.datanuri.awsdump.backend.repository.WrongAnswerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WrongAnswerService {

    private final WrongAnswerRepository wrongAnswerRepository;

    public List<WrongAnswer> findAll() {
        return wrongAnswerRepository.findAll();
    }

    public Optional<WrongAnswer> findById(Long id) {
        return wrongAnswerRepository.findById(id);
    }

    @Transactional
    public WrongAnswer save(WrongAnswer wrongAnswer) {
        return wrongAnswerRepository.save(wrongAnswer);
    }

    @Transactional
    public void deleteById(Long id) {
        wrongAnswerRepository.deleteById(id);
    }
}
