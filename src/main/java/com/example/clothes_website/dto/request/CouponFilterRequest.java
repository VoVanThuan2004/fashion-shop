package com.example.clothes_website.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CouponFilterRequest {

    private String keyword;

    private Boolean isActive;

    private Boolean isExpired;
}
