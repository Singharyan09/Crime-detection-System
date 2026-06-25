package com.crimedetection.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class AlertStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int consecutiveSuspicious;
    private int recentSuspiciousCount;
    private int totalSuspicious;
    private LocalDateTime lastAlertTime;

    private double detectionThreshold = 0.76;
    private int consecutiveThreshold = 5;
    private int frequencyThreshold = 10;
    private int alertCooldown = 300;

    private boolean emailEnabled = false;
    private boolean smsEnabled = false;

    public AlertStatus() {
    }

    public Long getId() {
        return id;
    }

    public int getConsecutiveSuspicious() {
        return consecutiveSuspicious;
    }

    public void setConsecutiveSuspicious(int consecutiveSuspicious) {
        this.consecutiveSuspicious = consecutiveSuspicious;
    }

    public int getRecentSuspiciousCount() {
        return recentSuspiciousCount;
    }

    public void setRecentSuspiciousCount(int recentSuspiciousCount) {
        this.recentSuspiciousCount = recentSuspiciousCount;
    }

    public int getTotalSuspicious() {
        return totalSuspicious;
    }

    public void setTotalSuspicious(int totalSuspicious) {
        this.totalSuspicious = totalSuspicious;
    }

    public LocalDateTime getLastAlertTime() {
        return lastAlertTime;
    }

    public void setLastAlertTime(LocalDateTime lastAlertTime) {
        this.lastAlertTime = lastAlertTime;
    }

    public double getDetectionThreshold() {
        return detectionThreshold;
    }

    public void setDetectionThreshold(double detectionThreshold) {
        this.detectionThreshold = detectionThreshold;
    }

    public int getConsecutiveThreshold() {
        return consecutiveThreshold;
    }

    public void setConsecutiveThreshold(int consecutiveThreshold) {
        this.consecutiveThreshold = consecutiveThreshold;
    }

    public int getFrequencyThreshold() {
        return frequencyThreshold;
    }

    public void setFrequencyThreshold(int frequencyThreshold) {
        this.frequencyThreshold = frequencyThreshold;
    }

    public int getAlertCooldown() {
        return alertCooldown;
    }

    public void setAlertCooldown(int alertCooldown) {
        this.alertCooldown = alertCooldown;
    }

    public boolean isEmailEnabled() {
        return emailEnabled;
    }

    public void setEmailEnabled(boolean emailEnabled) {
        this.emailEnabled = emailEnabled;
    }

    public boolean isSmsEnabled() {
        return smsEnabled;
    }

    public void setSmsEnabled(boolean smsEnabled) {
        this.smsEnabled = smsEnabled;
    }
}