package com.example.inventory.service;

import com.example.inventory.model.InventoryEvent;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/**
 * Simple in-memory aggregator for local testing.
 * In production, write to DynamoDB and publish replenishment events.
 */
@Service
public class InventoryService {

    private final Map<String, Integer> stock = new ConcurrentHashMap<>();

    public void applyEvent(InventoryEvent e) {
        String key = e.getSku() + "@" + e.getLocation();
        stock.merge(key, e.getDelta(), Integer::sum);
    }

    public Map<String, Integer> snapshot() {
        return Map.copyOf(stock);
    }
}
