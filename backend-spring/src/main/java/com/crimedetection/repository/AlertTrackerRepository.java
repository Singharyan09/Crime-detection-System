package com.crimedetection.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.crimedetection.model.AlertTrackerEntity;

@Repository
public interface AlertTrackerRepository extends JpaRepository<AlertTrackerEntity, Long> {
}
