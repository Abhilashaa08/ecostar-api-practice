package com.example.ecostar.controller;

import com.example.ecostar.model.AddressInput;
import com.example.ecostar.model.AddressValidationResult;
import com.example.ecostar.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/addresses")
public class AddressController {
    private final AddressService service;
    public AddressController(AddressService service){ this.service = service; }

    @PostMapping("/validate")
    public ResponseEntity<AddressValidationResult> validate(@Valid @RequestBody AddressInput in){
        return ResponseEntity.ok(service.validate(in));
    }
}
