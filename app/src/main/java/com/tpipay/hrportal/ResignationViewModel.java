package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ResignationViewModel extends ViewModel {

    private final MutableLiveData<ResignationResponse> responseLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> errorLiveData = new MutableLiveData<>();


    private final MutableLiveData<List<ResignationItem>> listLiveData = new MutableLiveData<>();

    public LiveData<List<ResignationItem>> getResignationList() {
        return listLiveData;
    }


    public LiveData<ResignationResponse> getResponse() {
        return responseLiveData;
    }

    public LiveData<String> getError() {
        return errorLiveData;
    }

    public void submitResignation(
            String token,
            String empName,
            String department,
            String designation,
            String email,
            String resignationDate,
            String lastWorkingDate,
            String noticePeriod,
            String managerName,
            String reason,
            String handover
    ) {

        ApiService api = RetrofitClient.getApiService();

        api.submitResignation(
                "Bearer " + token,
                empName,
                department,
                designation,
                email,
                resignationDate,
                lastWorkingDate,
                noticePeriod,
                managerName,
                reason,
                handover
        ).enqueue(new Callback<ResignationResponse>() {
            @Override
            public void onResponse(Call<ResignationResponse> call, Response<ResignationResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    responseLiveData.postValue(response.body());
                } else {
                    errorLiveData.postValue("Submission failed");
                }
            }

            @Override
            public void onFailure(Call<ResignationResponse> call, Throwable t) {
                errorLiveData.postValue(t.getMessage());
            }
        });
    }

    public void fetchMyResignations(String token) {

        ApiService api = RetrofitClient.getApiService();

        api.getMyResignations("Bearer " + token)
                .enqueue(new Callback<ResignationItem>() {
                    @Override
                    public void onResponse(Call<ResignationItem> call,
                                           Response<ResignationItem> response) {

                        if (response.isSuccessful() && response.body() != null) {

                            List<ResignationItem> list = new ArrayList<>();
                            list.add(response.body());   // 👈 single → list

                            listLiveData.postValue(list);

                        } else {
                            listLiveData.postValue(new ArrayList<>());
                        }
                    }

                    @Override
                    public void onFailure(Call<ResignationItem> call, Throwable t) {
                        listLiveData.postValue(new ArrayList<>());
                    }
                });
    }


}