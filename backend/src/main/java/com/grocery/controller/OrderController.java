package com.grocery.controller;

import com.grocery.dto.PlaceOrderRequest;
import com.grocery.model.Order;
import com.grocery.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Orders")
public class OrderController {

    private final OrderService orderService;
    public OrderController(OrderService os) { orderService = os; }

    @PostMapping
    @Operation(summary = "Place a new order")
    public ResponseEntity<Order> placeOrder(
            @AuthenticationPrincipal UserDetails principal,
            @Valid @RequestBody PlaceOrderRequest req) {
        // In production resolve customerId from principal
        Long customerId = 1L; // placeholder — use UserRepository lookup
        return ResponseEntity.ok(orderService.placeOrder(customerId, req, List.of()));
    }

    @GetMapping
    @Operation(summary = "Get current user's orders")
    public ResponseEntity<Page<Order>> getOrders(
            @AuthenticationPrincipal UserDetails principal,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Long customerId = 1L; // placeholder
        return ResponseEntity.ok(orderService.getCustomerOrders(customerId, page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order by ID")
    public ResponseEntity<Order> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getById(id));
    }

    @PutMapping("/{id}/cancel")
    @Operation(summary = "Cancel pending order")
    public ResponseEntity<Order> cancelOrder(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails principal) {
        Long customerId = 1L; // placeholder
        return ResponseEntity.ok(orderService.cancel(id, customerId));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update order status (admin/delivery)")
    public ResponseEntity<Order> updateStatus(
            @PathVariable Long id,
            @RequestParam Order.Status status) {
        return ResponseEntity.ok(orderService.updateStatus(id, status));
    }
}
