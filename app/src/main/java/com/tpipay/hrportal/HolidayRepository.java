package com.tpipay.hrportal;


import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HolidayRepository {
    private static final String TAG = "HolidayRepository";


    public LiveData<HolidayResponse> getHolidays(
            String token,
            String year,
            String type
    ) {

        MutableLiveData<HolidayResponse> liveData = new MutableLiveData<>();


        RetrofitClient.getApiService().getHolidays(
                "Bearer " + token,
                year,
                type.equals("All Type") ? null : type.toLowerCase().replace(" ", "_")
        ).enqueue(new Callback<HolidayResponse>() {

            @Override
            public void onResponse(
                    Call<HolidayResponse> call,
                    Response<HolidayResponse> response) {

                if (response.isSuccessful()) {
                    liveData.setValue(response.body());
                    Log.d(TAG, "Response Code: " + response.code());

                }
            }

            @Override
            public void onFailure(Call<HolidayResponse> call, Throwable t) {
                liveData.setValue(null);
            }
        });

        return liveData;
    }

}

