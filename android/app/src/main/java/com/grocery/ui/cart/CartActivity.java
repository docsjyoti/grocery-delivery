package com.grocery.ui.cart;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.grocery.app.databinding.ActivityCartBinding;
import com.grocery.ui.checkout.CheckoutActivity;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CartActivity extends AppCompatActivity {

    private ActivityCartBinding binding;
    private CartViewModel       viewModel;
    private CartAdapter         adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding   = ActivityCartBinding.inflate(getLayoutInflater());
        viewModel = new ViewModelProvider(this).get(CartViewModel.class);
        setContentView(binding.getRoot());

        adapter = new CartAdapter(
            item -> viewModel.increment(item),
            item -> viewModel.decrement(item),
            item -> viewModel.remove(item)
        );

        binding.rvCartItems.setLayoutManager(new LinearLayoutManager(this));
        binding.rvCartItems.setAdapter(adapter);

        viewModel.getCartItems().observe(this, items -> {
            adapter.submitList(items);
            binding.emptyView.setVisibility(items.isEmpty() ? View.VISIBLE : View.GONE);
            binding.checkoutGroup.setVisibility(items.isEmpty() ? View.GONE : View.VISIBLE);
        });

        viewModel.getTotalPrice().observe(this, total ->
            binding.tvTotal.setText(String.format("Total: $%.2f", total != null ? total : 0.0)));

        binding.btnCheckout.setOnClickListener(v ->
            startActivity(new Intent(this, CheckoutActivity.class)));

        binding.toolbar.setNavigationOnClickListener(v -> finish());
    }
}
