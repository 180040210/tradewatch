package com.example.complianceservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.complianceservice.entity.Violation;

public interface ViolationRepository extends JpaRepository<Violation, Long> {
}
