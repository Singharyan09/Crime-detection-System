package com.crimedetection.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "alert_config")
public class AlertConfigEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private boolean emailEnabled = true;

    @Column(nullable = false)
    private boolean smsEnabled = false;

    @Column(nullable = false)
    private double detectionThreshold = 0.76;

    @Column(nullable = false)
    private int consecutiveThreshold = 5;

    @Column(nullable = false)
    private int frequencyThreshold = 10;

    @Column(nullable = false)
    private int alertCooldown = 60;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
}
