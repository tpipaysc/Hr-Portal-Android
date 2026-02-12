package com.tpipay.hrportal;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;

public class UploadCertificateViewModel extends ViewModel {

    private final CertificatesRepository repo;

    public UploadCertificateViewModel(CertificatesRepository repo) {
        this.repo = repo;
    }

    public MutableLiveData<UploadCertificateResponse> upload(
            String token,
            RequestBody label,
            MultipartBody.Part file
    ) {
        return repo.uploadCertificate(token, label, file);
    }
}
