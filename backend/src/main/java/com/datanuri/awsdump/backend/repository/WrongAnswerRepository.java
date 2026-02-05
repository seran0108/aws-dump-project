package com.datanuri.awsdump.backend.repository;

import com.datanuri.awsdump.backend.entity.WrongAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WrongAnswerRepository extends JpaRepository<WrongAnswer, Long> {
}
