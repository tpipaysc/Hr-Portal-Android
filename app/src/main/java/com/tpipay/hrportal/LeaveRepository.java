package com.tpipay.hrportal;


import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;


import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LeaveRepository {
    private static final String TAG = "LeaveRepository";


    public MutableLiveData<LeaveResponse> submitLeave(
            String token,
            LeaveRequestBody body) {

        MutableLiveData<LeaveResponse> liveData = new MutableLiveData<>();

        RetrofitClient.getApiService()
                .submitLeave(
                        "Bearer " + token,
                        "application/json",
                        body
                )
                .enqueue(new Callback<LeaveResponse>() {
                    @Override
                    public void onResponse(Call<LeaveResponse> call,
                                           Response<LeaveResponse> response) {
                        liveData.setValue(response.body());
                        Log.d(TAG, "Response Code: " + response.code());

                    }

                    @Override
                    public void onFailure(Call<LeaveResponse> call,
                                          Throwable t) {
                        LeaveResponse error = new LeaveResponse();
                        error.status = false;
                        error.message = t.getMessage();
                        liveData.setValue(error);
                        
                    }
                });

        return liveData;
    }

    public LiveData<List<LeaveItem>> fetchLeaveList(
            String token,
            String fromDate,
            String toDate
    ) {
        MutableLiveData<List<LeaveItem>> liveData =
                new MutableLiveData<>();

        RetrofitClient.getApiService().getLeaveRequests(
                "Bearer " + token,
                fromDate,
                toDate
        ).enqueue(new Callback<LeaveListResponse>() {
            @Override
            public void onResponse(Call<LeaveListResponse> call,
                                   Response<LeaveListResponse> response) {

                if (response.isSuccessful()
                        && response.body() != null
                        && response.body().status) {

                    liveData.setValue(response.body().data);
                } else {
                    liveData.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<LeaveListResponse> call,
                                  Throwable t) {
                liveData.setValue(null);
            }
        });

        return liveData;
    }
}

