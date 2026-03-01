package com.grocery.ui.cart;

import androidx.lifecycle.*;
import com.grocery.data.model.CartItem;
import com.grocery.domain.usecase.ManageCartUseCase;
import java.util.List;
import javax.inject.Inject;
import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class CartViewModel extends ViewModel {

    private final ManageCartUseCase manageCartUseCase;

    @Inject
    public CartViewModel(ManageCartUseCase manageCartUseCase) {
        this.manageCartUseCase = manageCartUseCase;
    }

    public LiveData<List<CartItem>> getCartItems() { return manageCartUseCase.getCartItems(); }
    public LiveData<Double> getTotalPrice()        { return manageCartUseCase.getTotalPrice(); }
    public LiveData<Integer> getItemCount()        { return manageCartUseCase.getItemCount(); }

    public void increment(CartItem item)  { manageCartUseCase.updateQuantity(item, item.getQuantity() + 1); }
    public void decrement(CartItem item)  { manageCartUseCase.updateQuantity(item, item.getQuantity() - 1); }
    public void remove(CartItem item)     { manageCartUseCase.removeItem(item); }
    public void clearCart()               { manageCartUseCase.clearCart(); }
}
