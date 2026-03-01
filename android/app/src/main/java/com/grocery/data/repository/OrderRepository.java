package com.grocery.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.grocery.data.local.dao.OrderDao;
import com.grocery.data.model.Order;
import com.grocery.data.remote.api.GroceryApiService;
import com.grocery.data.remote.dto.PlaceOrderRequest;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;

@Singleton
public class OrderRepository {

    private final OrderDao         orderDao;
    private final GroceryApiService apiService;

    @Inject
    public OrderRepository(OrderDao orderDao, GroceryApiService apiService) {
        this.orderDao   = orderDao;
        this.apiService = apiService;
    }

    public LiveData<List<Order>> getOrders(String token) {
        refreshOrders(token);
        return orderDao.getAllOrders();
    }

    public LiveData<List<Order>> getActiveOrders() { return orderDao.getActiveOrders(); }

    public MutableLiveData<Order> placeOrder(String token, PlaceOrderRequest request) {
        MutableLiveData<Order> result = new MutableLiveData<>();
        apiService.placeOrder("Bearer " + token, request)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                order -> { orderDao.insert(order); result.setValue(order); },
                error -> result.setValue(null)
            );
        return result;
    }

    private void refreshOrders(String token) {
        apiService.getOrders("Bearer " + token)
            .subscribeOn(Schedulers.io())
            .subscribe(
                orders -> orderDao.insertAll(orders),
                error  -> {}
            );
    }
}
