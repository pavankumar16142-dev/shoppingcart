package com.ecommerce.shoppingcart.controller;

import com.ecommerce.shoppingcart.dto.CartSummary;
import com.ecommerce.shoppingcart.service.CartService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add/{id}")
    public void add(@PathVariable Long id) {
        cartService.addToCart(id);
    }

    @PostMapping("/remove/{id}")
    public void remove(@PathVariable Long id) {
        cartService.removeFromCart(id);
    }

    @PostMapping("/decrease/{id}")
    public void decrease(@PathVariable Long id) {
        cartService.decreaseQuantity(id);
    }

    @GetMapping("/summary")
    public CartSummary summary() {
        return cartService.getSummary();
    }
}
