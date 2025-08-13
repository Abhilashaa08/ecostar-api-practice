package com.example.ecostar.model;

import jakarta.validation.constraints.NotBlank;

public record AddressInput(
        @NotBlank String line1,
        String line2,
        @NotBlank String city,
        @NotBlank String state,
        @NotBlank String postalCode
) {}
