package com.tpipay.hrportal;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import kotlin.Result;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WorkReportRepository {
    private final ApiService apiService;
    private static final String TAG = "WorkReportRepository";


//    private final ApiService api;
//
//    public WorkReportRepository() {
//        api = RetrofitClient.getInstance().create(ApiService.class);
//    }

    public WorkReportRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public LiveData<WorkReportResponse> submitReport(
            String token,
            String projectName,
            String tasksDone,
            String issues,
            String nextPlan
    ) {
        MutableLiveData<WorkReportResponse> liveData = new MutableLiveData<>();

        apiService.submitWorkReport(
                "Bearer " + token,
                projectName,
                tasksDone,
                issues,
                nextPlan
        ).enqueue(new Callback<WorkReportResponse>() {
            @Override
            public void onResponse(Call<WorkReportResponse> call, Response<WorkReportResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    liveData.postValue(response.body());
                    Log.d(TAG, "Response Code: " + response.code());

                } else {
                    WorkReportResponse error = new WorkReportResponse();
                    error.setSuccess(false);
                    error.setMessage("Submission failed");
                    liveData.postValue(error);
                    Log.d(TAG, "Response Code: " + response.code());

                }
            }

            @Override
            public void onFailure(Call<WorkReportResponse> call, Throwable t) {
                WorkReportResponse error = new WorkReportResponse();
                error.setSuccess(false);
                error.setMessage(t.getMessage());
                liveData.postValue(error);
            }
        });

        return liveData;
    }

}
