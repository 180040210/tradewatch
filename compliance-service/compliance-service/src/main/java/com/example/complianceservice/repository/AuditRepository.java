package com.example.complianceservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.complianceservice.entity.Audit;

public interface AuditRepository extends JpaRepository<Audit, Long> {
}
