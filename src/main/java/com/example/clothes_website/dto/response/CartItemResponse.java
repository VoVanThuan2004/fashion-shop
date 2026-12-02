package com.example.clothes_website.dto.response;

import lombok.*;

@Getter @Setter
@Builder
public class CartItemResponse {
    private long cartItemId;
    private int productVariantId;
    private String productVariantName;
    private String productImage;
    private double productPrice;
    private int quantity;
}
