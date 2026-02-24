package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CheckInOutHistoryRepository {

    private final ApiService apiService;

    public CheckInOutHistoryRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public void getHistory(String token,
                           MutableLiveData<List<CheckInOutItem>> liveData) {

        apiService.getCheckInOutHistory("Bearer " + token)
                .enqueue(new Callback<CheckInOutHistoryResponse>() {
                    @Override
                    public void onResponse(Call<CheckInOutHistoryResponse> call,
                                           Response<CheckInOutHistoryResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().getData() != null) {

                            liveData.setValue(
                                    response.body().getData().getData()
                            );
                        } else {
                            liveData.setValue(new ArrayList<>());
                        }
                    }

                    @Override
                    public void onFailure(Call<CheckInOutHistoryResponse> call,
                                          Throwable t) {
                        liveData.setValue(new ArrayList<>());
                    }
                });
    }
}
