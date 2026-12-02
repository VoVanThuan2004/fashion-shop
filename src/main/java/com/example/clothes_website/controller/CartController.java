package com.example.clothes_website.controller;

import com.example.clothes_website.dto.request.CartRequest;
import com.example.clothes_website.dto.response.ApiResponse;
import com.example.clothes_website.dto.response.CartResponse;
import com.example.clothes_website.security.CustomUserDetails;
import com.example.clothes_website.service.CartService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/carts")
public class CartController {
    private final CartService cartService;

    // Thêm sản phẩm vào giỏ hàng
    @PostMapping("")
    public ResponseEntity<ApiResponse<CartResponse>> addCart(
        @Valid @RequestBody CartRequest cartRequest,
        @AuthenticationPrincipal CustomUserDetails customUserDetails
    ) {
        int userId = customUserDetails.getUserId();

        CartResponse cartResponse = cartService.addCart(userId, cartRequest);

        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<CartResponse>builder()
                        .status("success")
                        .code(HttpStatus.OK.value())
                        .message("Thêm sản phẩm vào giỏ hàng thành công")
                        .data(cartResponse)
                        .build()
        );
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse<CartResponse>> getCart(@AuthenticationPrincipal CustomUserDetails customUserDetails) {

        CartResponse cartResponse = cartService.getCart(customUserDetails.getUserId());

        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<CartResponse>builder()
                        .status("success")
                        .code(HttpStatus.OK.value())
                        .message("Lấy giỏ hàng của người dùng thành công")
                        .data(cartResponse)
                        .build()
        );
    }

    // Xóa sản phẩm ra khỏi giỏ hàng
    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<ApiResponse<CartResponse>> removeCartItem(
            @PathVariable Long cartItemId,
            @AuthenticationPrincipal CustomUserDetails customUserDetails
    ) {
        CartResponse cartResponse = cartService.removeCartItem(customUserDetails.getUserId(), cartItemId);

        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<CartResponse>builder()
                        .status("success")
                        .code(HttpStatus.OK.value())
                        .message("Xóa sản phẩm ra khỏi giỏ hàng thành công")
                        .data(cartResponse)
                        .build()
        );
    }

    // Cập nhật số lượng sản phẩm trong giỏ hàng
    @PutMapping("/{cartItemId}/quantity")
    public ResponseEntity<ApiResponse<CartResponse>> updateCartQuantity(
            @PathVariable Long cartItemId,
            @RequestParam Integer quantity,
            @AuthenticationPrincipal CustomUserDetails customUserDetails
    ) {
        CartResponse cartResponse =cartService.updateCartQuantity(customUserDetails.getUserId(), cartItemId, quantity);

        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<CartResponse>builder()
                        .status("success")
                        .code(HttpStatus.OK.value())
                        .message("Cập nhật số lượng sản phẩm thành công")
                        .data(cartResponse)
                        .build()
        );
    }
}
