package com.crimedetection.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.crimedetection.model.AlertStatus;
import com.crimedetection.repository.AlertStatusRepository;

@Service
public class AlertService {

    private final AlertStatusRepository alertStatusRepository;

    public AlertService(AlertStatusRepository alertStatusRepository) {
        this.alertStatusRepository = alertStatusRepository;
    }

    public AlertStatus getStatus() {
        List<AlertStatus> statuses = alertStatusRepository.findAll();

        if (statuses.isEmpty()) {
            AlertStatus status = new AlertStatus();
            return alertStatusRepository.save(status);
        }

        return statuses.get(0);
    }

    public void recordPrediction(String label) {
        AlertStatus status = getStatus();

        if ("SUSPICIOUS".equalsIgnoreCase(label)) {
            status.setConsecutiveSuspicious(status.getConsecutiveSuspicious() + 1);
            status.setRecentSuspiciousCount(status.getRecentSuspiciousCount() + 1);
            status.setTotalSuspicious(status.getTotalSuspicious() + 1);

            if (status.getConsecutiveSuspicious() >= status.getConsecutiveThreshold()
                    || status.getRecentSuspiciousCount() >= status.getFrequencyThreshold()) {
                status.setLastAlertTime(LocalDateTime.now());
            }
        } else {
            status.setConsecutiveSuspicious(0);
        }

        alertStatusRepository.save(status);
    }

    public AlertStatus updateSettings(AlertStatus updated) {
        AlertStatus status = getStatus();

        status.setEmailEnabled(updated.isEmailEnabled());
        status.setSmsEnabled(updated.isSmsEnabled());
        status.setDetectionThreshold(updated.getDetectionThreshold());
        status.setConsecutiveThreshold(updated.getConsecutiveThreshold());
        status.setFrequencyThreshold(updated.getFrequencyThreshold());
        status.setAlertCooldown(updated.getAlertCooldown());

        return alertStatusRepository.save(status);
    }

    public Map<String, Object> getAlertState() {
        AlertStatus status = getStatus();
        Map<String, Object> state = new HashMap<>();

        state.put("email_enabled", status.isEmailEnabled());
        state.put("sms_enabled", status.isSmsEnabled());
        state.put("detection_threshold", status.getDetectionThreshold());
        state.put("consecutive_threshold", status.getConsecutiveThreshold());
        state.put("frequency_threshold", status.getFrequencyThreshold());
        state.put("alert_cooldown", status.getAlertCooldown());
        state.put("consecutive_suspicious", status.getConsecutiveSuspicious());
        state.put("recent_suspicious_count", status.getRecentSuspiciousCount());
        state.put("total_suspicious", status.getTotalSuspicious());
        state.put("last_alert_time", status.getLastAlertTime());

        return state;
    }

    public Map<String, Object> updateConfig(
            boolean emailEnabled,
            boolean smsEnabled,
            double detectionThreshold,
            int consecutiveThreshold,
            int frequencyThreshold
    ) {
        AlertStatus status = getStatus();
        status.setEmailEnabled(emailEnabled);
        status.setSmsEnabled(smsEnabled);
        status.setDetectionThreshold(detectionThreshold);
        status.setConsecutiveThreshold(consecutiveThreshold);
        status.setFrequencyThreshold(frequencyThreshold);

        alertStatusRepository.save(status);
        return getAlertState();
    }
}