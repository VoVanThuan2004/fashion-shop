package com.example.clothes_website.mapper;

import com.example.clothes_website.dto.response.CartItemResponse;
import com.example.clothes_website.entity.CartItem;
import com.example.clothes_website.entity.ProductVariant;
import com.example.clothes_website.entity.ProductVariantMedia;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
public class CartItemMapper {

    public CartItemResponse mapToResponse(CartItem cartItem) {
        ProductVariant variant = cartItem.getProductVariant();

        return CartItemResponse.builder()
                .cartItemId(cartItem.getCartItemId())
                .productVariantId(variant.getProductVariantId())
                .productVariantName(variant.getVariantName())
                .productPrice(variant.getSellingPrice())
                .quantity(cartItem.getQuantity())
                .productImage(resolveImageUrl(variant))
                .build();
    }

    public List<CartItemResponse> mapToResponseList(List<CartItem> cartItems) {
        return cartItems.stream()
                .map(this::mapToResponse)
                .toList();
    }

    private String resolveImageUrl(ProductVariant variant) {
        return variant.getMediaAssociations().stream()
                .sorted(Comparator
                        .comparing(ProductVariantMedia::isFeatured).reversed()   // featured lên đầu
                        .thenComparingInt(ProductVariantMedia::getPosition))     // rồi theo thứ tự
                .map(m -> m.getMedia().getUrl())   // đổi getUrl() theo field thật của ProductMedia
                .findFirst()
                .orElse(null);                     // hoặc ảnh placeholder mặc định
    }
}
