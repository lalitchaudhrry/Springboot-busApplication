package com.busproject.bus_service.service;



import com.busproject.bus_service.dto.CouponDTO;
import com.busproject.bus_service.entity.Booking;
import com.busproject.bus_service.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class BusService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private RestTemplate restTemplate;

    public Booking processBooking(Booking booking) {
        double finalAmount = booking.getTicketFare(); // [cite: 21]

        if (booking.getCouponCode() != null && !booking.getCouponCode().isEmpty()) {
            // REST call to Coupon Service [cite: 59, 75]
            String url = "http://coupon-service/coupons/validate/" + booking.getCouponCode();
            try {
                CouponDTO coupon = restTemplate.getForObject(url, CouponDTO.class); // [cite: 56, 60]

                if (coupon != null && coupon.isActive()) {
                    // Calculate discount [cite: 62, 91]
                    double discount = (finalAmount * coupon.getDiscountPercentage()) / 100;
                    finalAmount -= discount;
                }
            } catch (Exception e) {
                // Handle case where Coupon Service is down or code is invalid
                System.out.println("Coupon validation failed: " + e.getMessage());
            }
        }

        booking.setFinalPayableAmount(finalAmount);
        return bookingRepository.save(booking); // [cite: 34, 63]
    }
}
