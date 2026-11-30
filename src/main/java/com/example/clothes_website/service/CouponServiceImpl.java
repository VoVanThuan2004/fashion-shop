package com.example.clothes_website.service;

import com.example.clothes_website.dto.request.CouponFilterRequest;
import com.example.clothes_website.dto.request.CouponRequest;
import com.example.clothes_website.dto.response.ApiResponse;
import com.example.clothes_website.dto.response.CouponResponse;
import com.example.clothes_website.entity.Coupon;
import com.example.clothes_website.exception.ResourceNotFoundException;
import com.example.clothes_website.mapper.CouponMapper;
import com.example.clothes_website.repository.CouponRepository;
import com.example.clothes_website.specification.CouponSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CouponServiceImpl implements CouponService {
    private final CouponRepository couponRepository;
    private final CouponMapper couponMapper;

    @Override
    public CouponResponse createCoupon(CouponRequest couponRequest) {
        String couponCode = couponRequest.getCouponCode();

        if (couponCode == null || couponCode.isBlank()) {
            couponCode = generateCouponCode();
        } else {
            couponCode = couponCode.trim().toUpperCase();

            if (couponRepository.existsByCouponCode(couponCode)) {
                throw new RuntimeException("Mã coupon đã tồn tại");
            }
        }

        // Tạo coupon
        Coupon coupon = Coupon.builder()
                .couponCode(couponRequest.getCouponCode())
                .discountPrice(couponRequest.getDiscountPrice())
                .minOrderValue(couponRequest.getMinOrderValue())
                .usageLimit(couponRequest.getUsageLimit())
                .usedCount(0)
                .isActive(true)
                .expiredAt(couponRequest.getExpiredAt())
                .build();

        coupon = couponRepository.save(coupon);

        return couponMapper.mapToResponse(coupon);
    }

    @Override
    public List<CouponResponse> getAllCoupons() {
        List<Coupon> coupons = couponRepository.findAllCoupons();

        // Chuyển sang response
        return couponMapper.mapToResponseList(coupons);
    }

    @Override
    public CouponResponse updateCoupon(Integer couponId, CouponRequest couponRequest) {
        // Kiểm tra Coupon
        Coupon coupon = getCouponById(couponId);

        // Cập nhật thông tin Coupon
        coupon.setCouponCode(couponRequest.getCouponCode());
        coupon.setDiscountPrice(couponRequest.getDiscountPrice());
        coupon.setMinOrderValue(couponRequest.getMinOrderValue());
        coupon.setUsageLimit(couponRequest.getUsageLimit());
        coupon.setExpiredAt(couponRequest.getExpiredAt());

        couponRepository.save(coupon);

        return couponMapper.mapToResponse(coupon);
    }

    @Override
    public Page<CouponResponse> getCoupons(CouponFilterRequest request, int page, int size, String sortBy, String sortDir) {
        // Validate sorting field
        List<String> allowedSortFields = List.of(
                "createdAt",
                "expiredAt",
                "discountPrice",
                "minOrderValue",
                "couponCode"
        );

        if (!allowedSortFields.contains(sortBy)) {
            throw new IllegalArgumentException("Invalid sort field");
        }

        Sort.Direction direction = Sort.Direction.fromString(sortDir);

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(direction, sortBy)
        );

        Page<Coupon> coupons = couponRepository.findAll(
                CouponSpecification.filter(request),
                pageable
        );

        return coupons.map(couponMapper::mapToResponse);
    }

    private String generateCouponCode() {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        SecureRandom random = new SecureRandom();

        StringBuilder code = new StringBuilder("VT");

        for (int i = 0; i < 8; i++) {
            int index = random.nextInt(characters.length());
            code.append(characters.charAt(index));
        }

        return code.toString();
    }

    private Coupon getCouponById(Integer couponId) {
        return couponRepository.findById(couponId)
                .orElseThrow(() -> new ResourceNotFoundException("Mã giảm giá không tồn tại"));
    }
}
