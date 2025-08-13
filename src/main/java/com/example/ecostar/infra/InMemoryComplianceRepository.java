package com.example.ecostar.infra;

import com.example.ecostar.model.ComplianceStatus;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryComplianceRepository implements ComplianceRepository {
    private final Map<String, ComplianceStatus> store = new ConcurrentHashMap<>();

    @Override
    public void put(String trackingId, String status, String orderId) {
        store.put(trackingId, new ComplianceStatus(trackingId, status, orderId));
    }

    @Override
    public Optional<ComplianceStatus> get(String trackingId) {
        return Optional.ofNullable(store.get(trackingId));
    }

    @Override
    public void updateStatus(String trackingId, String status) {
        ComplianceStatus cur = store.get(trackingId);
        if (cur != null){
            store.put(trackingId, new ComplianceStatus(trackingId, status, cur.orderId()));
        }
    }
}
