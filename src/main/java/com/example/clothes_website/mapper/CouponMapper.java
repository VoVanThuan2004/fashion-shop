package com.example.clothes_website.mapper;

import com.example.clothes_website.dto.response.CouponResponse;
import com.example.clothes_website.entity.Coupon;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CouponMapper {

    public CouponResponse mapToResponse(Coupon coupon) {
        return CouponResponse.builder()
                .couponId(coupon.getCouponId())
                .couponCode(coupon.getCouponCode())
                .discountPrice(coupon.getDiscountPrice())
                .minOrderValue(coupon.getMinOrderValue())
                .usageLimit(coupon.getUsageLimit())
                .usedCount(coupon.getUsedCount())
                .isActive(coupon.isActive())
                .expiredAt(coupon.getExpiredAt())
                .build();
    }

    public List<CouponResponse> mapToResponseList(List<Coupon> coupons) {
        return coupons.stream()
                .map(this::mapToResponse)
                .toList();
    }
}
