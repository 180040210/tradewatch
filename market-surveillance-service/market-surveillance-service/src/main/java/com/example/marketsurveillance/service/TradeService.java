package com.example.marketsurveillance.service;



import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.marketsurveillance.entity.Alert;
import com.example.marketsurveillance.entity.Trade;
import com.example.marketsurveillance.exceptions.ResourceNotFoundException;
import com.example.marketsurveillance.repository.AlertRepository;
import com.example.marketsurveillance.repository.TradeRepository;
import com.example.marketsurveillance.util.PatternDetector;

import java.util.List;

@Service
public class TradeService {

    private static final Logger logger = LoggerFactory.getLogger(TradeService.class);

    private final TradeRepository tradeRepository;
    private final AlertRepository alertRepository;

    public TradeService(TradeRepository tradeRepository, AlertRepository alertRepository) {
        this.tradeRepository = tradeRepository;
        this.alertRepository = alertRepository;
    }

    @Transactional
    @CircuitBreaker(name = "tradeService", fallbackMethod = "tradeFallback")
    @Retry(name = "tradeService")
    public Trade saveTrade(Trade trade) {
        logger.info("Saving trade for symbol: {}", trade.getSymbol());

        Trade saved = tradeRepository.save(trade);
        // Set parent reference for each alert
        if (trade.getAlerts() != null) {
            for (Alert alert : trade.getAlerts()) {
                alert.setTrade(trade);
            }
        }

        // Save parent (will cascade save alerts)
        return tradeRepository.save(trade);
    }

    public List<Trade> getAllTrades() {
        return tradeRepository.findAll();
    }

    public Trade getTradeById(Long id) {
        return tradeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trade not found with id " + id));
    }

    // Fallback method
    public Trade tradeFallback(Trade trade, Throwable t) {
        logger.error("TradeService is currently unavailable. Reason: {}", t.getMessage());
        return null;
    }
}
