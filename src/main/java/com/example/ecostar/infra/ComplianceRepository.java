package com.example.ecostar.infra;

import com.example.ecostar.model.ComplianceStatus;
import java.util.Optional;

public interface ComplianceRepository {
    void put(String trackingId, String status, String orderId);
    Optional<ComplianceStatus> get(String trackingId);
    void updateStatus(String trackingId, String status);
}
