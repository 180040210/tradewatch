package com.example.marketsurveillance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.marketsurveillance.entity.Alert;

public interface AlertRepository extends JpaRepository<Alert, Long> {

}
