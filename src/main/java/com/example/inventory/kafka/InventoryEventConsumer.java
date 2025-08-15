package com.example.inventory.kafka;

import com.example.inventory.model.InventoryEvent;
import com.example.inventory.service.InventoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryEventConsumer {

    private final ObjectMapper mapper = new ObjectMapper();
    private final InventoryService service;

    public InventoryEventConsumer(InventoryService service) {
        this.service = service;
    }

    @KafkaListener(topics = "${INVENTORY_TOPIC:inventory-events}")
    public void onMessage(ConsumerRecord<String, String> record) {
        try {
            InventoryEvent event = mapper.readValue(record.value(), InventoryEvent.class);
            service.applyEvent(event);
        } catch (Exception ex) {
            // log and continue
            System.err.println("Failed to process record: " + ex.getMessage());
        }
    }
}
