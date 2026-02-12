package com.tpipay.hrportal;

import androidx.lifecycle.MutableLiveData;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CompanyPoliciesRepository {

    private final ApiService apiService;

    public CompanyPoliciesRepository(ApiService apiService) {
        this.apiService = apiService;
    }

    public MutableLiveData<CompanyPoliciesResponse> getPolicies(String token) {

        MutableLiveData<CompanyPoliciesResponse> liveData = new MutableLiveData<>();

        apiService.getCompanyPolicies(
                "Bearer " + token,
                "application/json"
        ).enqueue(new Callback<CompanyPoliciesResponse>() {
            @Override
            public void onResponse(Call<CompanyPoliciesResponse> call,
                                   Response<CompanyPoliciesResponse> response) {
                liveData.setValue(response.body());
            }

            @Override
            public void onFailure(Call<CompanyPoliciesResponse> call, Throwable t) {
                liveData.setValue(null);
            }
        });

        return liveData;
    }
}

