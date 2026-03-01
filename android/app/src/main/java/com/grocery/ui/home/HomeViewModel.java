package com.grocery.ui.home;

import androidx.lifecycle.*;
import com.grocery.data.model.Product;
import com.grocery.domain.usecase.GetProductsUseCase;
import com.grocery.domain.usecase.ManageCartUseCase;
import java.util.List;
import javax.inject.Inject;
import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class HomeViewModel extends ViewModel {

    private final GetProductsUseCase getProductsUseCase;
    private final ManageCartUseCase  manageCartUseCase;

    private final MutableLiveData<String> selectedCategory = new MutableLiveData<>(null);

    @Inject
    public HomeViewModel(GetProductsUseCase getProductsUseCase, ManageCartUseCase manageCartUseCase) {
        this.getProductsUseCase = getProductsUseCase;
        this.manageCartUseCase  = manageCartUseCase;
    }

    public LiveData<List<Product>> getProducts() {
        return Transformations.switchMap(selectedCategory, getProductsUseCase::execute);
    }

    public LiveData<Integer> getCartItemCount() { return manageCartUseCase.getItemCount(); }

    public void setCategory(String category)    { selectedCategory.setValue(category); }
    public void addToCart(Product product)      { manageCartUseCase.addProduct(product); }

    public void searchProducts(String query, Observer<List<Product>> observer) {
        getProductsUseCase.search(query).observeForever(observer);
    }
}
