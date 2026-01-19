package com.busproject.coupon_service.controller;



import com.busproject.coupon_service.entity.Coupon;
import com.busproject.coupon_service.service.CouponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/coupons")
public class CouponController {

    @Autowired
    private CouponService couponService;

    @PostMapping("/add") // [cite: 52]
    public Coupon addCoupon(@RequestBody Coupon coupon) {
        return couponService.saveCoupon(coupon);
    }

    @GetMapping("/validate/{code}") // [cite: 54, 59]
    public Coupon validate(@PathVariable String code) {
        return couponService.validateCoupon(code);
    }
}