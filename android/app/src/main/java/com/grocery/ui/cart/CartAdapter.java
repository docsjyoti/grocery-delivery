package com.grocery.ui.cart;

import android.view.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.*;
import com.bumptech.glide.Glide;
import com.grocery.app.databinding.ItemCartBinding;
import com.grocery.data.model.CartItem;

public class CartAdapter extends ListAdapter<CartItem, CartAdapter.ViewHolder> {

    public interface ActionListener {
        void onIncrement(CartItem item);
        void onDecrement(CartItem item);
        void onRemove(CartItem item);
    }

    private final ActionListener listener;

    public CartAdapter(ActionListener... listeners) {
        super(new DiffUtil.ItemCallback<CartItem>() {
            @Override public boolean areItemsTheSame(@NonNull CartItem a, @NonNull CartItem b) { return a.getId().equals(b.getId()); }
            @Override public boolean areContentsTheSame(@NonNull CartItem a, @NonNull CartItem b) { return a.getQuantity().equals(b.getQuantity()); }
        });
        this.listener = new ActionListener() {
            public void onIncrement(CartItem i) { if(listeners.length > 0) listeners[0].onIncrement(i); }
            public void onDecrement(CartItem i) { if(listeners.length > 1) listeners[1].onDecrement(i); }
            public void onRemove(CartItem i)    { if(listeners.length > 2) listeners[2].onRemove(i); }
        };
    }

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(ItemCartBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) { h.bind(getItem(pos), listener); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemCartBinding binding;
        public ViewHolder(ItemCartBinding b) { super(b.getRoot()); binding = b; }
        public void bind(CartItem item, ActionListener l) {
            binding.tvName.setText(item.getProductName());
            binding.tvPrice.setText(String.format("$%.2f", item.getSubtotal()));
            binding.tvQty.setText(String.valueOf(item.getQuantity()));
            Glide.with(binding.getRoot()).load(item.getProductImageUrl())
                .placeholder(com.grocery.app.R.drawable.placeholder_product).into(binding.ivProduct);
            binding.btnIncrease.setOnClickListener(v -> l.onIncrement(item));
            binding.btnDecrease.setOnClickListener(v -> l.onDecrement(item));
            binding.btnRemove.setOnClickListener(v  -> l.onRemove(item));
        }
    }
}
