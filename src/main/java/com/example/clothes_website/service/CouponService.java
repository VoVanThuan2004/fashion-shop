package com.example.clothes_website.service;

import com.example.clothes_website.dto.request.CouponFilterRequest;
import com.example.clothes_website.dto.request.CouponRequest;
import com.example.clothes_website.dto.response.CouponResponse;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CouponService {
    CouponResponse createCoupon(CouponRequest couponRequest);

    List<CouponResponse> getAllCoupons();

    CouponResponse updateCoupon(Integer couponId, CouponRequest couponRequest);

    Page<CouponResponse> getCoupons(CouponFilterRequest request, @Min(0) int page, @Min(1) @Max(100) int size, String sortBy, String sortDir);
}
