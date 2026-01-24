package com.tpipay.hrportal;


import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileRepository {

    private ApiService apiService;
    private static final String TAG = "ProfileRepository";


    public ProfileRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public LiveData<ProfileResponse> getProfile(String token) {

        MutableLiveData<ProfileResponse> liveData = new MutableLiveData<>();

        apiService.getProfile("Bearer " + token)
                .enqueue(new Callback<ProfileResponse>() {
                    @Override
                    public void onResponse(Call<ProfileResponse> call,
                                           Response<ProfileResponse> response) {

                        if (response.isSuccessful() && response.body() != null) {
                            liveData.setValue(response.body());
                            Log.d(TAG, "Response Code: " + response.code());

                        } else {
                            liveData.setValue(null);
                        }
                    }

                    @Override
                    public void onFailure(Call<ProfileResponse> call, Throwable t) {
                        Log.e("ProfileRepository", "API ERROR", t);
                        liveData.setValue(null);
                    }
                });

        return liveData;
    }

    public LiveData<UpdateProfileResponse> updateProfile(
            String token,
            String email,
            String mobile,
            String name,
            String designation,
            String dob,
            String paddress,
            String caddress,
            String currentPassword,
            String newPassword,
            String confirmPassword
    ) {

        MutableLiveData<UpdateProfileResponse> liveData = new MutableLiveData<>();

        apiService.updateProfile(
                "Bearer " + token,
                email,
                mobile,
                name,
                designation,
                dob,
                paddress,
                caddress,
                currentPassword,
                newPassword,
                confirmPassword
        ).enqueue(new Callback<UpdateProfileResponse>() {
            @Override
            public void onResponse(Call<UpdateProfileResponse> call,
                                   Response<UpdateProfileResponse> response) {

                Log.d(TAG, "Update Response Code: " + response.code());

                if (response.isSuccessful() && response.body() != null) {
                    liveData.setValue(response.body());
                    Log.d(TAG, "Response Code: " + response.code());

                } else {
                    liveData.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<UpdateProfileResponse> call, Throwable t) {
                Log.e(TAG, "Update API ERROR", t);
                liveData.setValue(null);
            }
        });

        return liveData;
    }

}

