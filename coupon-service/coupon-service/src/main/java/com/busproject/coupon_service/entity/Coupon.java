package com.busproject.coupon_service.entity;


import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Coupon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long couponId; // [cite: 46]

    @Column(unique = true)
    private String couponCode; // [cite: 47]

    private Double discountPercentage; // [cite: 48]
    private LocalDate expiryDate; // [cite: 49]
    private boolean active; // [cite: 50]
}
