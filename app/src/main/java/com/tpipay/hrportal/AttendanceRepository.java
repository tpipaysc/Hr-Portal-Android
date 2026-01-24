package com.tpipay.hrportal;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AttendanceRepository {
    private static final String TAG = "AttendanceRepository";

    private ApiService apiService;

    public AttendanceRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public LiveData<AttendanceResponse> getAttendance(
            String token, int month, int year) {

        MutableLiveData<AttendanceResponse> liveData = new MutableLiveData<>();

        Log.d(TAG, "API CALL → month=" + month + " year=" + year);
        Log.d(TAG, "TOKEN → " + token);

        apiService.getMyAttendance("Bearer " + token, month, year)
                .enqueue(new Callback<AttendanceResponse>() {
                    @Override
                    public void onResponse(Call<AttendanceResponse> call,
                                           Response<AttendanceResponse> response) {

                        Log.d(TAG, "Response Code: " + response.code());

                        if (response.isSuccessful() && response.body() != null) {
                            Log.d(TAG, "Response Body: " + response.body().toString());
                            liveData.setValue(response.body());
                        } else {
                            liveData.setValue(null);
                        }
                    }

                    @Override
                    public void onFailure(Call<AttendanceResponse> call, Throwable t) {
                        Log.e(TAG, "API ERROR", t);
                        liveData.setValue(null);
                    }
                });

        return liveData;
    }

}

