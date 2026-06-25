package com.crimedetection.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crimedetection.model.AlertStatus;

public interface AlertStatusRepository extends JpaRepository<AlertStatus, Long> {
}