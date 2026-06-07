package com.example.smartfit;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        DatabaseHelper db = new DatabaseHelper(this);

        EditText etUser = findViewById(R.id.etUserReg);
        EditText etPass = findViewById(R.id.etPassReg);

        findViewById(R.id.btnRegister).setOnClickListener(v -> {
            String user = etUser.getText().toString().trim();
            String pass = etPass.getText().toString();

            if (TextUtils.isEmpty(user) || TextUtils.isEmpty(pass)) {
                Toast.makeText(this, "Введите логин и пароль", Toast.LENGTH_SHORT).show();
                return;
            }
            if (user.length() < 3) {
                Toast.makeText(this, "Логин должен быть не менее 3 символов", Toast.LENGTH_SHORT).show();
                return;
            }
            if (pass.length() < 6) {
                Toast.makeText(this, "Пароль должен быть не менее 6 символов", Toast.LENGTH_SHORT).show();
                return;
            }

            if (db.register(user, pass)) {
                Toast.makeText(this, "Регистрация прошла успешно!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Пользователь с таким логином уже существует", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
