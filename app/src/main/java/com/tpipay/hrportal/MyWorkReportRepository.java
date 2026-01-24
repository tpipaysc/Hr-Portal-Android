package com.tpipay.hrportal;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MyWorkReportRepository {

    private ApiService apiService;

    public MyWorkReportRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public LiveData<List<MyWorkReport>> getMyReports(String token) {

        MutableLiveData<List<MyWorkReport>> liveData = new MutableLiveData<>();

        apiService.getMyReports("Bearer " + token)
                .enqueue(new Callback<MyWorkReportResponse>() {
                    @Override
                    public void onResponse(Call<MyWorkReportResponse> call,
                                           Response<MyWorkReportResponse> response) {

                        Log.d("REPORT_API", "Response Code: " + response.code());

                        if (response.isSuccessful() && response.body() != null) {
                            Log.d("REPORT_API", "Success: " + response.body().message);
                            liveData.setValue(response.body().data);
                        } else {
                            Log.e("REPORT_API", "Failed Response");
                            liveData.setValue(null);
                        }
                    }

                    @Override
                    public void onFailure(Call<MyWorkReportResponse> call, Throwable t) {
                        Log.e("REPORT_API", "Error: " + t.getMessage());
                        liveData.setValue(null);
                    }
                });

        return liveData;
    }
}

