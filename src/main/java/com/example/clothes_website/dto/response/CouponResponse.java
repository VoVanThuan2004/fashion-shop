package com.example.clothes_website.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter @Setter
@Builder
public class CouponResponse {
    private int couponId;
    private String couponCode;
    private Double discountPrice;
    private Double minOrderValue;
    private int usageLimit;
    private int usedCount;
    private boolean isActive;
    private Instant expiredAt;
}
