package com.fruito.backend.controller.admin;

import com.fruito.backend.dto.order.AdminOrderResponse;
import com.fruito.backend.dto.order.OrderResponse;
import com.fruito.backend.model.Order;
import com.fruito.backend.model.OrderStatus;
import com.fruito.backend.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/orders")
public class AdminOrderController {

    private final OrderService orderService;

    public AdminOrderController(OrderService orderService) {
        this.orderService = orderService;
    }


    @GetMapping
    public List<AdminOrderResponse> getAllOrders() {
        return orderService.getAllOrdersForAdmin();
    }
    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id,
                              @RequestParam OrderStatus status) {
        return orderService.updateStatus(id, status);
    }
}
