package com.grocery.repository;
import com.grocery.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface OrderRepository extends JpaRepository<Order, Long> {
    Page<Order> findByCustomer_IdOrderByCreatedAtDesc(Long customerId, Pageable pageable);
    Page<Order> findByDeliveryPerson_IdOrderByCreatedAtDesc(Long deliveryPersonId, Pageable pageable);
    List<Order> findByStatus(Order.Status status);
}
