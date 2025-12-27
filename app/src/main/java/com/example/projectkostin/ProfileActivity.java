package com.example.projectkostin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.projectkostin.database.DatabaseHelper;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvEmail, tvPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Профиль");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvEmail = findViewById(R.id.tvEmail);
        tvPhone = findViewById(R.id.tvPhone);
        Button btnLogout = findViewById(R.id.btnLogout);

        // Загрузка данных
        SessionManager session = new SessionManager(this);
        String login = session.getLogin();
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        String[] userInfo = dbHelper.getUserInfo(login);

        if (userInfo != null) {
            tvEmail.setText("Email: " + userInfo[0]);
            tvPhone.setText("Телефон: " + userInfo[1]);
        }

        // Обработка выхода
        btnLogout.setOnClickListener(v -> {
            session.logout();
            Toast.makeText(this, "Вы вышли из аккаунта", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}