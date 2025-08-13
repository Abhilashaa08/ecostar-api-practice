package com.example.ecostar.service;

import com.example.ecostar.model.AddressInput;
import com.example.ecostar.model.AddressValidationResult;
import org.springframework.stereotype.Service;

@Service
public class AddressService {

    // Stub: pretend to normalize and validate for free/local testing
    public AddressValidationResult validate(AddressInput in){
        boolean valid = in.postalCode() != null && in.postalCode().matches("^[0-9]{5}$");

        String reason = valid ? "OK" : "POSTAL_CODE_INVALID";
        return new AddressValidationResult(
                valid,
                in.line1().toUpperCase(),
                in.line2() == null ? null : in.line2().toUpperCase(),
                in.city().toUpperCase(),
                in.state().toUpperCase(),
                in.postalCode(),
                reason
        );
    }
}
