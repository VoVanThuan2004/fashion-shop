package com.example.clothes_website.service;

import com.example.clothes_website.dto.request.CartRequest;
import com.example.clothes_website.dto.response.ApiResponse;
import com.example.clothes_website.dto.response.CartResponse;
import com.example.clothes_website.entity.Cart;
import com.example.clothes_website.entity.CartItem;
import com.example.clothes_website.entity.ProductVariant;
import com.example.clothes_website.exception.BadRequestException;
import com.example.clothes_website.exception.ResourceNotFoundException;
import com.example.clothes_website.mapper.CartMapper;
import com.example.clothes_website.repository.CartItemRepository;
import com.example.clothes_website.repository.CartRepository;
import com.example.clothes_website.repository.ProductVariantRepository;
import com.example.clothes_website.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final ProductVariantRepository productVariantRepository;
    private final CartMapper cartMapper;
    private final CartItemRepository cartItemRepository;

    @Transactional
    @Override
    public CartResponse getCart(int userId) {
        Cart cart = getOrCreateCart(userId);

        return cartMapper.mapToResponse(cart);
    }

    @Transactional
    @Override
    public CartResponse addCart(int userId, CartRequest cartRequest) {
        ProductVariant productVariant = getProductVariantById(cartRequest.getProductVariantId());
        int requestedQty = cartRequest.getQuantity();

        // 1. Lấy giỏ hàng hoặc tạo mới
        Cart cart = getOrCreateCart(userId);

        // 2. Tìm item trùng variant trong giỏ
        CartItem cartItem = cart.getCartItems().stream()
                .filter(item -> item.getProductVariant().getProductVariantId() == productVariant.getProductVariantId())
                .findFirst().orElse(null);

        int newQuantity = (cartItem == null ? 0 : cartItem.getQuantity()) + requestedQty;

        // 3. Kiểm tra giới hạn và tồn kho trên TỔNG số lượng sau khi cộng dồn
        validateQuantity(productVariant, newQuantity);

        if (cartItem != null) {
            cartItem.setQuantity(newQuantity);
        }
        else {
            cartItem = new CartItem();
            cartItem.setProductVariant(productVariant);
            cartItem.setQuantity(requestedQty);
            cart.addItem(cartItem);
        }

        cartRepository.save(cart);

        return cartMapper.mapToResponse(cart);
    }

    @Override
    @Transactional
    public CartResponse removeCartItem(int userId, Long cartItemId) {
        CartItem cartItem = cartItemRepository.findByCartItemIdAndCart_User_UserId(cartItemId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Sản phẩm trong giỏ hàng không tồn tại"));

        Cart cart = cartItem.getCart();
        cart.removeItem(cartItem);

        return cartMapper.mapToResponse(cart);
    }

    @Override
    @Transactional
    public CartResponse updateCartQuantity(int userId, Long cartItemId, Integer quantity) {
        // 1. Kiểm tra cart item
        CartItem cartItem = cartItemRepository.findByCartItemIdAndCart_User_UserId(cartItemId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Sản phẩm trong giỏ hàng không tồn tại"));

        // 2. Validate số lượng mới
        validateQuantity(cartItem.getProductVariant(), quantity);

        // 3. Cập nhật số lượng
        cartItem.setQuantity(quantity);

        return cartMapper.mapToResponse(cartItem.getCart());
    }


    @Transactional
    public Cart getOrCreateCart(int userId) {
        return cartRepository.findCartByUserId(userId)
                .orElseGet(() -> createCart(userId));
    }

    private Cart createCart(int userId) {
        Cart cart = new Cart();
        cart.setUser(userRepository.getReferenceById(userId));
        try {
            return cartRepository.saveAndFlush(cart);
        } catch (DataIntegrityViolationException e) {
            // Hai request cùng lúc cùng tạo giỏ, request kia thắng, ta lấy lại giỏ đã có
            return cartRepository.findCartByUserId(userId)
                    .orElseThrow(() -> e);
        }
    }

    private ProductVariant getProductVariantById(int productVariantId) {
        return productVariantRepository.findById(productVariantId)
                .orElseThrow(() -> new ResourceNotFoundException("Sản phẩm biến thể không tồn tại"));
    }

    private void validateQuantity(ProductVariant variant, int totalQty) {
        if (totalQty > 99) {   // ví dụ 99
            throw new BadRequestException("Mỗi sản phẩm tối đa " + 99 + " trong giỏ");
        }
        if (totalQty > variant.getInventory().getQuantity()) {   // đổi theo tên field tồn kho thật của bạn
            throw new BadRequestException("Chỉ còn " + variant.getInventory().getQuantity() + " sản phẩm trong kho");
        }
    }
}
