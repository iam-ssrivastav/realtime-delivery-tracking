package com.example.tracking.controller;

import com.example.tracking.model.DeliveryHistory;
import com.example.tracking.model.DeliveryLocation;
import com.example.tracking.repository.DeliveryHistoryRepository;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class TrackingController {

    private final DeliveryHistoryRepository historyRepository;
    private final StringRedisTemplate redisTemplate;

    public TrackingController(DeliveryHistoryRepository historyRepository, StringRedisTemplate redisTemplate) {
        this.historyRepository = historyRepository;
        this.redisTemplate = redisTemplate;
    }

    // Delivery agent sends updates to /app/update-location
    // It gets broadcasted to anyone subscribed to /topic/location
    @MessageMapping("/update-location")
    @SendTo("/topic/location")
    public DeliveryLocation updateLocation(DeliveryLocation location) {
        // 1. Save to PostgreSQL (Historical Data)
        DeliveryHistory history = new DeliveryHistory(
                location.getOrderId(),
                location.getLatitude(),
                location.getLongitude());
        historyRepository.save(history);

        // 2. Cache in Redis (Real-time Latest State) - with fail-safe
        try {
            String redisKey = "delivery:latest:" + location.getOrderId();
            String pos = location.getLatitude() + "," + location.getLongitude();
            redisTemplate.opsForValue().set(redisKey, pos);
        } catch (Exception e) {
            // Redis might not be running, log but don't crash
            System.err.println("Warning: Redis connectivity failed. Caching skipped.");
        }

        // 3. Unique Feature: Server-side Geofencing Utility
        // Calculate distance to a mock destination [12.9800, 77.6100]
        double dist = calculateDistance(location.getLatitude(), location.getLongitude(), 12.9800, 77.6100);
        if (dist < 300) {
            System.out.println("GEOFENCE ALERT: Order " + location.getOrderId() + " is within 300m of destination!");
        }

        return location;
    }

    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        double R = 6371e3; // meters
        double p1 = Math.toRadians(lat1);
        double p2 = Math.toRadians(lat2);
        double dP = Math.toRadians(lat2 - lat1);
        double dL = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dP / 2) * Math.sin(dP / 2) +
                Math.cos(p1) * Math.cos(p2) *
                        Math.sin(dL / 2) * Math.sin(dL / 2);
        return 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a)) * R;
    }
}
