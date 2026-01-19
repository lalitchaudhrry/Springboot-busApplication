package com.busproject.bus_service.controller;



import com.busproject.bus_service.entity.Booking;
import com.busproject.bus_service.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bus")
public class BusBookingController {

    @Autowired
    private BusService busService;

    @PostMapping("/book") // [cite: 32, 58]
    public Booking bookTicket(@RequestBody Booking booking) {
        return busService.processBooking(booking);
    }
}