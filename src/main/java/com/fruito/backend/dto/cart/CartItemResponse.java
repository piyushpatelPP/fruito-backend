package com.fruito.backend.dto.cart;

import com.fruito.backend.dto.product.ProductResponse;

public class CartItemResponse {

    private final Long id;
    private final ProductResponse product;
    private final int quantity;

    public CartItemResponse(Long id, ProductResponse product, int quantity) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public ProductResponse getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}
