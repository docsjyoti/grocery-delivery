package com.grocery.domain.usecase;

import androidx.lifecycle.LiveData;
import com.grocery.data.model.CartItem;
import com.grocery.data.model.Product;
import com.grocery.data.repository.CartRepository;
import java.util.List;
import javax.inject.Inject;

/** All cart operations in one use case. */
public class ManageCartUseCase {

    private final CartRepository repository;

    @Inject
    public ManageCartUseCase(CartRepository repository) { this.repository = repository; }

    public LiveData<List<CartItem>> getCartItems()  { return repository.getCartItems(); }
    public LiveData<Double>         getTotalPrice() { return repository.getTotalPrice(); }
    public LiveData<Integer>        getItemCount()  { return repository.getItemCount(); }

    public void addProduct(Product product)                        { repository.addProduct(product); }
    public void updateQuantity(CartItem item, int qty)             { repository.updateQuantity(item, qty); }
    public void removeItem(CartItem item)                          { repository.removeItem(item); }
    public void clearCart()                                        { repository.clearCart(); }
}
