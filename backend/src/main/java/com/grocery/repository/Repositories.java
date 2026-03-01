package com.grocery.repository;

import com.grocery.model.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

// ── User ──────────────────────────────────────────────────────────────────────
interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}

// ── Product ───────────────────────────────────────────────────────────────────
interface ProductRepository extends JpaRepository<Product, Long> {

    Page<Product> findByCategory(String category, Pageable pageable);

    Page<Product> findByStore_Id(Long storeId, Pageable pageable);

    @Query("SELECT p FROM Product p WHERE " +
           "LOWER(p.name) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
           "LOWER(p.category) LIKE LOWER(CONCAT('%', :q, '%'))")
    Page<Product> search(@Param("q") String query, Pageable pageable);

    @Query("SELECT p FROM Product p WHERE p.status = 'ACTIVE' ORDER BY p.rating DESC")
    List<Product> findFeatured(Pageable pageable);

    List<Product> findByCategoryAndStatus(String category, Product.Status status);
}

// ── Order ─────────────────────────────────────────────────────────────────────
interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser_IdOrderByCreatedAtDesc(Long userId);
    List<Order> findByStatusOrderByCreatedAtDesc(Order.Status status);
    List<Order> findByStore_IdAndStatusOrderByCreatedAtDesc(Long storeId, Order.Status status);
}

// ── Store ─────────────────────────────────────────────────────────────────────
interface StoreRepository extends JpaRepository<Store, Long> {
    List<Store> findByIsActiveTrue();

    @Query("SELECT s FROM Store s WHERE s.isActive = true AND " +
           "(6371 * acos(cos(radians(:lat)) * cos(radians(s.latitude)) * " +
           "cos(radians(s.longitude) - radians(:lng)) + " +
           "sin(radians(:lat)) * sin(radians(s.latitude)))) < :radiusKm")
    List<Store> findNearby(@Param("lat") double lat, @Param("lng") double lng,
                           @Param("radiusKm") double radiusKm);
}

// ── Address ───────────────────────────────────────────────────────────────────
interface AddressRepository extends JpaRepository<Address, Long> {
    List<Address> findByUser_Id(Long userId);
    Optional<Address> findByUser_IdAndIsDefaultTrue(Long userId);
}
