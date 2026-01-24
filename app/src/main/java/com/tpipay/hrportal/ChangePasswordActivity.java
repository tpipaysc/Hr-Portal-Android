package com.tpipay.hrportal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class ChangePasswordActivity extends AppCompatActivity {

    private EditText etCurrent, etNew, etConfirm;
    private String token;
    private ChangePasswordViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_changepassword);

        SharedPreferences prefs = getSharedPreferences("APP_PREF", MODE_PRIVATE);
        token = prefs.getString("token", "");

        etCurrent = findViewById(R.id.etCurrentPassword);
        etNew = findViewById(R.id.etNewPassword);
        etConfirm = findViewById(R.id.etConfirmPassword);

        viewModel = new ViewModelProvider(this)
                .get(ChangePasswordViewModel.class);

        findViewById(R.id.btnUpdatePassword).setOnClickListener(v -> {
            validateAndSubmit();
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    private void validateAndSubmit() {

        String current = etCurrent.getText().toString().trim();
        String newPass = etNew.getText().toString().trim();
        String confirm = etConfirm.getText().toString().trim();

        if (current.isEmpty() || newPass.isEmpty() || confirm.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!newPass.equals(confirm)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        ChangePasswordRequest request =
                new ChangePasswordRequest(current, newPass, confirm);

        viewModel.changePassword(token, request)
                .observe(this, response -> {

                    if (response == null) {
                        Toast.makeText(this,
                                "Something went wrong",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Toast.makeText(this,
                            response.getMessage(),
                            Toast.LENGTH_LONG).show();

                    if (response.isStatus()) {
                        finish(); // go back on success
                    }
                });
    }
}

//
//public class ChangePasswordActivity extends AppCompatActivity {
//
//    private String token;
//    private EditText etCurrent, etNew, etConfirm;
//    private ImageView btnBack;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_changepassword);
//
//        SharedPreferences prefs = getSharedPreferences("APP_PREF", MODE_PRIVATE);
//        token = prefs.getString("token", "");
//
//        // Initialize views
//        etCurrent = findViewById(R.id.etCurrentPassword);
//        etNew = findViewById(R.id.etNewPassword);
//        etConfirm = findViewById(R.id.etConfirmPassword);
//        btnBack = findViewById(R.id.btnBack);
//
//        btnBack.setOnClickListener(v -> {
//            Intent intent = new Intent(
//                    ChangePasswordActivity.this,
//                    MyProfilePageActivity.class
//            );
//            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
//            startActivity(intent);
//            finish();
//        });
//
//
//        findViewById(R.id.btnUpdatePassword).setOnClickListener(v -> {
//            validateAndSubmit();
//        });
//    }
//
//    private void validateAndSubmit() {
//        String newPass = etNew.getText().toString();
//        String confirmPass = etConfirm.getText().toString();
//
//        if (newPass.isEmpty() || confirmPass.isEmpty()) {
//            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        if (!newPass.equals(confirmPass)) {
//            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        // Logic for API call goes here
//    }
//}