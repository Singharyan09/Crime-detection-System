package com.crimedetection.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.crimedetection.model.VideoUpload;
import com.crimedetection.repository.VideoUploadRepository;

@Service
public class VideoService {

    private final VideoUploadRepository videoUploadRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public VideoService(VideoUploadRepository videoUploadRepository) {
        this.videoUploadRepository = videoUploadRepository;
    }

    public VideoUpload saveVideo(MultipartFile file) throws Exception {
        String token = UUID.randomUUID().toString();

        Path uploadPath = Paths.get(uploadDir);
        Files.createDirectories(uploadPath);

        String fileName = token + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);

        Files.copy(file.getInputStream(), filePath);

        VideoUpload videoUpload = new VideoUpload(
                token,
                file.getOriginalFilename(),
                filePath.toString(),
                LocalDateTime.now()
        );

        return videoUploadRepository.save(videoUpload);
    }
}