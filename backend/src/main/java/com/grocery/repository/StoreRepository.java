package com.grocery.repository;
import com.grocery.model.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface StoreRepository extends JpaRepository<Store, Long> {
    List<Store> findByActiveTrue();
    List<Store> findByOwner_Id(Long ownerId);
}
