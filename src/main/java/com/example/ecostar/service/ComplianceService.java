package com.example.ecostar.service;

import com.example.ecostar.exception.NotFoundException;
import com.example.ecostar.infra.ComplianceRepository;
import com.example.ecostar.infra.EventPublisher;
import com.example.ecostar.model.ComplianceStatus;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Service
public class ComplianceService {
    private final ComplianceRepository repo;
    private final EventPublisher events;
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    public ComplianceService(ComplianceRepository repo, EventPublisher events){
        this.repo = repo; this.events = events;
    }

    public String startComplianceAsync(String orderId){
        String trackingId = UUID.randomUUID().toString();
        repo.put(trackingId, "PENDING", orderId);
        events.publish("compliance.requested", trackingId, orderId);

        // Simulate async worker finishing after 1s
        scheduler.schedule(() -> {
            repo.updateStatus(trackingId, "CLEAR");
            events.publish("compliance.completed", trackingId, "CLEAR");
        }, 1, TimeUnit.SECONDS);

        return trackingId;
    }

    public ComplianceStatus getStatus(String trackingId){
        return repo.get(trackingId).orElseThrow(() -> new NotFoundException("Tracking ID not found"));
    }
}
