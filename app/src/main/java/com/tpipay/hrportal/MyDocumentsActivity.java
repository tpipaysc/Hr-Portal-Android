package com.tpipay.hrportal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;



public class MyDocumentsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private View layoutEmptyState;
    private static final int PICK_DOCUMENT = 101;
    private Uri selectedFileUri;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mydocuments);

        recyclerView = findViewById(R.id.rvHolidays);
        layoutEmptyState = findViewById(R.id.layoutEmptyState);
//        findViewById(R.id.imgUpload).setOnClickListener(v -> openDocumentPicker());

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        SharedPreferences prefs = getSharedPreferences("APP_PREF", MODE_PRIVATE);
        String token = prefs.getString("token", "");

        ApiService apiService = RetrofitClient.getApiService();
        DocumentsRepository repo = new DocumentsRepository(apiService);

        MyDocumentsViewModel viewModel =
                new ViewModelProvider(this,
                        new ViewModelProvider.Factory() {
                            @Override
                            public <T extends androidx.lifecycle.ViewModel> T create(Class<T> c) {
                                return (T) new MyDocumentsViewModel(repo);
                            }
                        }).get(MyDocumentsViewModel.class);

        viewModel.fetchDocuments(token)
                .observe(this, res -> handleResponse(res));


        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    private void openDocumentPicker() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("*/*");
        intent.putExtra(Intent.EXTRA_MIME_TYPES, new String[]{
                "application/pdf",
                "image/*"
        });
        startActivityForResult(intent, PICK_DOCUMENT);
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_DOCUMENT && resultCode == RESULT_OK && data != null) {
            selectedFileUri = data.getData();
            uploadDocument(selectedFileUri);
        }
    }

    private void uploadDocument(Uri selectedFileUri) {
    }


    private void handleResponse(MyDocumentsResponse res) {

        if (res != null && res.documents != null && !res.documents.isEmpty()) {
            recyclerView.setVisibility(View.VISIBLE);
            layoutEmptyState.setVisibility(View.GONE);
            recyclerView.setAdapter(new DocumentsAdapter(this, res.documents));
        } else {
            recyclerView.setVisibility(View.GONE);
            layoutEmptyState.setVisibility(View.VISIBLE);
        }
    }
}
