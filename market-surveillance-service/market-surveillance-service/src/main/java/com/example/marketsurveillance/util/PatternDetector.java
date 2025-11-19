package com.example.marketsurveillance.util;




import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.marketsurveillance.entity.Alert;
import com.example.marketsurveillance.entity.Trade;

public class PatternDetector {

    public static List<Alert> detectPatterns(Trade trade) {
        List<Alert> alerts = new ArrayList<>();
        if (trade.getVolume() > 10000) {
            Alert alert = new Alert();
            alert.setSymbol(trade.getSymbol());
            alert.setType("Volume Spike");
            alert.setDescription("Trade volume exceeds 10,000 shares");
            alert.setAlertTime(LocalDateTime.now());
            alerts.add(alert);
        }
        return alerts;
    }
}

