package com.grocery.ui.home;

import android.view.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.*;
import com.bumptech.glide.Glide;
import com.grocery.app.databinding.ItemProductBinding;
import com.grocery.data.model.Product;
import java.util.List;

public class ProductAdapter extends ListAdapter<Product, ProductAdapter.ViewHolder> {

    public interface OnProductClickListener {
        void onProductClick(Product product);
        void onAddToCart(Product product);
    }

    private final OnProductClickListener listener;

    public ProductAdapter(OnProductClickListener listener) {
        super(new DiffUtil.ItemCallback<Product>() {
            @Override public boolean areItemsTheSame(@NonNull Product a, @NonNull Product b) { return a.getId().equals(b.getId()); }
            @Override public boolean areContentsTheSame(@NonNull Product a, @NonNull Product b) { return a.getId().equals(b.getId()) && a.getPrice().equals(b.getPrice()); }
        });
        this.listener = listener;
    }

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemProductBinding binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(getItem(position), listener);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemProductBinding binding;
        public ViewHolder(ItemProductBinding binding) { super(binding.getRoot()); this.binding = binding; }

        public void bind(Product product, OnProductClickListener listener) {
            binding.tvName.setText(product.getName());
            binding.tvPrice.setText(String.format("$%.2f / %s", product.getEffectivePrice(), product.getUnit()));
            binding.tvStore.setText(product.getStoreName());
            if (product.getDiscount() != null && product.getDiscount() > 0) {
                binding.tvDiscount.setVisibility(View.VISIBLE);
                binding.tvDiscount.setText(String.format("%.0f%% OFF", product.getDiscount()));
            } else {
                binding.tvDiscount.setVisibility(View.GONE);
            }
            Glide.with(binding.getRoot())
                .load(product.getImageUrl())
                .placeholder(com.grocery.app.R.drawable.placeholder_product)
                .into(binding.ivProduct);
            binding.getRoot().setOnClickListener(v -> listener.onProductClick(product));
            binding.btnAdd.setOnClickListener(v -> listener.onAddToCart(product));
        }
    }
}
