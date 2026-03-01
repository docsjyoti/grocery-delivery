package com.grocery.data.repository;

import androidx.lifecycle.LiveData;
import com.grocery.data.local.dao.CartDao;
import com.grocery.data.model.CartItem;
import com.grocery.data.model.Product;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import io.reactivex.rxjava3.schedulers.Schedulers;

/** Manages local cart state using Room. Syncs to server on checkout. */
@Singleton
public class CartRepository {

    private final CartDao cartDao;

    @Inject
    public CartRepository(CartDao cartDao) { this.cartDao = cartDao; }

    public LiveData<List<CartItem>> getCartItems()   { return cartDao.getAllItems(); }
    public LiveData<Double>         getTotalPrice()  { return cartDao.getTotalPrice(); }
    public LiveData<Integer>        getItemCount()   { return cartDao.getItemCount(); }

    public void addProduct(Product product) {
        Schedulers.io().scheduleDirect(() -> {
            CartItem existing = cartDao.getByProductId(product.getId());
            if (existing != null) {
                existing.setQuantity(existing.getQuantity() + 1);
                cartDao.update(existing);
            } else {
                CartItem item = new CartItem();
                item.setProductId(product.getId());
                item.setProductName(product.getName());
                item.setProductImageUrl(product.getImageUrl());
                item.setProductPrice(product.getEffectivePrice());
                item.setQuantity(1);
                cartDao.insert(item);
            }
        });
    }

    public void updateQuantity(CartItem item, int newQty) {
        Schedulers.io().scheduleDirect(() -> {
            if (newQty <= 0) { cartDao.delete(item); }
            else { item.setQuantity(newQty); cartDao.update(item); }
        });
    }

    public void removeItem(CartItem item) {
        Schedulers.io().scheduleDirect(() -> cartDao.delete(item));
    }

    public void clearCart() {
        Schedulers.io().scheduleDirect(cartDao::clearCart);
    }
}
