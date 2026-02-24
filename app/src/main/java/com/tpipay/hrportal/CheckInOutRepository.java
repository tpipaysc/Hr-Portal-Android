package com.tpipay.hrportal;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CheckInOutRepository {

    private final ApiService apiService;

    public CheckInOutRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public LiveData<CommonResponse> checkInOut(
            String token,
            String type
    ) {
        MutableLiveData<CommonResponse> liveData = new MutableLiveData<>();

        CheckInOutRequest request = new CheckInOutRequest(type);

        apiService.checkInOut("Bearer " + token, request)
                .enqueue(new Callback<CommonResponse>() {
                    @Override
                    public void onResponse(Call<CommonResponse> call,
                                           Response<CommonResponse> response) {

                        if (response.isSuccessful() && response.body() != null) {
                            liveData.setValue(response.body());
                        } else {
                            liveData.setValue(null);
                        }
                    }

                    @Override
                    public void onFailure(Call<CommonResponse> call, Throwable t) {
                        liveData.setValue(null);
                    }
                });

        return liveData;
    }
}
