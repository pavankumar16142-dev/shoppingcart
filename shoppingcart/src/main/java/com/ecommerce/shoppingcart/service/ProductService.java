package com.ecommerce.shoppingcart.service;
import com.ecommerce.shoppingcart.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class ProductService {

    private final Map<Long, Product> products = new HashMap<>();

    public ProductService() {
        products.put(1L, new Product(1L, "Laptop", new BigDecimal("800"), 5));
        products.put(2L, new Product(2L, "Phone", new BigDecimal("500"), 10));
        products.put(3L, new Product(3L, "Headphones", new BigDecimal("100"), 15));
    }

    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public Product getProduct(Long id) {
        return products.get(id);
    }
}
