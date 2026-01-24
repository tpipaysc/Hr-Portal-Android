package com.tpipay.hrportal;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DashboardBirthdayRepository {

    private final ApiService apiService;
    private static final String TAG = "DashboardBirthdayRepository";

    private final MutableLiveData<List<BirthdayModel>> birthdayLiveData =
            new MutableLiveData<>();

    public DashboardBirthdayRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public LiveData<List<BirthdayModel>> getBirthdays() {
        return birthdayLiveData;
    }

    public void fetchBirthdays(String token) {

        apiService.getCurrentMonthBirthdays("Bearer " + token)
                .enqueue(new Callback<BirthdayResponse>() {

                    @Override
                    public void onResponse(Call<BirthdayResponse> call,
                                           Response<BirthdayResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().getData() != null) {

                            birthdayLiveData.setValue(
                                    response.body().getData()
                            );
                            Log.d(TAG, "Response Code: " + response.code());

                        } else {
                            birthdayLiveData.setValue(new ArrayList<>());
                            Log.d(TAG, "Response Code: " + response.code());

                        }
                    }

                    @Override
                    public void onFailure(Call<BirthdayResponse> call, Throwable t) {
                        birthdayLiveData.setValue(new ArrayList<>());
                    }
                });
    }
}

