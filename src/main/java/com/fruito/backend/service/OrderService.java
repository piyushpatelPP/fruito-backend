package com.fruito.backend.service;

import com.fruito.backend.dto.order.AdminOrderResponse;
import com.fruito.backend.dto.order.OrderItemResponse;
import com.fruito.backend.dto.order.OrderResponse;
import com.fruito.backend.dto.product.ProductResponse;
import com.fruito.backend.model.*;
import com.fruito.backend.repository.OrderRepository;
import com.fruito.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepo;
    private final CartService cartService;
    private final UserRepository userRepo;

    public OrderService(OrderRepository orderRepo, CartService cartService ,  UserRepository userRepo) {
        this.orderRepo = orderRepo;
        this.cartService = cartService;
        this.userRepo = userRepo;
    }

    public OrderResponse placeOrderByEmail(String email) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartService.getOrCreateCart(user);

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = new Order(user);

        cart.getItems().forEach(ci ->
                order.getItems().add(
                        new OrderItem(order, ci.getProduct(), ci.getQuantity())
                )
        );

        Order saved = orderRepo.save(order);
        cartService.clearCart(cart);

        return toOrderResponse(saved);   // ✅ RETURN DTO
    }


    public List<Order> getUserOrders(User user) {
        return orderRepo.findByUser(user);
    }

    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    public Order updateStatus(Long id, OrderStatus status) {
        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return order;
    }
    private OrderResponse toOrderResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getStatus().name(),
                order.getItems().stream()
                        .map(item -> new OrderItemResponse(
                                item.getId(),
                                new ProductResponse(
                                        item.getProduct().getId(),
                                        item.getProduct().getName(),
                                        item.getProduct().getPrice(),
                                        item.getProduct().getDescription()
                                ),
                                item.getQuantity()
                        ))
                        .toList()
        );
    }
    private AdminOrderResponse mapToAdminResponse(Order order) {

        List<OrderItemResponse> items = order.getItems().stream()
                .map(item -> new OrderItemResponse(
                        item.getId(),
                        new ProductResponse(
                                item.getProduct().getId(),
                                item.getProduct().getName(),
                                item.getProduct().getPrice(),
                                item.getProduct().getDescription()
                        ),
                        item.getQuantity()
                ))
                .toList();

        return new AdminOrderResponse(
                order.getId(),
                order.getStatus().name(),
                order.getUser().getId(),
                order.getUser().getEmail(),
                items
        );
    }

    public List<OrderResponse> getUserOrderResponsesByEmail(String email) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderRepo.findByUser(user)
                .stream()
                .map(this::toOrderResponse)
                .toList();
    }
    public List<OrderResponse> getAllOrderResponses() {
        return orderRepo.findAll()
                .stream()
                .map(this::toOrderResponse)
                .toList();
    }
    public List<AdminOrderResponse> getAllOrdersForAdmin() {
        return orderRepo.findAll()
                .stream()
                .map(this::mapToAdminResponse)
                .toList();
    }



}
