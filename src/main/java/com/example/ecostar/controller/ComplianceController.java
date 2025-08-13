package com.example.ecostar.controller;

import com.example.ecostar.model.ComplianceAccepted;
import com.example.ecostar.model.ComplianceStatus;
import com.example.ecostar.service.ComplianceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ComplianceController {
    private final ComplianceService service;
    public ComplianceController(ComplianceService service){ this.service = service; }

    @PostMapping("/api/v1/orders/{orderId}/compliance-check")
    public ResponseEntity<ComplianceAccepted> start(@PathVariable String orderId){
        String trackingId = service.startComplianceAsync(orderId);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(new ComplianceAccepted(trackingId));
    }

    @GetMapping("/api/v1/compliance/{trackingId}/status")
    public ResponseEntity<ComplianceStatus> status(@PathVariable String trackingId){
        return ResponseEntity.ok(service.getStatus(trackingId));
    }
}
