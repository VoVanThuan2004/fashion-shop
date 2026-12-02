package com.example.clothes_website.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CartRequest {

    @NotNull(message = "Mã biến thể sản phẩm không được để trống")
    @Positive(message = "Mã biến thể sản phẩm không hợp lệ")
    private Integer productVariantId;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải ít nhất là 1")
    @Max(value = 99, message = "Số lượng tối đa là 99")
    private Integer quantity;
}
