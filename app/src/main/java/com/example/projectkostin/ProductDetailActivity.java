package com.example.projectkostin;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.projectkostin.database.DatabaseHelper;
import com.example.projectkostin.model.Product;

public class ProductDetailActivity extends AppCompatActivity {

    private ImageView ivProductImage;
    private TextView tvProductName, tvProductBrand, tvProductPrice, tvProductDescription;
    private Product product;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Товар");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Привязка Views
        ivProductImage = findViewById(R.id.ivProductImage);
        tvProductName = findViewById(R.id.tvProductName);
        tvProductBrand = findViewById(R.id.tvProductBrand);
        tvProductPrice = findViewById(R.id.tvProductPrice);
        tvProductDescription = findViewById(R.id.tvProductDescription);

        // Получаем ID продукта из Intent
        int productId = getIntent().getIntExtra("PRODUCT_ID", -1);

        // Загружаем товар из БД
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        product = dbHelper.getProductById(productId);

        if (product != null) {
            // Загрузка изображения
            String imageName = product.getImageResName();
            int resId = getResources().getIdentifier(imageName, "drawable", getPackageName());
            ivProductImage.setImageResource(resId != 0 ? resId : R.drawable.ic_launcher_foreground);

            tvProductName.setText(product.getName());
            tvProductBrand.setText(product.getBrand());
            tvProductPrice.setText("€" + String.format("%.0f", product.getPrice()));
            tvProductDescription.setText(product.getDescription());
        }

        // Обработка кнопки "Добавить в корзину"
        Button btnAddToCart = findViewById(R.id.btnAddToCart);
        btnAddToCart.setOnClickListener(v -> {
            if (product != null) {
                dbHelper.addToCart(product.getId(), 1);
                Toast.makeText(ProductDetailActivity.this, "Товар добавлен в корзину", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}