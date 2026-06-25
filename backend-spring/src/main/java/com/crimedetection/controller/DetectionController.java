package com.crimedetection.controller;

import com.crimedetection.service.DetectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/detection")
@CrossOrigin(origins = "http://localhost:3000")
public class DetectionController {

    private final DetectionService detectionService;

    public DetectionController(DetectionService detectionService) {
        this.detectionService = detectionService;
    }

    @PostMapping("/start/{token}")
    public ResponseEntity<?> startDetection(@PathVariable String token) {
        new Thread(() -> detectionService.processVideo(token)).start();

        return ResponseEntity.ok(Map.of(
                "status", "ok",
                "message", "Detection started",
                "token", token
        ));
    }
}