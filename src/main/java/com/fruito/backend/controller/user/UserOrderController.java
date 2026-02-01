package com.fruito.backend.controller.user;

import com.fruito.backend.dto.order.OrderResponse;
import com.fruito.backend.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/orders")
public class UserOrderController {

    private final OrderService orderService;

    public UserOrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @GetMapping
    public List<OrderResponse> myOrders(Authentication auth) {
        return orderService.getUserOrderResponsesByEmail(auth.getName());
    }
    @PostMapping
    public OrderResponse place(@AuthenticationPrincipal String email) {
        return orderService.placeOrderByEmail(email);
    }
}
