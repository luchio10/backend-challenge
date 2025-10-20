package com.challenge.backend.service;

import com.challenge.backend.model.Cart;
import com.challenge.backend.model.CartItem;
import com.challenge.backend.model.Product;
import com.challenge.backend.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartService {

    private final CartRepository cartRepository;
    private final ProductService productService;

    public Cart getOrCreateCart(Long userId) {
        log.info("Getting or creating cart for user: {}", userId);

        Optional<Cart> existingCart = cartRepository.findByUserId(userId);

        if (existingCart.isPresent()) {
            return existingCart.get();
        }

        Cart newCart = new Cart();
        newCart.setUserId(userId);
        newCart.setItems(new ArrayList<>());
        newCart.setCreatedAt(LocalDateTime.now());
        newCart.setUpdatedAt(LocalDateTime.now());

        return cartRepository.save(newCart);
    }

    public Optional<Cart> getCartByUserId(Long userId) {
        log.info("Fetching cart for user: {}", userId);
        return cartRepository.findByUserId(userId);
    }

    public Cart addItemToCart(Long userId, Long productId, Integer quantity) {
        log.info("Adding product {} to cart of user {} (quantity: {})", productId, userId,
                quantity);

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        Product product = productService.getProductByIdOrThrow(productId);

        if (product.getStock() < quantity) {
            throw new IllegalArgumentException(
                    "Insufficient stock. Available: " + product.getStock());
        }

        Cart cart = getOrCreateCart(userId);

        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProductId().equals(productId)).findFirst();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            int newQuantity = item.getQuantity() + quantity;

            item.setQuantity(newQuantity);
            log.info("Updated quantity for product {} in cart. New quantity: {}", productId,
                    newQuantity);
        } else {
            CartItem newItem = new CartItem();
            newItem.setProductId(productId);
            newItem.setProductName(product.getName());
            newItem.setQuantity(quantity);
            newItem.setPrice(product.getPrice());
            newItem.setImageUrl(product.getImageUrl());
            newItem.setAddedAt(LocalDateTime.now());

            cart.getItems().add(newItem);
            log.info("Added new product {} to cart", productId);
        }

        cart.setUpdatedAt(LocalDateTime.now());
        return cartRepository.save(cart);
    }

    public Cart removeItemFromCart(Long userId, Long productId) {
        log.info("Removing product {} from cart of user {}", productId, userId);

        Cart cart = getOrCreateCart(userId);

        boolean removed = cart.getItems().removeIf(item -> item.getProductId().equals(productId));

        if (!removed) {
            throw new IllegalArgumentException("Product not found in cart: " + productId);
        }

        cart.setUpdatedAt(LocalDateTime.now());
        return cartRepository.save(cart);
    }

    public Cart updateItemQuantity(Long userId, Long productId, Integer quantity) {
        log.info("Updating quantity for product {} in cart of user {}. New quantity: {}", productId,
                userId, quantity);

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        Product product = productService.getProductByIdOrThrow(productId);

        if (product.getStock() < quantity) {
            throw new IllegalArgumentException(
                    "Insufficient stock. Available: " + product.getStock());
        }

        Cart cart = getOrCreateCart(userId);

        CartItem item = cart.getItems().stream().filter(i -> i.getProductId().equals(productId))
                .findFirst().orElseThrow(() -> new IllegalArgumentException(
                        "Product not found in cart: " + productId));

        item.setQuantity(quantity);
        cart.setUpdatedAt(LocalDateTime.now());

        return cartRepository.save(cart);
    }

    public Cart clearCart(Long userId) {
        log.info("Clearing cart for user {}", userId);

        Cart cart = getOrCreateCart(userId);
        cart.getItems().clear();
        cart.setUpdatedAt(LocalDateTime.now());

        return cartRepository.save(cart);
    }

    public void deleteCart(Long userId) {
        log.info("Deleting cart for user {}", userId);
        cartRepository.deleteByUserId(userId);
    }

    public BigDecimal getCartTotal(Long userId) {
        Optional<Cart> cart = cartRepository.findByUserId(userId);

        if (cart.isEmpty() || cart.get().getItems().isEmpty()) {
            return BigDecimal.ZERO;
        }

        return cart.get().getItems().stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Integer getTotalItems(Long userId) {
        Optional<Cart> cart = cartRepository.findByUserId(userId);

        if (cart.isEmpty() || cart.get().getItems().isEmpty()) {
            return 0;
        }

        return cart.get().getItems().stream().mapToInt(CartItem::getQuantity).sum();
    }

    public boolean hasItems(Long userId) {
        Optional<Cart> cart = cartRepository.findByUserId(userId);
        return cart.isPresent() && !cart.get().getItems().isEmpty();
    }
}
