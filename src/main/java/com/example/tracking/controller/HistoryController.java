package com.example.tracking.controller;

import com.example.tracking.model.DeliveryHistory;
import com.example.tracking.repository.DeliveryHistoryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tracking")
public class HistoryController {

    private final DeliveryHistoryRepository repository;

    public HistoryController(DeliveryHistoryRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/history/{orderId}")
    public List<DeliveryHistory> getHistory(@PathVariable String orderId) {
        return repository.findByOrderIdOrderByTimestampAsc(orderId);
    }
}
