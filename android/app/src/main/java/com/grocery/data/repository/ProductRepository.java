package com.grocery.data.repository;

import androidx.lifecycle.LiveData;
import com.grocery.data.local.dao.ProductDao;
import com.grocery.data.model.Product;
import com.grocery.data.remote.api.GroceryApiService;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;

/** Single source of truth for products — Room for offline, Retrofit for sync. */
@Singleton
public class ProductRepository {

    private final ProductDao       productDao;
    private final GroceryApiService apiService;

    @Inject
    public ProductRepository(ProductDao productDao, GroceryApiService apiService) {
        this.productDao  = productDao;
        this.apiService  = apiService;
    }

    /** Returns cached data immediately and kicks off a background refresh. */
    public LiveData<List<Product>> getProducts(String category) {
        refreshProducts(category);
        return category == null
            ? productDao.getAllProducts()
            : productDao.getByCategory(category);
    }

    public LiveData<Product> getProductById(long id) {
        return productDao.getById(id);
    }

    public LiveData<List<Product>> searchProducts(String query) {
        return productDao.search(query);
    }

    public void refreshProducts(String category) {
        apiService.getProducts(category, 0, 100)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                products -> Schedulers.io().scheduleDirect(() -> productDao.insertAll(products)),
                error    -> { /* Log or surface via error LiveData */ }
            );
    }
}
