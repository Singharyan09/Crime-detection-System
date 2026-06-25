package com.crimedetection.service;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.util.Map;

import javax.imageio.ImageIO;

import org.bytedeco.javacv.FFmpegFrameGrabber;
import org.bytedeco.javacv.Java2DFrameConverter;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.crimedetection.model.DetectionResult;
import com.crimedetection.model.VideoUpload;
import com.crimedetection.repository.DetectionResultRepository;
import com.crimedetection.repository.VideoUploadRepository;

@Service
public class DetectionService {

    private final WebSocketService webSocketService;
    private final VideoUploadRepository videoUploadRepository;
    private final DetectionResultRepository detectionResultRepository;
    private final RestTemplate restTemplate;
    private final AlertService alertService;

    public DetectionService(
            VideoUploadRepository videoUploadRepository,
            DetectionResultRepository detectionResultRepository,
            WebSocketService webSocketService,
            AlertService alertService
    ) {
        this.videoUploadRepository = videoUploadRepository;
        this.detectionResultRepository = detectionResultRepository;
        this.webSocketService = webSocketService;
        this.restTemplate = new RestTemplate();
        this.alertService = alertService;
    }

    public void processVideo(String token) {
        VideoUpload video = videoUploadRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        Java2DFrameConverter converter = new Java2DFrameConverter();
        try (FFmpegFrameGrabber grabber = new FFmpegFrameGrabber(video.getFilePath())) {
            grabber.start();

            int frameNumber = 0;
            int frameSkip = 20;

            while (true) {
                var frame = grabber.grabImage();

                if (frame == null) {
                    break;
                }

                frameNumber++;

                if (frameNumber % frameSkip != 0) {
                    continue;
                }

                BufferedImage image = converter.convert(frame);

                if (image == null) {
                    continue;
                }

                Map prediction = sendFrameToMlService(image);

                String label = prediction.get("label").toString();
                double score = Double.parseDouble(prediction.get("score").toString());

                DetectionResult result = new DetectionResult(
                        token,
                        label,
                        score,
                        LocalDateTime.now()
                );

                detectionResultRepository.save(result);
                alertService.recordPrediction(label);
                webSocketService.sendPrediction(token, label, score);
                System.out.println("Prediction: " + label + " - " + score);
            }

            grabber.stop();

        } catch (Exception e) {
            throw new RuntimeException("Failed to process video: " + e.getMessage(), e);
        }
    }

    private Map sendFrameToMlService(BufferedImage image) throws Exception {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        ImageIO.write(image, "jpg", outputStream);

        byte[] imageBytes = outputStream.toByteArray();

        HttpHeaders fileHeaders = new HttpHeaders();
        fileHeaders.setContentType(MediaType.IMAGE_JPEG);

        HttpEntity<ByteArrayResource> filePart = new HttpEntity<>(new ByteArrayResource(imageBytes) {
            @Override
            public String getFilename() {
                return "frame.jpg";
            }
        }, fileHeaders);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", filePart);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity("http://localhost:5000/predict", requestEntity, Map.class);

        return response.getBody();
    }
}