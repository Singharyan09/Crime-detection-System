package com.crimedetection.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.crimedetection.model.VideoUpload;
import com.crimedetection.service.VideoService;

@RestController
@RequestMapping("/api/videos")
@CrossOrigin(origins = "http://localhost:3000")
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @PostMapping
    public ResponseEntity<?> uploadVideo(@RequestParam("vid") MultipartFile file) {
        try {
            VideoUpload savedVideo = videoService.saveVideo(file);

            Map<String, Object> response = new HashMap<>();
            response.put("status", "ok");
            response.put("token", savedVideo.getToken());
            response.put("message", "Video uploaded successfully");
            response.put("fileName", savedVideo.getOriginalFileName());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", e.getMessage());

            return ResponseEntity.badRequest().body(response);
        }
    }
}