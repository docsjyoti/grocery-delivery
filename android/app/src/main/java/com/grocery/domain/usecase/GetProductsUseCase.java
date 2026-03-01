package com.grocery.domain.usecase;

import androidx.lifecycle.LiveData;
import com.grocery.data.model.Product;
import com.grocery.data.repository.ProductRepository;
import java.util.List;
import javax.inject.Inject;

/** Pure domain logic for fetching/filtering products. */
public class GetProductsUseCase {

    private final ProductRepository repository;

    @Inject
    public GetProductsUseCase(ProductRepository repository) { this.repository = repository; }

    public LiveData<List<Product>> execute(String category) {
        return repository.getProducts(category);
    }

    public LiveData<List<Product>> search(String query) {
        return repository.searchProducts(query);
    }

    public LiveData<Product> getById(long id) {
        return repository.getProductById(id);
    }
}
