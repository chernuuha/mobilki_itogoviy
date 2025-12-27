package com.example.projectkostin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.projectkostin.adapter.ProductAdapter;
import com.example.projectkostin.database.DatabaseHelper;
import com.example.projectkostin.model.CartItem;
import com.example.projectkostin.model.Product;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.List;

public class MainActivity extends AppCompatActivity implements ProductAdapter.OnProductClickListener {

    private RecyclerView recyclerView;
    private ProductAdapter adapter;
    private List<Product> productList;
    private SessionManager sessionManager;

    private static final int REQUEST_DETAIL = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация после setContentView
        sessionManager = new SessionManager(this);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        recyclerView = findViewById(R.id.recyclerViewProducts);
        loadProductsFromDatabase();
        setupRecyclerView();

        // Обновляем кнопку авторизации (важно: после setContentView!)
        updateAuthButton();
        setupCartButton();
    }

    // ... остальные методы без изменений ...

    private void loadProductsFromDatabase() {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        productList = dbHelper.getAllProducts();
    }

    private void setupRecyclerView() {
        int spanCount = getResources().getInteger(R.integer.grid_columns);
        recyclerView.setLayoutManager(new GridLayoutManager(this, spanCount));
        adapter = new ProductAdapter(productList, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onProductClick(Product product) {
        Intent intent = new Intent(this, ProductDetailActivity.class);
        intent.putExtra("PRODUCT_ID", product.getId());
        startActivityForResult(intent, REQUEST_DETAIL);
    }

    private void setupCartButton() {
        ExtendedFloatingActionButton fabCart = findViewById(R.id.fabCart);
        TextView tvCartBadge = findViewById(R.id.tvCartBadge);

        updateCartButton();

        fabCart.setOnClickListener(v -> {
            startActivity(new Intent(this, CartActivity.class));
        });
    }

    private void updateCartButton() {
        ExtendedFloatingActionButton fabCart = findViewById(R.id.fabCart);
        TextView tvCartBadge = findViewById(R.id.tvCartBadge);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        int totalItems = 0;
        for (CartItem item : dbHelper.getCartItems()) {
            totalItems += item.getQuantity();
        }

        if (totalItems > 0) {
            tvCartBadge.setText(String.valueOf(totalItems));
            tvCartBadge.setVisibility(View.VISIBLE);
            fabCart.setVisibility(View.VISIBLE);
        } else {
            tvCartBadge.setVisibility(View.GONE);
            fabCart.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_DETAIL && resultCode == RESULT_OK) {
            updateCartButton();
        }
    }

    private void updateAuthButton() {
        TextView btnAuth = findViewById(R.id.btnAuth);
        if (sessionManager.isLoggedIn()) {
            btnAuth.setText("Профиль");
            btnAuth.setOnClickListener(v -> {
                startActivity(new Intent(this, ProfileActivity.class));
            });
        } else {
            btnAuth.setText("Войти");
            btnAuth.setOnClickListener(v -> {
                startActivity(new Intent(this, LoginActivity.class));
            });
        }
    }

    // Обновляем кнопку при каждом возврате на экран
    @Override
    protected void onResume() {
        super.onResume();
        updateAuthButton();
        updateCartButton(); // на случай, если изменили корзину
    }
}