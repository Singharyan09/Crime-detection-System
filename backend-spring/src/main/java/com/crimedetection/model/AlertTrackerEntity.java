package com.crimedetection.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "alert_tracker")
public class AlertTrackerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int consecutiveSuspicious = 0;

    @Column(nullable = false)
    private int recentSuspiciousCount = 0;

    @Column(nullable = false)
    private int totalSuspicious = 0;

    @Column(nullable = false)
    private long lastAlertTime = 0L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public long getLastAlertTime() {
        return lastAlertTime;
    }

    public void setLastAlertTime(long lastAlertTime) {
        this.lastAlertTime = lastAlertTime;
    }
}
