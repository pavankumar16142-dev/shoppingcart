package com.ecommerce.shoppingcart.service;

import com.ecommerce.shoppingcart.dto.CartSummary;
import com.ecommerce.shoppingcart.model.CartItem;
import com.ecommerce.shoppingcart.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class CartService {
    private final Map<Long, CartItem> cart = new HashMap<>();
    private final ProductService productService;

    public CartService(ProductService productService) {
        this.productService = productService;
    }

    public void addToCart(Long productId) {
        Product product = productService.getProduct(productId);

        if (product == null || product.getStock() <= 0)
            throw new RuntimeException("Product out of stock");

        cart.compute(productId, (id, item) -> {
            if (item == null) {
                product.reduceStock(1);
                return new CartItem(product, 1);
            }
            if (item.getQuantity() >= product.getStock() + item.getQuantity())
                throw new RuntimeException("Exceeds available stock");

            item.increment();
            product.reduceStock(1);
            return item;
        });
    }

    public void removeFromCart(Long productId) {
        CartItem item = cart.remove(productId);
        if (item != null) {
            item.getProduct().increaseStock(item.getQuantity());
        }
    }

    public void decreaseQuantity(Long productId) {
        CartItem item = cart.get(productId);
        if (item == null) return;

        item.decrement();
        item.getProduct().increaseStock(1);

        if (item.getQuantity() == 0)
            cart.remove(productId);
    }

    public CartSummary getSummary() {
        BigDecimal subtotal = cart.values().stream()
                .map(i -> i.getProduct().getPrice()
                        .multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal tax = subtotal.multiply(BigDecimal.valueOf(0.05));
        BigDecimal total = subtotal.add(tax);

        return new CartSummary(subtotal, tax, total, cart.values());
    }
}
