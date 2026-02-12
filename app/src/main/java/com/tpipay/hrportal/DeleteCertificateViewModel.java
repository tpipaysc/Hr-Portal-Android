package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

public class DeleteCertificateViewModel extends ViewModel {

    private final CertificatesRepository repo;

    public DeleteCertificateViewModel(CertificatesRepository repo) {
        this.repo = repo;
    }

    public LiveData<CommonResponse> delete(String token, int id) {
        return repo.delete(token, id);
    }
}
