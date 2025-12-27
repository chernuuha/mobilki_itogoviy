package com.example.projectkostin;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.projectkostin.database.DatabaseHelper;
import android.content.Context;
import android.util.Log;
import java.io.FileOutputStream;

public class RegisterActivity extends AppCompatActivity {

    private EditText etEmail, etPhone, etPassword, etConfirmPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> register());
    }

    private void register() {
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(phone) ||
                TextUtils.isEmpty(password) || TextUtils.isEmpty(confirmPassword)) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Пароли не совпадают", Toast.LENGTH_SHORT).show();
            return;
        }

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        if (dbHelper.registerUser(email, phone, password)) {
            // ✅ Успешная регистрация → дублируем в файл
            backupUserToFile(email, phone);

            Toast.makeText(this, "Регистрация успешна", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Email или телефон уже зарегистрированы", Toast.LENGTH_SHORT).show();
        }
    }

    // Метод дублирования пользователя в файл
    private void backupUserToFile(String email, String phone) {
        try {
            // Формируем JSON-строку
            String timestamp = String.valueOf(System.currentTimeMillis());
            String jsonLine = String.format(
                    "{\"email\":\"%s\",\"phone\":\"%s\",\"timestamp\":%s}\n",
                    escapeJson(email), escapeJson(phone), timestamp
            );

            // Записываем в файл (режим ДОБАВЛЕНИЯ)
            FileOutputStream fos = openFileOutput("users_backup.json", Context.MODE_APPEND);
            fos.write(jsonLine.getBytes());
            fos.close();

        } catch (Exception e) {
            // Логируем ошибку (но не мешаем работе приложения)
            Log.e("Backup", "Ошибка записи в файл", e);
        }
    }

    // Экранирование специальных символов для JSON
    private String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

}