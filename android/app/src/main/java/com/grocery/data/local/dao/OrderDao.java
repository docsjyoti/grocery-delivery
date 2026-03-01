package com.grocery.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.grocery.data.model.Order;
import java.util.List;

@Dao
public interface OrderDao {
    @Query("SELECT * FROM orders ORDER BY createdAt DESC")
    LiveData<List<Order>> getAllOrders();

    @Query("SELECT * FROM orders WHERE id = :id")
    LiveData<Order> getById(long id);

    @Query("SELECT * FROM orders WHERE status IN ('PENDING','CONFIRMED','PREPARING','OUT_FOR_DELIVERY') ORDER BY createdAt DESC")
    LiveData<List<Order>> getActiveOrders();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Order> orders);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Order order);

    @Query("UPDATE orders SET status = :status WHERE id = :orderId")
    void updateStatus(long orderId, String status);

    @Query("DELETE FROM orders")
    void deleteAll();
}
