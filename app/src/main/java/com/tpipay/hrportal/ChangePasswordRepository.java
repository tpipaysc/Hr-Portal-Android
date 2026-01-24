package com.tpipay.hrportal;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChangePasswordRepository {

    private final ApiService apiService;
    private static final String TAG = "ChangePasswordRepository";


    public ChangePasswordRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public LiveData<CommonResponse> changePassword(
            String token,
            ChangePasswordRequest request
    ) {

        MutableLiveData<CommonResponse> liveData = new MutableLiveData<>();

        apiService.changePassword(
                "Bearer " + token,
                request
        ).enqueue(new Callback<CommonResponse>() {

            @Override
            public void onResponse(Call<CommonResponse> call,
                                   Response<CommonResponse> response) {

                if (response.isSuccessful() && response.body() != null) {
                    liveData.setValue(response.body());
                    Log.d(TAG, "Response Code: " + response.code());

                } else {
                    CommonResponse error = new CommonResponse();
                    error.setStatus(false);
                    error.setMessage("Failed to change password");
                    liveData.setValue(error);
                    Log.d(TAG, "Response Code: " + response.code());

                }
            }

            @Override
            public void onFailure(Call<CommonResponse> call, Throwable t) {
                CommonResponse error = new CommonResponse();
                error.setStatus(false);
                error.setMessage("Network error");
                liveData.setValue(error);
            }
        });

        return liveData;
    }
}
