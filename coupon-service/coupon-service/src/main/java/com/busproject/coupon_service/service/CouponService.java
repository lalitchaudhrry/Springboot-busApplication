package com.busproject.coupon_service.service;


import com.busproject.coupon_service.entity.Coupon;
import com.busproject.coupon_service.repository.CouponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class CouponService {

    @Autowired
    private CouponRepository couponRepository;

    public Coupon validateCoupon(String code) {
        return couponRepository.findByCouponCode(code)
                .filter(c -> c.isActive() && c.getExpiryDate().isAfter(LocalDate.now()))
                .orElse(null); //
    }

    public Coupon saveCoupon(Coupon coupon) {
        return couponRepository.save(coupon); // [cite: 52]
    }
}