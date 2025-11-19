package com.example.complianceservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.complianceservice.entity.Broker;
@Repository
public interface BrokerRepository extends JpaRepository<Broker, Long>{

}
