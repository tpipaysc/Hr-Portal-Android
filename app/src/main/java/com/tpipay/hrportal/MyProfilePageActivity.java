package com.tpipay.hrportal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MyProfilePageActivity extends AppCompatActivity {

    private String token;
    private LinearLayout linearEditProfile;
    private LinearLayout linear_changepassword,linear_certificates,linear_mydoc,linear_companypolicies,linear_resgination;
    private LinearLayout linearlogout;
    TextView tvUserName, tvUserRole;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_myprofilepage);

        SharedPreferences prefs =
                getSharedPreferences("APP_PREF", MODE_PRIVATE);
        token = prefs.getString("token", "");

        String name = prefs.getString("name", "User");
        String role = prefs.getString("role", "");

        tvUserName = findViewById(R.id.tvUserName);
        tvUserRole = findViewById(R.id.tvUserRole);

        tvUserName.setText(name);
        tvUserRole.setText(role);

        linearEditProfile = findViewById(R.id.linear_editprofile);
        linear_changepassword = findViewById(R.id.linear_changepassword);
        linearlogout = findViewById(R.id.linearlogout);
        linear_certificates = findViewById(R.id.linear_certificates);
        linear_mydoc = findViewById(R.id.linear_mydoc);
        linear_companypolicies = findViewById(R.id.linear_companypolicies);
        linear_resgination = findViewById(R.id.linear_resgination);



        // Edit Profile
        linearEditProfile.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MyProfilePageActivity.this,
                    EditProfileActivity.class
            );
            startActivity(intent);
        });

        // Change Password
        linear_changepassword.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MyProfilePageActivity.this,
                    ChangePasswordActivity.class
            );
            startActivity(intent);
        });

            // My Certificates
        linear_certificates.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MyProfilePageActivity.this,
                    MyCertificatesActivity.class
            );
            startActivity(intent);
        });

        // My Documents
        linear_mydoc.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MyProfilePageActivity.this,
                    MyDocumentsActivity.class
            );
            startActivity(intent);
        });

        // Company Policies
        linear_companypolicies.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MyProfilePageActivity.this,
                    CompanyPoliciessActivity.class
            );
            startActivity(intent);
        });

        // Submit resgination
        linear_resgination.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MyProfilePageActivity.this,
                    ResinationActivity.class
            );
            startActivity(intent);
        });



        linearlogout.setOnClickListener(v -> {

            // 1️⃣ Clear SharedPreferences

            SharedPreferences.Editor editor = prefs.edit();
            editor.clear();
            editor.apply();

            // 2️⃣ Show logout message
            Toast.makeText(
                    MyProfilePageActivity.this,
                    "Logged out successfully",
                    Toast.LENGTH_SHORT
            ).show();

            // 3️⃣ Navigate to MainActivity
            Intent intent = new Intent(
                    MyProfilePageActivity.this,
                    MainActivity.class
            );

            // 4️⃣ Clear activity stack
            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });



    }


}
