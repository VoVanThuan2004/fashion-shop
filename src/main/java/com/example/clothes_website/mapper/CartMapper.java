package com.example.clothes_website.mapper;

import com.example.clothes_website.dto.response.CartResponse;
import com.example.clothes_website.entity.Cart;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CartMapper {
    private final CartItemMapper cartItemMapper;

    public CartResponse mapToResponse(Cart cart) {
        return CartResponse.builder()
                .cartId(cart.getCartId())
                .totalQuantity(cart.getCartItems().size())
                .totalPrice(cart.getCartItems().stream()
                        .mapToDouble(item -> item.getProductVariant().getSellingPrice() * item.getQuantity())
                        .sum()
                )
                .items(cartItemMapper.mapToResponseList(cart.getCartItems()))
                .build();
    }
}
