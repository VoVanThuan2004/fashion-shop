package com.example.clothes_website.service;

import com.example.clothes_website.dto.request.CartRequest;
import com.example.clothes_website.dto.response.ApiResponse;
import com.example.clothes_website.dto.response.CartResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;

public interface CartService {
    CartResponse getCart(int userId);

    CartResponse addCart(int userId, CartRequest cartRequest);

    CartResponse removeCartItem(int userId, Long cartItemId);

    CartResponse updateCartQuantity(int userId, Long cartItemId, Integer quantity);
}
