package com.fruito.backend.dto.order;

import java.util.List;

public class OrderResponse {

    private Long id;
    private String status;
    private List<OrderItemResponse> items;

    public OrderResponse(Long id, String status, List<OrderItemResponse> items) {
        this.id = id;
        this.status = status;
        this.items = items;
    }

    public Long getId() { return id; }
    public String getStatus() { return status; }
    public List<OrderItemResponse> getItems() { return items; }
}
