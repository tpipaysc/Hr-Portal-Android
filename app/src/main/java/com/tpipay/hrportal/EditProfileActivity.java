package com.tpipay.hrportal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class EditProfileActivity extends AppCompatActivity {

    private EditText etName, etEmail, etMobile,
            etDesignation, etDob, etPAddress, etCAddress;
    private EditText txtCurrentPass, txtNewPass, txtConfirmPass;
    private TextView btnSaveProfile;
    private ImageView btnBack;


    private ProfileViewModel viewModel;

    private String token;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editprofile);

        initViews();

        viewModel = new ViewModelProvider(this)
                .get(ProfileViewModel.class);

        SharedPreferences prefs =
                getSharedPreferences("APP_PREF", MODE_PRIVATE);

        token = prefs.getString("token", "");

        if (!token.isEmpty()) {
            fetchProfile(token);
        }

    }

    private void initViews() {
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etMobile = findViewById(R.id.etMobile);
        etDesignation = findViewById(R.id.etDesignation);
        etDob = findViewById(R.id.etDob);
        etPAddress = findViewById(R.id.etPAddress);
        etCAddress = findViewById(R.id.etCAddress);
        txtCurrentPass = findViewById(R.id.txtcurrentpass);
        txtNewPass = findViewById(R.id.txtnewpass);
        txtConfirmPass = findViewById(R.id.txtconfirmpass);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(
                    EditProfileActivity.this,
                    MyProfilePageActivity.class
            );
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        btnSaveProfile.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String mobile = etMobile.getText().toString().trim();
            String designation = etDesignation.getText().toString().trim();
            String dob = etDob.getText().toString().trim();
            String paddress = etPAddress.getText().toString().trim();
            String caddress = etCAddress.getText().toString().trim();

            String currentPass = txtCurrentPass.getText().toString().trim();
            String newPass = txtNewPass.getText().toString().trim();
            String confirmPass = txtConfirmPass.getText().toString().trim();

            viewModel.updateProfile(

                    token,
                    email,
                    mobile,
                    name,
                    designation,
                    dob,
                    paddress,
                    caddress,
                    currentPass,
                    newPass,
                    confirmPass
            ).observe(this, response -> {

                if (response != null && response.isStatus()) {
                    Toast.makeText(this,
                            response.getMessage(),
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this,
                            "Profile update failed",
                            Toast.LENGTH_SHORT).show();
                }
            });
        });


    }


    private void fetchProfile(String token) {

        viewModel.fetchProfile(token)
                .observe(this, response -> {

                    if (response != null && response.isStatus()) {

                        ProfileData d = response.getData();

                        etName.setText(d.getName());
                        etEmail.setText(d.getEmail());
                        etMobile.setText(d.getMobile());
                        etDesignation.setText(d.getDesignation());
                        etDob.setText(d.getDob());
                        etPAddress.setText(d.getPaddress());
                        etCAddress.setText(d.getCaddress());

                    } else {
                        Toast.makeText(this,
                                "Failed to load profile",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
