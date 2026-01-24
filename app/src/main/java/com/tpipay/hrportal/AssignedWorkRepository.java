package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AssignedWorkRepository {

    private final ApiService apiService;

    public AssignedWorkRepository(ApiService apiService) {
        this.apiService = apiService;
    }

    public LiveData<List<AssignedWork>> getAssignedWork(String token) {
        MutableLiveData<List<AssignedWork>> liveData = new MutableLiveData<>();

        apiService.getMyAssignedWork("Bearer " + token)
                .enqueue(new Callback<AssignedWorkResponse>() {
                    @Override
                    public void onResponse(Call<AssignedWorkResponse> call,
                                           Response<AssignedWorkResponse> response) {
                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().status) {
                            liveData.postValue(response.body().data);
                        } else {
                            liveData.postValue(new ArrayList<>());
                        }
                    }

                    @Override
                    public void onFailure(Call<AssignedWorkResponse> call, Throwable t) {
                        liveData.postValue(new ArrayList<>());
                    }
                });

        return liveData;
    }

    public LiveData<Boolean> updateAssignedWork(
            String token,
            int workId,
            String status,
            String notes
    ) {
        MutableLiveData<Boolean> liveData = new MutableLiveData<>();

        apiService.updateAssignedWork(
                "Bearer " + token,
                workId,
                status,
                notes
        ).enqueue(new Callback<UpdateWorkResponse>() {

            @Override
            public void onResponse(Call<UpdateWorkResponse> call,
                                   Response<UpdateWorkResponse> response) {

                if (response.isSuccessful()
                        && response.body() != null
                        && response.body().status) {
                    liveData.postValue(true);
                } else {
                    liveData.postValue(false);
                }
            }

            @Override
            public void onFailure(Call<UpdateWorkResponse> call, Throwable t) {
                liveData.postValue(false);
            }
        });

        return liveData;
    }

}

