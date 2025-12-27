package com.example.projectkostin;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Button;
import android.widget.TextView;
import com.example.projectkostin.adapter.CartAdapter;
import com.example.projectkostin.database.DatabaseHelper;
import com.example.projectkostin.model.CartItem;
import java.util.List;
import android.widget.Toast;
import com.example.projectkostin.SessionManager;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView tvTotalPrice;
    private Button btnCheckout;
    private CartAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Корзина");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Привязка Views
        recyclerView = findViewById(R.id.recyclerViewCart);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        btnCheckout = findViewById(R.id.btnCheckout);

        loadCart();

        btnCheckout.setOnClickListener(v -> {
            SessionManager session = new SessionManager(CartActivity.this);
            if (session.isLoggedIn()) {
                startActivity(new Intent(this, CheckoutActivity.class));
            } else {
                startActivity(new Intent(this, LoginActivity.class));
            }
        });
    }

    private void loadCart() {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        List<CartItem> cartItems = dbHelper.getCartItems();

        double total = dbHelper.getTotalPrice();
        tvTotalPrice.setText("Итого: €" + String.format("%.0f", total));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CartAdapter(cartItems, () -> {
            loadCart(); // обновить список после удаления
        });
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}