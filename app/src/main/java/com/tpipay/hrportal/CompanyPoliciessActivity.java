package com.tpipay.hrportal;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


public class CompanyPoliciessActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private View emptyState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_companypolicies);

        recyclerView = findViewById(R.id.rvHolidays);
        emptyState = findViewById(R.id.layoutEmptyState);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        SharedPreferences prefs = getSharedPreferences("APP_PREF", MODE_PRIVATE);
        String token = prefs.getString("token", "");

        ApiService apiService = RetrofitClient.getApiService();
        CompanyPoliciesRepository repo =
                new CompanyPoliciesRepository(apiService);

        CompanyPoliciesViewModel viewModel =
                new ViewModelProvider(this, new ViewModelProvider.Factory() {
                    @Override
                    public <T extends ViewModel> T create(Class<T> modelClass) {
                        return (T) new CompanyPoliciesViewModel(repo);
                    }
                }).get(CompanyPoliciesViewModel.class);

        viewModel.fetchPolicies(token).observe(this, res -> {

            if (res != null && res.policies != null && !res.policies.isEmpty()) {
                recyclerView.setVisibility(View.VISIBLE);
                emptyState.setVisibility(View.GONE);
                recyclerView.setAdapter(
                        new CompanyPoliciesAdapter(this, res.policies)
                );
            } else {
                recyclerView.setVisibility(View.GONE);
                emptyState.setVisibility(View.VISIBLE);
            }
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}

//
//public class CompanyPoliciessActivity extends AppCompatActivity {
//    private String token;
//
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_companypolicies);
//
//        SharedPreferences prefs = getSharedPreferences("APP_PREF", MODE_PRIVATE);
//        token = prefs.getString("token", "");
//
//        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
//    }
//}
