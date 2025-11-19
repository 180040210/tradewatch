package com.example.complianceservice.service;



import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.complianceservice.controller.BrokerController;
import com.example.complianceservice.entity.Audit;
import com.example.complianceservice.entity.Broker;
import com.example.complianceservice.entity.Violation;
import com.example.complianceservice.exceptions.ResourceNotFoundException;
import com.example.complianceservice.repository.BrokerRepository;

import jakarta.transaction.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BrokerService {
    private static final Logger log = LoggerFactory.getLogger(BrokerController.class);

    private final BrokerRepository brokerRepository;

    public BrokerService(BrokerRepository brokerRepository) {
		super();
		this.brokerRepository = brokerRepository;
	}

	public List<Broker> getAllBrokers() {
        log.info("Fetching all brokers");
        return brokerRepository.findAll();
    }

    public Broker getBrokerById(Long id) {
        log.info("Fetching broker by ID: {}", id);
        return brokerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Broker not found with ID: " + id));
    }

    @Transactional
    public Broker saveBroker(Broker broker) {
        if (broker.getAudits() != null) {
            for (Audit audit : broker.getAudits()) {
                audit.setBroker(broker);
            }
        }
        if (broker.getViolations() != null) {
            for (Violation violation : broker.getViolations()) {
                violation.setBroker(broker);
            }
        }
        return brokerRepository.save(broker);
    }

    public Broker updateBroker(Long id, Broker brokerDetails) {
        log.info("Updating broker with ID: {}", id);
        Broker broker = getBrokerById(id);
        broker.setName(brokerDetails.getName());
        broker.setCrdNumber(brokerDetails.getCrdNumber());
        broker.setLicenseStatus(brokerDetails.getLicenseStatus());
        broker.setBranch(brokerDetails.getBranch());
        return brokerRepository.save(broker);
    }

    public void deleteBroker(Long id) {
        log.info("Deleting broker with ID: {}", id);
        Broker broker = getBrokerById(id);
        brokerRepository.delete(broker);
    }
}
