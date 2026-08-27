package com.vit.result.repository;

import com.vit.result.entity.SemesterResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SemesterResultRepository extends JpaRepository<SemesterResult, Long> {
    List<SemesterResult> findByRollNoIgnoreCaseOrderByIdDesc(String rollNo);
}
