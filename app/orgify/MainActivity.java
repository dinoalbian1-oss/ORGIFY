
package com.example.orgify;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {

    EditText etUsername, etPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this,
                        "Username dan password wajib diisi",
                        Toast.LENGTH_SHORT).show();
            } else if (username.equals("admin")
                    && password.equals("12345")) {

                Toast.makeText(this,
                        "Login berhasil!",
                        Toast.LENGTH_SHORT).show();

                startActivity(new Intent(
                        MainActivity.this, DashboardActivity.class));

            } else {
                Toast.makeText(this,
                        "Username atau password salah",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
