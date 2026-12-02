package com.example.clothes_website.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter @Setter
@Builder
public class AdminProductResponse {
    private int productId;
    private int categoryId;
    private int brandId;
    private String name;
    private double price;
    private String description;
    private String imagePath;
    private boolean isActive;
    private Instant createdAt;
    private Instant updatedAt;
}
