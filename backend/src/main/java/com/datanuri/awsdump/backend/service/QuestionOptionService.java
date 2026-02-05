package com.datanuri.awsdump.backend.service;

import com.datanuri.awsdump.backend.entity.QuestionOption;
import com.datanuri.awsdump.backend.repository.QuestionOptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class QuestionOptionService {

    private final QuestionOptionRepository questionOptionRepository;

    public List<QuestionOption> findAll() {
        return questionOptionRepository.findAll();
    }

    public Optional<QuestionOption> findById(Long id) {
        return questionOptionRepository.findById(id);
    }

    @Transactional
    public QuestionOption save(QuestionOption questionOption) {
        return questionOptionRepository.save(questionOption);
    }

    @Transactional
    public void deleteById(Long id) {
        questionOptionRepository.deleteById(id);
    }
}
