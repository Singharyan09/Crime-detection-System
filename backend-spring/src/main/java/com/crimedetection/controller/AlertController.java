package com.crimedetection.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crimedetection.service.AlertService;

@RestController
@RequestMapping("/api/alerts")
@CrossOrigin(origins = "http://localhost:3000")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAlertState() {
        return ResponseEntity.ok(alertService.getAlertState());
    }

    @PutMapping
    public ResponseEntity<Map<String, Object>> updateConfig(@RequestBody Map<String, Object> payload) {
        boolean emailEnabled = Boolean.parseBoolean(
                String.valueOf(payload.getOrDefault("email_enabled", false))
        );

        boolean smsEnabled = Boolean.parseBoolean(
                String.valueOf(payload.getOrDefault("sms_enabled", false))
        );

        double detectionThreshold = Double.parseDouble(
                String.valueOf(payload.getOrDefault("detection_threshold", 0.76))
        );

        int consecutiveThreshold = Integer.parseInt(
                String.valueOf(payload.getOrDefault("consecutive_threshold", 5))
        );

        int frequencyThreshold = Integer.parseInt(
                String.valueOf(payload.getOrDefault("frequency_threshold", 10))
        );

        return ResponseEntity.ok(alertService.updateConfig(
                emailEnabled,
                smsEnabled,
                detectionThreshold,
                consecutiveThreshold,
                frequencyThreshold
        ));
    }
}