package com.grocery.ui.product;

import android.view.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.*;
import com.bumptech.glide.Glide;
import com.grocery.R;
import com.grocery.data.model.Product;
import com.grocery.databinding.ItemProductBinding;
import java.util.List;

public class ProductAdapter extends ListAdapter<Product, ProductAdapter.ViewHolder> {

    public interface OnProductClick   { void onClick(Product p); }
    public interface OnAddToCart      { void onAdd(Product p); }

    private final OnProductClick clickListener;
    private final OnAddToCart    cartListener;

    public ProductAdapter(OnProductClick click, OnAddToCart cart) {
        super(DIFF_CALLBACK);
        this.clickListener = click;
        this.cartListener  = cart;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemProductBinding b = ItemProductBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(b);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemProductBinding b;

        ViewHolder(ItemProductBinding binding) {
            super(binding.getRoot());
            b = binding;
        }

        void bind(Product p) {
            b.tvName.setText(p.getName());
            b.tvUnit.setText(p.getUnit());

            if (p.getDiscountedPrice() != null) {
                b.tvPrice.setText(String.format("$%.2f", p.getDiscountedPrice()));
                b.tvOriginalPrice.setText(String.format("$%.2f", p.getPrice()));
                b.tvOriginalPrice.setVisibility(View.VISIBLE);
            } else {
                b.tvPrice.setText(String.format("$%.2f", p.getPrice()));
                b.tvOriginalPrice.setVisibility(View.GONE);
            }

            if (Boolean.TRUE.equals(p.getOrganic())) {
                b.badgeOrganic.setVisibility(View.VISIBLE);
            } else {
                b.badgeOrganic.setVisibility(View.GONE);
            }

            Glide.with(b.ivProduct.getContext())
                 .load(p.getImageUrl())
                 .placeholder(R.drawable.ic_product_placeholder)
                 .into(b.ivProduct);

            b.getRoot().setOnClickListener(v -> clickListener.onClick(p));
            b.btnAddToCart.setOnClickListener(v -> cartListener.onAdd(p));

            // Out of stock state
            boolean inStock = p.getStock() != null && p.getStock() > 0;
            b.btnAddToCart.setEnabled(inStock);
            b.tvOutOfStock.setVisibility(inStock ? View.GONE : View.VISIBLE);
        }
    }

    private static final DiffUtil.ItemCallback<Product> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<Product>() {
                @Override
                public boolean areItemsTheSame(@NonNull Product a, @NonNull Product b) {
                    return a.getId().equals(b.getId());
                }
                @Override
                public boolean areContentsTheSame(@NonNull Product a, @NonNull Product b) {
                    return a.getPrice().equals(b.getPrice())
                        && a.getStock().equals(b.getStock())
                        && a.getName().equals(b.getName());
                }
            };
}
