//package com.tpipay.hrportal;
//
//public class CompanyPoliciessActivity {
//}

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

public class CompanyPoliciessActivity extends AppCompatActivity {
    private String token;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_companypolicies);

        SharedPreferences prefs = getSharedPreferences("APP_PREF", MODE_PRIVATE);
        token = prefs.getString("token", "");

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
