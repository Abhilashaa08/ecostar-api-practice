package com.example.ecostar.model;

public record AddressValidationResult(
        boolean valid,
        String normalizedLine1,
        String normalizedLine2,
        String city,
        String state,
        String postalCode,
        String reason
) {}
