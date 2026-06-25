package com.crimedetection.controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.crimedetection.model.VideoAnalysisResult;
import com.crimedetection.service.VideoAnalysisService;

@RestController
@RequestMapping("/api")
public class VideoAnalysisController {

    private final VideoAnalysisService videoAnalysisService;

    public VideoAnalysisController(VideoAnalysisService videoAnalysisService) {
        this.videoAnalysisService = videoAnalysisService;
    }

    @PostMapping
    public ResponseEntity<?> analyzeVideo(@RequestParam("vid") MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "No video file provided."));
        }

        VideoAnalysisResult result = videoAnalysisService.analyzeVideo(file.getOriginalFilename());
        return ResponseEntity.ok(result);
    }
}
