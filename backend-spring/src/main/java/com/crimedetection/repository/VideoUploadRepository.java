package com.crimedetection.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crimedetection.model.VideoUpload;

public interface VideoUploadRepository extends JpaRepository<VideoUpload, Long> {
    Optional<VideoUpload> findByToken(String token);
}