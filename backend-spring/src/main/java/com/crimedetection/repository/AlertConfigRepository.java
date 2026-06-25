package com.crimedetection.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.crimedetection.model.AlertConfigEntity;

@Repository
public interface AlertConfigRepository extends JpaRepository<AlertConfigEntity, Long> {
}
