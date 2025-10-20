package com.challenge.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {

    private Long productId;

    private String productName;

    private Integer quantity;

    private BigDecimal price;

    private String imageUrl;

    private LocalDateTime addedAt;
}
