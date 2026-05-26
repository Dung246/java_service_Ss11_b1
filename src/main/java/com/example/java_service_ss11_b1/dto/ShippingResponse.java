package com.example.java_service_ss11_b1.dto;

public class ShippingResponse {

    private double totalFee;

    public ShippingResponse(double totalFee) {
        this.totalFee = totalFee;
    }

    public double getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(double totalFee) {
        this.totalFee = totalFee;
    }
}