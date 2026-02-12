package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

public class CompanyPoliciesViewModel extends ViewModel {

    private final CompanyPoliciesRepository repository;

    public CompanyPoliciesViewModel(CompanyPoliciesRepository repository) {
        this.repository = repository;
    }

    public LiveData<CompanyPoliciesResponse> fetchPolicies(String token) {
        return repository.getPolicies(token);
    }
}
