package com.busproject.bus_service.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId; //

    private String passengerName; //
    private String busNumber; //
    private String source; //
    private String destination; //
    private Double ticketFare; //
    private String couponCode; //
    private Double finalPayableAmount; //
}