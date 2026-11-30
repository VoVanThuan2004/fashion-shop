package com.example.clothes_website.controller;

import com.example.clothes_website.dto.request.CouponFilterRequest;
import com.example.clothes_website.dto.request.CouponRequest;
import com.example.clothes_website.dto.response.ApiResponse;
import com.example.clothes_website.dto.response.CouponResponse;
import com.example.clothes_website.service.CouponService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/coupons")
@RequiredArgsConstructor
public class CouponController {
    private final CouponService couponService;

    @PostMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CouponResponse>> createCoupon(@Valid @RequestBody CouponRequest couponRequest) {
        CouponResponse couponResponse = couponService.createCoupon(couponRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<CouponResponse>builder()
                        .status("success")
                        .code(HttpStatus.CREATED.value())
                        .message("Tạo mã giảm giá thành công")
                        .data(couponResponse)
                        .build()
        );
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<List<CouponResponse>>> getAllCoupons() {
        List<CouponResponse> couponResponses = couponService.getAllCoupons();

        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<List<CouponResponse>>builder()
                        .status("success")
                        .code(HttpStatus.OK.value())
                        .message("Lấy danh sách mã giảm giá")
                        .data(couponResponses)
                        .build()
        );
    }

    @PutMapping("/{couponId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<?>> updateCoupon(
            @PathVariable Integer couponId,
            @Valid @RequestBody CouponRequest couponRequest
    ) {
        CouponResponse couponResponse = couponService.updateCoupon(couponId, couponRequest);

        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<CouponResponse>builder()
                        .status("success")
                        .code(HttpStatus.OK.value())
                        .message("Cập nhật mã giảm giá thành công")
                        .data(couponResponse)
                        .build()
        );
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Page<CouponResponse>>> getCoupons(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(required = false) Boolean isExpired,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {

        CouponFilterRequest request = new CouponFilterRequest();
        request.setKeyword(keyword);
        request.setIsActive(isActive);
        request.setIsExpired(isExpired);

        Page<CouponResponse> result = couponService.getCoupons(
                request, page, size, sortBy, sortDir
        );

        return ResponseEntity.ok(
                ApiResponse.<Page<CouponResponse>>builder()
                        .status("success")
                        .code(HttpStatus.OK.value())
                        .message("Lấy danh sách mã giảm giá thành công")
                        .data(result)
                        .build()
        );
    }
}
