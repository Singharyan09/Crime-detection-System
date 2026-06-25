package com.crimedetection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crimedetection.model.DetectionResult;

public interface DetectionResultRepository extends JpaRepository<DetectionResult, Long> {
    List<DetectionResult> findByToken(String token);
}