package com.grocery.domain.usecase;

import androidx.lifecycle.MutableLiveData;
import com.grocery.data.model.Order;
import com.grocery.data.remote.dto.PlaceOrderRequest;
import com.grocery.data.repository.CartRepository;
import com.grocery.data.repository.OrderRepository;
import javax.inject.Inject;

public class PlaceOrderUseCase {

    private final OrderRepository orderRepository;
    private final CartRepository  cartRepository;

    @Inject
    public PlaceOrderUseCase(OrderRepository orderRepository, CartRepository cartRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository  = cartRepository;
    }

    public MutableLiveData<Order> execute(String token, PlaceOrderRequest request) {
        MutableLiveData<Order> result = orderRepository.placeOrder(token, request);
        // Clear cart after successful order in observer (done in ViewModel)
        return result;
    }
}
