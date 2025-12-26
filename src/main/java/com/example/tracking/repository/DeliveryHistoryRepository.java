package com.example.tracking.repository;

import com.example.tracking.model.DeliveryHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DeliveryHistoryRepository extends JpaRepository<DeliveryHistory, Long> {
    List<DeliveryHistory> findByOrderIdOrderByTimestampAsc(String orderId);
}
