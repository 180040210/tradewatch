package com.example.marketsurveillance.controller;



import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.marketsurveillance.entity.Trade;
import com.example.marketsurveillance.exceptions.ResourceNotFoundException;
import com.example.marketsurveillance.service.TradeService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private static final Logger logger = LoggerFactory.getLogger(TradeController.class);

    private final TradeService tradeService;

    public TradeController(TradeService tradeService) {
        this.tradeService = tradeService;
    }

    @PostMapping("/add")
    @CircuitBreaker(name = "tradeService", fallbackMethod = "saveTradeFallback")
    @Retry(name = "tradeService")
    public ResponseEntity<Trade> addTrade(@Valid @RequestBody Trade trade) {
        logger.info("Received request to add trade for symbol: {}", trade.getSymbol());
        Trade savedTrade = tradeService.saveTrade(trade);
        return new ResponseEntity<>(savedTrade, HttpStatus.CREATED);
    }

    @GetMapping("/")
    public ResponseEntity<List<Trade>> getAllTrades() {
        logger.info("Fetching all trades");
        List<Trade> trades = tradeService.getAllTrades();
        return ResponseEntity.ok(trades);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trade> getTradeById(@PathVariable Long id) {
        logger.info("Fetching trade with ID: {}", id);
        Trade trade = tradeService.getTradeById(id);
        return ResponseEntity.ok(trade);
    }

    public ResponseEntity<Trade> saveTradeFallback(Trade trade, Throwable t) {
        logger.error("Fallback: Could not save trade for symbol {}. Reason: {}", trade.getSymbol(), t.getMessage());
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFound(ResourceNotFoundException ex) {
        logger.warn("Resource not found: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception ex) {
        logger.error("Internal server error: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error: " + ex.getMessage());
    }
}
