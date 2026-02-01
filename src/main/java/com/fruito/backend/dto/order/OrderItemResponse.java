package com.fruito.backend.dto.order;

import com.fruito.backend.dto.product.ProductResponse;

public class OrderItemResponse {

    private Long id;
    private ProductResponse product;
    private int quantity;

    public OrderItemResponse(Long id, ProductResponse product, int quantity) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
    }

    public Long getId() { return id; }
    public ProductResponse getProduct() { return product; }
    public int getQuantity() { return quantity; }
}
