package com.busproject.bus_service.dto;


import lombok.Data;

@Data
public class CouponDTO {
    private String couponCode; // [cite: 47]
    private Double discountPercentage; // [cite: 48]
    private boolean active; // [cite: 50]
}
