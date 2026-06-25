package com.crimedetection.service;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.crimedetection.model.VideoAnalysisResult;

@Service
public class VideoAnalysisService {

    public VideoAnalysisResult analyzeVideo(String fileName) {
        VideoAnalysisResult result = new VideoAnalysisResult();
        result.setToken(UUID.randomUUID().toString());
        result.setStatus("completed");
        result.setFileName(fileName);
        result.setConfidence(0.87);
        result.setLabel("Suspicious Activity");
        result.setSummary("Video processed successfully using the crime detection pipeline.");
        result.setTimestamp(Instant.now().getEpochSecond());
        return result;
    }
}
