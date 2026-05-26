package com.example.java_service_ss11_b1.controller;

import com.example.java_service_ss11_b1.dto.ShippingRequest;
import com.example.java_service_ss11_b1.dto.ShippingResponse;
import com.example.java_service_ss11_b1.service.ShippingCalculator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shipping")
public class ShippingController {

    private final ShippingCalculator shippingCalculator;

    public ShippingController(
            ShippingCalculator shippingFeeCalculator
    ) {
        this.shippingCalculator = shippingFeeCalculator;
    }

    @PostMapping("/calculate")
    public ResponseEntity<?> calculateShippingFee(
            @RequestBody ShippingRequest request
    ) {

        double fee = shippingCalculator.calculateFee(
                request.getWeightKg(),
                request.getDistanceKm()
        );

        return ResponseEntity.ok(
                new ShippingResponse(fee)
        );
    }
}