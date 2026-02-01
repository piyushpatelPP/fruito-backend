package com.fruito.backend.dto.order;

import java.util.List;

public class AdminOrderResponse {

    private final Long orderId;
    private final String status;
    private final Long userId;
    private final String userEmail;
    private final List<OrderItemResponse> items;

    public AdminOrderResponse(
            Long orderId,
            String status,
            Long userId,
            String userEmail,
            List<OrderItemResponse> items
    ) {
        this.orderId = orderId;
        this.status = status;
        this.userId = userId;
        this.userEmail = userEmail;
        this.items = items;
    }

    public Long getOrderId() { return orderId; }
    public String getStatus() { return status; }
    public Long getUserId() { return userId; }
    public String getUserEmail() { return userEmail; }
    public List<OrderItemResponse> getItems() { return items; }
}
