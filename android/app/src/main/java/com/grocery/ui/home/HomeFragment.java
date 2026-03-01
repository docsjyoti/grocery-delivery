package com.grocery.ui.home;

import android.os.Bundle;
import android.view.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.*;
import com.grocery.R;
import com.grocery.databinding.FragmentHomeBinding;
import com.grocery.ui.product.ProductAdapter;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private HomeViewModel       vm;
    private ProductAdapter      adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        vm = new ViewModelProvider(this).get(HomeViewModel.class);

        // RecyclerView setup
        adapter = new ProductAdapter(product -> {
            // Navigate to detail
            Bundle args = new Bundle();
            args.putLong("productId", product.getId());
            // findNavController().navigate(R.id.action_home_to_detail, args);
        }, vm::addToCart);

        binding.rvProducts.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvProducts.setAdapter(adapter);

        // SwipeRefresh
        binding.swipeRefresh.setOnRefreshListener(() -> {
            vm.refresh();
            binding.swipeRefresh.setRefreshing(false);
        });

        // Observe products
        vm.products.observe(getViewLifecycleOwner(), products -> {
            adapter.submitList(products);
            binding.emptyState.setVisibility(
                    products == null || products.isEmpty() ? View.VISIBLE : View.GONE);
        });

        // Category chips
        binding.chipAll.setOnClickListener(v -> vm.selectCategory(null));
        binding.chipFruits.setOnClickListener(v -> vm.selectCategory("Fruits"));
        binding.chipVeggies.setOnClickListener(v -> vm.selectCategory("Vegetables"));
        binding.chipDairy.setOnClickListener(v -> vm.selectCategory("Dairy"));
        binding.chipBakery.setOnClickListener(v -> vm.selectCategory("Bakery"));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
