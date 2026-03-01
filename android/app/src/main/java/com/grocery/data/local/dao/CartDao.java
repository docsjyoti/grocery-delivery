package com.grocery.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.grocery.data.model.CartItem;
import java.util.List;

@Dao
public interface CartDao {
    @Query("SELECT * FROM cart_items")
    LiveData<List<CartItem>> getAllItems();

    @Query("SELECT * FROM cart_items WHERE productId = :productId LIMIT 1")
    CartItem getByProductId(long productId);

    @Query("SELECT SUM(productPrice * quantity) FROM cart_items")
    LiveData<Double> getTotalPrice();

    @Query("SELECT COUNT(*) FROM cart_items")
    LiveData<Integer> getItemCount();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(CartItem item);

    @Update
    void update(CartItem item);

    @Delete
    void delete(CartItem item);

    @Query("DELETE FROM cart_items")
    void clearCart();
}
