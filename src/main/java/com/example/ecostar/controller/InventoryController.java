package com.example.ecostar.controller;

import com.example.ecostar.model.ReserveRequest;
import com.example.ecostar.model.ReservationResult;
import com.example.ecostar.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {
    private final InventoryService service;
    public InventoryController(InventoryService service){ this.service = service; }

    @PostMapping("/reservations")
    public ResponseEntity<ReservationResult> reserve(@Valid @RequestBody ReserveRequest req){
        ReservationResult result = service.reserve(req.sku(), req.quantity());
        return result.success()
                ? ResponseEntity.ok(result)
                : ResponseEntity.status(HttpStatus.CONFLICT).body(result);
    }
}
