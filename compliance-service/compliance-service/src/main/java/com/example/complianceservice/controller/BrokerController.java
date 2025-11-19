package com.example.complianceservice.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.complianceservice.entity.Broker;
import com.example.complianceservice.service.BrokerService;

import java.util.List;

@RestController
@RequestMapping("/api/brokers")
@RequiredArgsConstructor
@Slf4j
public class BrokerController {
    private static final Logger log = LoggerFactory.getLogger(BrokerController.class);

    private final BrokerService brokerService;

    public BrokerController(BrokerService brokerService) {
		super();
		this.brokerService = brokerService;
	}

	@GetMapping
    public ResponseEntity<List<Broker>> getAllBrokers() {
        log.info("GET /api/brokers called");
        return ResponseEntity.ok(brokerService.getAllBrokers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Broker> getBrokerById(@PathVariable Long id) {
        log.info("GET /api/brokers/{} called", id);
        return ResponseEntity.ok(brokerService.getBrokerById(id));
    }

    @PostMapping
    public ResponseEntity<Broker> createBroker(@RequestBody Broker broker) {
        log.info("POST /api/brokers called");
        Broker savedBroker = brokerService.saveBroker(broker);
        return new ResponseEntity<>(savedBroker, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Broker> updateBroker(@PathVariable Long id, @RequestBody Broker brokerDetails) {
        log.info("PUT /api/brokers/{} called", id);
        return ResponseEntity.ok(brokerService.updateBroker(id, brokerDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBroker(@PathVariable Long id) {
        log.info("DELETE /api/brokers/{} called", id);
        brokerService.deleteBroker(id);
        return ResponseEntity.noContent().build();
    }
}
