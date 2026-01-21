package com.ecommerce.shoppingcart.controller;
import com.ecommerce.shoppingcart.model.Product;
import com.ecommerce.shoppingcart.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public Collection<Product> listProducts() {
        return productService.getAllProducts();
    }
}
