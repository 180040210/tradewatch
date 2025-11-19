package com.example.complianceservice.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Violation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ruleViolated;
    private String penalty;
    private LocalDate violationDate;
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "broker_id")
    @JsonIgnore
    private Broker broker;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRuleViolated() { return ruleViolated; }
    public void setRuleViolated(String ruleViolated) { this.ruleViolated = ruleViolated; }

    public String getPenalty() { return penalty; }
    public void setPenalty(String penalty) { this.penalty = penalty; }

    public LocalDate getViolationDate() { return violationDate; }
    public void setViolationDate(LocalDate violationDate) { this.violationDate = violationDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Broker getBroker() { return broker; }
    public void setBroker(Broker broker) { this.broker = broker; }
}
