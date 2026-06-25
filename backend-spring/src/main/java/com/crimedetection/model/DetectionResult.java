package com.crimedetection.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class DetectionResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String token;
    private String label;
    private double confidence;
    private LocalDateTime detectedAt;

    public DetectionResult() {
    }

    public DetectionResult(String token, String label, double confidence, LocalDateTime detectedAt) {
        this.token = token;
        this.label = label;
        this.confidence = confidence;
        this.detectedAt = detectedAt;
    }

    public Long getId() {
        return id;
    }

    public String getToken() {
        return token;
    }

    public String getLabel() {
        return label;
    }

    public double getConfidence() {
        return confidence;
    }

    public LocalDateTime getDetectedAt() {
        return detectedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public void setDetectedAt(LocalDateTime detectedAt) {
        this.detectedAt = detectedAt;
    }
}