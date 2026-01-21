package com.ecommerce.shoppingcart.dto;

import com.ecommerce.shoppingcart.model.CartItem;

import java.math.BigDecimal;
import java.util.Collection;
public class CartSummary {
    private BigDecimal subtotal;
    private BigDecimal tax;
    private BigDecimal total;
    private Collection<CartItem> items;

    public CartSummary(BigDecimal subtotal, BigDecimal tax, BigDecimal total, Collection<CartItem> items) {
        this.subtotal = subtotal;
        this.tax = tax;
        this.total = total;
        this.items = items;
    }

    public BigDecimal getSubtotal() { return subtotal; }
    public BigDecimal getTax() { return tax; }
    public BigDecimal getTotal() { return total; }
    public Collection<CartItem> getItems() { return items; }
}
