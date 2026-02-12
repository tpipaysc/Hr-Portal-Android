package com.tpipay.hrportal;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class GetCertificatesViewModel extends ViewModel {

    private final CertificatesRepository repo;

    public GetCertificatesViewModel(CertificatesRepository repo) {
        this.repo = repo;
    }

    public MutableLiveData<MyCertificatesResponse> fetch(String token) {
        return repo.getCertificates(token);
    }
}

