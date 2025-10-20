package com.challenge.backend.service;

import com.challenge.backend.model.Product;
import com.challenge.backend.model.User;
import com.challenge.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final UserService userService;


    public Product createProduct(Product product) {
        log.info("Creating new product: {}", product.getName());

        if (product.getUser() != null && product.getUser().getId() != null) {
            userService.getUserByIdOrThrow(product.getUser().getId());
        }

        return productRepository.save(product);
    }

    public Product createProductForUser(Long userId, Product product) {
        log.info("Creating product for user id: {}", userId);

        User user = userService.getUserByIdOrThrow(userId);
        product.setUser(user);

        return productRepository.save(product);
    }

    @Transactional(readOnly = true)
    public List<Product> getAllProducts() {
        log.info("Fetching all products");
        return productRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Product getProductByIdOrThrow(Long id) {
        return productRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Product not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Product> getProductsByUserId(Long userId) {
        log.info("Fetching products for user id: {}", userId);
        return productRepository.findByUserId(userId);
    }

    @Transactional(readOnly = true)
    public List<Product> getProductsByCategory(String category) {
        log.info("Fetching products in category: {}", category);
        return productRepository.findByCategory(category);
    }

    @Transactional(readOnly = true)
    public List<Product> searchProductsByName(String name) {
        log.info("Searching products with name containing: {}", name);
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    @Transactional(readOnly = true)
    public List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        log.info("Fetching products between {} and {}", minPrice, maxPrice);
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    public Product updateProduct(Long id, Product productDetails) {
        log.info("Updating product with id: {}", id);

        Product existingProduct = getProductByIdOrThrow(id);

        if (productDetails.getName() != null) {
            existingProduct.setName(productDetails.getName());
        }
        if (productDetails.getDescription() != null) {
            existingProduct.setDescription(productDetails.getDescription());
        }
        if (productDetails.getPrice() != null) {
            existingProduct.setPrice(productDetails.getPrice());
        }
        if (productDetails.getStock() != null) {
            existingProduct.setStock(productDetails.getStock());
        }
        if (productDetails.getCategory() != null) {
            existingProduct.setCategory(productDetails.getCategory());
        }
        if (productDetails.getImageUrl() != null) {
            existingProduct.setImageUrl(productDetails.getImageUrl());
        }
        if (productDetails.getUser() != null && productDetails.getUser().getId() != null) {
            User user = userService.getUserByIdOrThrow(productDetails.getUser().getId());
            existingProduct.setUser(user);
        }

        return productRepository.save(existingProduct);
    }

    public Product patchProduct(Long id, Product product) {
        log.info("Patching product with id: {}", id);
        return updateProduct(id, product);
    }

    public void deleteProduct(Long id) {
        log.info("Deleting product with id: {}", id);

        if (!productRepository.existsById(id)) {
            throw new IllegalArgumentException("Product not found with id: " + id);
        }

        productRepository.deleteById(id);
    }

    public void deleteProductsByUserId(Long userId) {
        log.info("Deleting all products for user id: {}", userId);

        List<Product> products = productRepository.findByUserId(userId);
        productRepository.deleteAll(products);
    }

    @Transactional(readOnly = true)
    public boolean existsById(Long id) {
        return productRepository.existsById(id);
    }

    @Transactional(readOnly = true)
    public long countProducts() {
        return productRepository.count();
    }

    @Transactional(readOnly = true)
    public long countProductsByUserId(Long userId) {
        return productRepository.countByUserId(userId);
    }
}
