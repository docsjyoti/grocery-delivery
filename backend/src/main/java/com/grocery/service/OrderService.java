package com.grocery.service;

import com.grocery.dto.PlaceOrderRequest;
import com.grocery.model.*;
import com.grocery.repository.*;
import org.springframework.data.domain.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository  orderRepository;
    private final UserRepository   userRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository or, UserRepository ur, ProductRepository pr) {
        orderRepository = or; userRepository = ur; productRepository = pr;
    }

    @Transactional
    public Order placeOrder(Long customerId, PlaceOrderRequest req, List<CartItemDto> items) {
        User customer = userRepository.findById(customerId)
            .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setCustomer(customer);
        order.setDeliveryAddress(req.getDeliveryAddress());
        order.setDeliveryLatitude(req.getDeliveryLatitude());
        order.setDeliveryLongitude(req.getDeliveryLongitude());
        order.setPaymentMethod(req.getPaymentMethod());
        order.setNotes(req.getNotes());
        order.setStatus(Order.Status.PENDING);
        order.setPaymentStatus(Order.PaymentStatus.PENDING);

        double total = 0;
        for (CartItemDto ci : items) {
            Product product = productRepository.findById(ci.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
            if (product.getStock() < ci.getQuantity())
                throw new RuntimeException("Insufficient stock for: " + product.getName());

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(ci.getQuantity());
            double unitPrice = product.getPrice() * (1 - (product.getDiscount() / 100));
            item.setUnitPrice(unitPrice);
            item.setSubtotal(unitPrice * ci.getQuantity());
            total += item.getSubtotal();

            product.setStock(product.getStock() - ci.getQuantity());
            productRepository.save(product);
        }
        order.setTotalAmount(total);
        return orderRepository.save(order);
    }

    public Page<Order> getCustomerOrders(Long customerId, int page, int size) {
        return orderRepository.findByCustomer_IdOrderByCreatedAtDesc(customerId, PageRequest.of(page, size));
    }

    public Order getById(Long id) {
        return orderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found: " + id));
    }

    @Transactional
    public Order updateStatus(Long orderId, Order.Status status) {
        Order order = getById(orderId);
        order.setStatus(status);
        return orderRepository.save(order);
    }

    @Transactional
    public Order cancel(Long orderId, Long customerId) {
        Order order = getById(orderId);
        if (!order.getCustomer().getId().equals(customerId))
            throw new AccessDeniedException("Not your order");
        if (order.getStatus() != Order.Status.PENDING)
            throw new RuntimeException("Cannot cancel order in status: " + order.getStatus());
        order.setStatus(Order.Status.CANCELLED);
        return orderRepository.save(order);
    }

    // Inner class to avoid circular dependency with DTO package
    public static class CartItemDto {
        private Long productId; private Integer quantity;
        public Long getProductId() { return productId; } public void setProductId(Long p) { productId = p; }
        public Integer getQuantity() { return quantity; } public void setQuantity(Integer q) { quantity = q; }
    }
}
