package com.challenge.backend.controller;

import com.challenge.backend.dto.AddItemRequest;
import com.challenge.backend.dto.UpdateQuantityRequest;
import com.challenge.backend.model.Cart;
import com.challenge.backend.service.CartService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
@Slf4j
public class CartController {

    private final CartService cartService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<Cart> getCartByUserId(@PathVariable Long userId) {
        log.info("GET /api/carts/user/{} - Get cart by user", userId);

        Optional<Cart> cart = cartService.getCartByUserId(userId);

        if (cart.isEmpty()) {
            Cart emptyCart = cartService.getOrCreateCart(userId);
            return ResponseEntity.ok(emptyCart);
        }

        return ResponseEntity.ok(cart.get());
    }

    @GetMapping("/user/{userId}/total")
    public ResponseEntity<BigDecimal> getCartTotal(@PathVariable Long userId) {
        log.info("GET /api/carts/user/{}/total - Get cart total", userId);
        BigDecimal total = cartService.getCartTotal(userId);
        return ResponseEntity.ok(total);
    }

    @GetMapping("/user/{userId}/items/count")
    public ResponseEntity<Integer> getTotalItems(@PathVariable Long userId) {
        log.info("GET /api/carts/user/{}/items/count - Get total items", userId);
        Integer count = cartService.getTotalItems(userId);
        return ResponseEntity.ok(count);
    }

    @PostMapping("/user/{userId}/items")
    public ResponseEntity<?> addItemToCart(@PathVariable Long userId,
            @RequestBody AddItemRequest request) {
        log.info("POST /api/carts/user/{}/items - Add item to cart", userId);

        try {
            Cart cart = cartService.addItemToCart(userId, request.getProductId(),
                    request.getQuantity());
            return ResponseEntity.status(HttpStatus.CREATED).body(cart);
        } catch (IllegalArgumentException e) {
            log.error("Error adding item to cart: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("Unexpected error: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error adding item to cart"));
        }
    }

    @PutMapping("/user/{userId}/items/{productId}")
    public ResponseEntity<?> updateItemQuantity(@PathVariable Long userId,
            @PathVariable Long productId, @RequestBody UpdateQuantityRequest request) {
        log.info("PUT /api/carts/user/{}/items/{} - Update quantity", userId, productId);

        try {
            if (request.getQuantity() == null) {
                return ResponseEntity.badRequest().body(Map.of("error", "Quantity is required"));
            }

            Cart cart = cartService.updateItemQuantity(userId, productId, request.getQuantity());
            return ResponseEntity.ok(cart);
        } catch (IllegalArgumentException e) {
            log.error("Error updating quantity: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("Unexpected error: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error updating quantity"));
        }
    }

    @DeleteMapping("/user/{userId}/items/{productId}")
    public ResponseEntity<?> removeItemFromCart(@PathVariable Long userId,
            @PathVariable Long productId) {
        log.info("DELETE /api/carts/user/{}/items/{} - Remove item", userId, productId);

        try {
            Cart cart = cartService.removeItemFromCart(userId, productId);
            return ResponseEntity.ok(cart);
        } catch (IllegalArgumentException e) {
            log.error("Error removing item: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("Unexpected error: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error removing item"));
        }
    }

    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Cart> clearCart(@PathVariable Long userId) {
        log.info("DELETE /api/carts/user/{} - Clear cart", userId);
        Cart cart = cartService.clearCart(userId);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/user/{userId}/delete")
    public ResponseEntity<Void> deleteCart(@PathVariable Long userId) {
        log.info("DELETE /api/carts/user/{}/delete - Delete cart", userId);
        cartService.deleteCart(userId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}/has-items")
    public ResponseEntity<Boolean> hasItems(@PathVariable Long userId) {
        log.info("GET /api/carts/user/{}/has-items - Check if cart has items", userId);
        boolean hasItems = cartService.hasItems(userId);
        return ResponseEntity.ok(hasItems);
    }
}
