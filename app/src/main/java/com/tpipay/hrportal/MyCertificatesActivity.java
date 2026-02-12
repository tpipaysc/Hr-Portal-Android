package com.tpipay.hrportal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.io.File;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

public class MyCertificatesActivity extends AppCompatActivity
        implements CertificatesAdapter.OnCertificateActionListener {

    private static final int PICK_FILE = 101;

    private RecyclerView recyclerView;
    private View emptyLayout;

    private Uri selectedFileUri;
    private String token;

    private GetCertificatesViewModel getVM;
    private UploadCertificateViewModel uploadVM;
    private DeleteCertificateViewModel deleteVM;

    private List<CertificateItem> certificateList;
    private CertificatesAdapter adapter;


    FloatingActionButton fabAddCertificate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mycertificates);

        recyclerView = findViewById(R.id.rvHolidays);
        emptyLayout = findViewById(R.id.layoutEmptyState);

        fabAddCertificate = findViewById(R.id.fabAddCertificate);

        fabAddCertificate.setOnClickListener(v -> openFilePicker());

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        SharedPreferences prefs = getSharedPreferences("APP_PREF", MODE_PRIVATE);
        token = prefs.getString("token", "");

        ApiService apiService = RetrofitClient.getApiService();
        CertificatesRepository repo = new CertificatesRepository(apiService);

        getVM = new ViewModelProvider(
                this,
                new ViewModelProvider.Factory() {
                    @Override
                    @SuppressWarnings("unchecked")
                    public <T extends androidx.lifecycle.ViewModel> T create(Class<T> modelClass) {
                        return (T) new GetCertificatesViewModel(repo);
                    }
                }
        ).get(GetCertificatesViewModel.class);

        uploadVM = new ViewModelProvider(
                this,
                new ViewModelProvider.Factory() {
                    @Override
                    @SuppressWarnings("unchecked")
                    public <T extends androidx.lifecycle.ViewModel> T create(Class<T> modelClass) {
                        return (T) new UploadCertificateViewModel(repo);
                    }
                }
        ).get(UploadCertificateViewModel.class);

        deleteVM = new ViewModelProvider(this,
                new SimpleVMFactory<>(new DeleteCertificateViewModel(repo)))
                .get(DeleteCertificateViewModel.class);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        emptyLayout.setOnClickListener(v -> openFilePicker());

        loadCertificates();
    }

    // 📥 GET certificates
    private void loadCertificates() {
        getVM.fetch(token).observe(this, res -> {
            if (res != null && res.documents != null && !res.documents.isEmpty()) {

                certificateList = res.documents;

                adapter = new CertificatesAdapter(
                        this,
                        certificateList,
                        this
                );

                recyclerView.setAdapter(adapter);
                recyclerView.setVisibility(View.VISIBLE);
                emptyLayout.setVisibility(View.GONE);

            } else {
                recyclerView.setVisibility(View.GONE);
                emptyLayout.setVisibility(View.VISIBLE);
            }
        });
    }

    // 📂 File picker
    private void openFilePicker() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("*/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(intent, PICK_FILE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode,
                                    @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_FILE && resultCode == RESULT_OK && data != null) {
            selectedFileUri = data.getData();
            uploadCertificate();
        }
    }

    // ⬆ Upload certificate
    private void uploadCertificate() {
        try {
            File file = FileUtil.from(this, selectedFileUri);

            RequestBody label =
                    RequestBody.create("Certificate",
                            MediaType.parse("text/plain"));

            RequestBody fileBody =
                    RequestBody.create(file,
                            MediaType.parse("multipart/form-data"));

            MultipartBody.Part part =
                    MultipartBody.Part.createFormData(
                            "doc_file",
                            file.getName(),
                            fileBody
                    );

            uploadVM.upload(token, label, part)
                    .observe(this, res -> {
                        if (res != null && res.status) {
                            Toast.makeText(this,
                                    "Certificate uploaded",
                                    Toast.LENGTH_SHORT).show();
                            loadCertificates(); // 🔄 refresh list
                        }
                    });

        } catch (Exception e) {
            Toast.makeText(this,
                    "File error",
                    Toast.LENGTH_SHORT).show();
        }
    }

    // 🗑 Delete callback from adapter
    @Override
    public void onDelete(int id, int position) {

        deleteVM.delete(token, id).observe(this, res -> {
            if (res != null && res.isStatus()) {

                certificateList.remove(position);
                adapter.notifyItemRemoved(position);
                adapter.notifyItemRangeChanged(
                        position, certificateList.size());

                Toast.makeText(this,
                        "Certificate deleted",
                        Toast.LENGTH_SHORT).show();

                if (certificateList.isEmpty()) {
                    recyclerView.setVisibility(View.GONE);
                    emptyLayout.setVisibility(View.VISIBLE);
                }
            }
        });
    }
}


//package com.tpipay.hrportal;
//
//
//
//import android.content.Intent;
//import android.content.SharedPreferences;
//import android.net.Uri;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.EditText;
//import android.widget.ImageView;
//import android.widget.Toast;
//
//import androidx.annotation.Nullable;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.lifecycle.ViewModelProvider;
//import androidx.recyclerview.widget.LinearLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//
//import java.io.File;
//
//import okhttp3.MediaType;
//import okhttp3.MultipartBody;
//import okhttp3.RequestBody;
//
//public class MyCertificatesActivity extends AppCompatActivity {
//
//    private static final int PICK_FILE = 101;
//
//    private RecyclerView recyclerView;
//    private View emptyLayout;
//    private Uri selectedFileUri;
//
//    private GetCertificatesViewModel getVM;
//    private UploadCertificateViewModel uploadVM;
//    private String token;
//
//
//    @Override
//    protected void onCreate(Bundle b) {
//        super.onCreate(b);
//        setContentView(R.layout.activity_mycertificates);
//
//        recyclerView = findViewById(R.id.rvHolidays);
//        emptyLayout = findViewById(R.id.layoutEmptyState);
//        recyclerView.setLayoutManager(new LinearLayoutManager(this));
//
//        token = getSharedPreferences("APP_PREF", MODE_PRIVATE)
//                .getString("token", "");
//
//        ApiService api = RetrofitClient.getApiService();
//        CertificatesRepository repo = new CertificatesRepository(api);
//
//        getVM = new ViewModelProvider(
//                this,
//                new ViewModelProvider.Factory() {
//                    @Override
//                    @SuppressWarnings("unchecked")
//                    public <T extends androidx.lifecycle.ViewModel> T create(Class<T> modelClass) {
//                        return (T) new GetCertificatesViewModel(repo);
//                    }
//                }
//        ).get(GetCertificatesViewModel.class);
//
//        uploadVM = new ViewModelProvider(
//                this,
//                new ViewModelProvider.Factory() {
//                    @Override
//                    @SuppressWarnings("unchecked")
//                    public <T extends androidx.lifecycle.ViewModel> T create(Class<T> modelClass) {
//                        return (T) new UploadCertificateViewModel(repo);
//                    }
//                }
//        ).get(UploadCertificateViewModel.class);
//
//
//        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
//        findViewById(R.id.layoutEmptyState).setOnClickListener(v -> openPicker());
//
//        loadCertificates();
//    }
//
//    private void loadCertificates() {
//        getVM.fetch(token).observe(this, res -> {
//            if (res != null && res.documents != null && !res.documents.isEmpty()) {
//                recyclerView.setVisibility(View.VISIBLE);
//                emptyLayout.setVisibility(View.GONE);
//                recyclerView.setAdapter(
//                        new CertificatesAdapter(this, res.documents));
//            } else {
//                recyclerView.setVisibility(View.GONE);
//                emptyLayout.setVisibility(View.VISIBLE);
//            }
//        });
//    }
//
//    private void openPicker() {
//        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
//        intent.setType("*/*");
//        intent.addCategory(Intent.CATEGORY_OPENABLE);
//        startActivityForResult(intent, PICK_FILE);
//    }
//
//    @Override
//    protected void onActivityResult(int req, int res, @Nullable Intent data) {
//        super.onActivityResult(req, res, data);
//
//        if (req == PICK_FILE && res == RESULT_OK && data != null) {
//            selectedFileUri = data.getData();
//            uploadCertificate();
//        }
//    }
//
//    private void uploadCertificate() {
//        File file = FileUtil.from(this, selectedFileUri);
//
//        RequestBody label =
//                RequestBody.create("12", MediaType.parse("text/plain"));
//
//        RequestBody body =
//                RequestBody.create(file, MediaType.parse("multipart/form-data"));
//
//        MultipartBody.Part part =
//                MultipartBody.Part.createFormData("doc_file",
//                        file.getName(), body);
//
//        uploadVM.upload(token, label, part)
//                .observe(this, res -> {
//                    if (res != null && res.status) {
//                        Toast.makeText(this,
//                                "Certificate uploaded", Toast.LENGTH_SHORT).show();
//                        loadCertificates(); // 🔄 refresh
//                    }
//                });
//    }
//}
//
