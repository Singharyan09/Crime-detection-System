package com.crimedetection.service;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class WebSocketService {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void sendPrediction(String token, String label, double score) {
        messagingTemplate.convertAndSend(
                "/topic/detection/" + token,
                (Object) Map.of(
                        "token", token,
                        "label", label,
                        "score", score
                )
        );
    }
}