package com.example.clothes_website.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
public class CouponRequest {
    private String couponCode; // Optional

    @NotNull(message = "Giá trị giảm giá không được để trống")
    @DecimalMin(value = "0.01", message = "Giá trị giảm giá phải lớn hơn 0")
    private Double discountPrice;

    @NotNull(message = "Giá trị đơn hàng tối thiểu không được để trống")
    @DecimalMin(value = "0.0", message = "Giá trị đơn hàng tối thiểu không được âm")
    private Double minOrderValue;

    @NotNull(message = "Giới hạn lượt sử dụng không được để trống")
    @Min(value = 1, message = "Giới hạn lượt sử dụng phải ít nhất là 1")
    private Integer usageLimit;

    @NotNull(message = "Thời gian hết hạn không được để trống")
    @Future(message = "Thời gian hết hạn phải lớn hơn thời điểm hiện tại")
    private Instant expiredAt;
}
