package com.tpipay.hrportal;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ResinationActivity extends AppCompatActivity {

    private String token;
    private ResignationViewModel viewModel;

    EditText etName, etDept, etDesignation, etEmail,
            etResDate, etLastDate, etNotice,
            etManager, etReason, etHandover;

    private RecyclerView rvMyLeaves;
    private LinearLayout emptyStateView;
    private ImageView btnBack;

    private ResignationAdapter adapter;
    private List<ResignationItem> resignationList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resination);

        SharedPreferences prefs = getSharedPreferences("APP_PREF", MODE_PRIVATE);
        token = prefs.getString("token", "");

        viewModel = new ViewModelProvider(this).get(ResignationViewModel.class);

        initViews();
        observeViewModel();
        setupRecyclerView();
        observeData();

        findViewById(R.id.btnSubmitLeave).setOnClickListener(v -> submit());
    }

    private void observeData() {

        viewModel.getResignationList().observe(this, list -> {

            resignationList.clear();

            if (list == null || list.isEmpty()) {
                emptyStateView.setVisibility(View.VISIBLE);
                rvMyLeaves.setVisibility(View.GONE);
            } else {
                emptyStateView.setVisibility(View.GONE);
                rvMyLeaves.setVisibility(View.VISIBLE);

                resignationList.addAll(list);
                adapter.notifyDataSetChanged();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        // 🔹 API re-call on screen refresh
        viewModel.fetchMyResignations(token);
    }

    private void setupRecyclerView() {
        rvMyLeaves.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ResignationAdapter(resignationList);
        rvMyLeaves.setAdapter(adapter);
    }



    private void initViews() {
        etName = findViewById(R.id.etempname);
        etDept = findViewById(R.id.etdepartment);
        etDesignation = findViewById(R.id.etdesignation);
        etEmail = findViewById(R.id.etmail);
        etResDate = findViewById(R.id.etresignationdate);
        etLastDate = findViewById(R.id.etLastworkingdate);
        etNotice = findViewById(R.id.etnotice_period);
        etManager = findViewById(R.id.etmanager_name);
        etReason = findViewById(R.id.etresignationreason);
        etHandover = findViewById(R.id.ethandoverdetails);

        rvMyLeaves = findViewById(R.id.rvMyLeaves);
        emptyStateView = findViewById(R.id.emptyStateView);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());
    }

    private void submit() {

        if (etName.getText().toString().isEmpty()) {
            Toast.makeText(this, "Employee name required", Toast.LENGTH_SHORT).show();
            return;
        }

        viewModel.submitResignation(
                token,
                etName.getText().toString(),
                etDept.getText().toString(),
                etDesignation.getText().toString(),
                etEmail.getText().toString(),
                etResDate.getText().toString(),
                etLastDate.getText().toString(),
                etNotice.getText().toString(),
                etManager.getText().toString(),
                etReason.getText().toString(),
                etHandover.getText().toString()
        );
    }

    private void observeViewModel() {

        viewModel.getResponse().observe(this, res -> {
            if (res.success) {
                Toast.makeText(this, res.message, Toast.LENGTH_LONG).show();
                clearForm();
            }
        });

        viewModel.getError().observe(this, err ->
                Toast.makeText(this, err, Toast.LENGTH_SHORT).show()
        );
    }

    private void clearForm() {
        etName.setText("");
        etDept.setText("");
        etDesignation.setText("");
        etEmail.setText("");
        etResDate.setText("");
        etLastDate.setText("");
        etNotice.setText("");
        etManager.setText("");
        etReason.setText("");
        etHandover.setText("");
    }
}
