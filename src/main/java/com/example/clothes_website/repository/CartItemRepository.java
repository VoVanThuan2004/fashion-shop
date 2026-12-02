package com.example.clothes_website.repository;

import com.example.clothes_website.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByCartItemIdAndCart_User_UserId(Long cartItemId, int userId);
}
