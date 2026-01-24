package com.tpipay.hrportal;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private EditText etPhone, etPassword;
    private TextView btnLogin;
    private TextView crossIcon;
    private LoginViewModel loginViewModel;
    private CheckBox cbRememberMe;
    private boolean isPasswordVisible = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ AUTO LOGIN CHECK
        String token = getSharedPreferences("APP_PREF", MODE_PRIVATE)
                .getString("token", null);

        if (token != null && !token.isEmpty()) {
            // User already logged in
            startActivity(new Intent(MainActivity.this, HomeActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_main);

        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        crossIcon = findViewById(R.id.cross_icon);
        cbRememberMe = findViewById(R.id.cbRememberMe);


        crossIcon.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SplashActivity.class));
            finish(); // optional – back press disable karne ke liye
        });


        loginViewModel = new ViewModelProvider(this).get(LoginViewModel.class);

        etPassword.setOnTouchListener((v, event) -> {
            final int DRAWABLE_RIGHT = 2;

            if (event.getAction() == android.view.MotionEvent.ACTION_UP) {
                if (event.getRawX() >= (etPassword.getRight()
                        - etPassword.getCompoundDrawables()[DRAWABLE_RIGHT].getBounds().width())) {

                    if (isPasswordVisible) {
                        // Hide password
                        etPassword.setInputType(
                                android.text.InputType.TYPE_CLASS_TEXT |
                                        android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
                        );
                        etPassword.setCompoundDrawablesWithIntrinsicBounds(
                                R.drawable.password_icon, 0, R.drawable.ice_icon, 0
                        );
                    } else {
                        // Show password
                        etPassword.setInputType(
                                android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                        );
                        etPassword.setCompoundDrawablesWithIntrinsicBounds(
                                R.drawable.password_icon, 0, R.drawable.ic_eye_on, 0
                        );
                    }

                    etPassword.setSelection(etPassword.getText().length());
                    isPasswordVisible = !isPasswordVisible;
                    return true;
                }
            }
            return false;
        });


        btnLogin.setOnClickListener(v -> {

            String email = etPhone.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Enter email & password", Toast.LENGTH_SHORT).show();
                return;
            }

            loginViewModel.login(email, password).observe(this, response -> {

                if (response != null && response.isStatus()) {

                    // Save token
                    getSharedPreferences("APP_PREF", MODE_PRIVATE)
                            .edit()
                            .putString("token", response.getToken())
                            .putString("name", response.getUser().getName())
                            .putString("email", response.getUser().getEmail())
                            .putString("role", response.getUser().getRole())
                            .apply();

                    Toast.makeText(this, response.getMessage(), Toast.LENGTH_SHORT).show();

                    startActivity(new Intent(MainActivity.this, HomeActivity.class));
                    finish();

                } else {
                    Toast.makeText(this, "Login failed", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}


