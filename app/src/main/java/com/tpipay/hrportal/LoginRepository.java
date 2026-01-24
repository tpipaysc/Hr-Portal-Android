package com.tpipay.hrportal;

import android.util.Log;

import androidx.lifecycle.MutableLiveData;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginRepository {

    private static final String TAG = "LoginRepository";
    private final ApiService apiService;

    public LoginRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public MutableLiveData<LoginResponse> login(String email, String password) {

        MutableLiveData<LoginResponse> liveData = new MutableLiveData<>();

        Log.d(TAG, "Login API Called");
        Log.d(TAG, "Email: " + email);
        Log.d(TAG, "Password: " + password);

        apiService.login(email, password).enqueue(new Callback<LoginResponse>() {

            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {

                Log.d(TAG, "Response Code: " + response.code());

                if (response.isSuccessful() && response.body() != null) {

                    Log.d(TAG, "Login Success");
                    Log.d(TAG, "Message: " + response.body().getMessage());
                    Log.d(TAG, "Token: " + response.body().getToken());
                    Log.d(TAG, "User Name: " + response.body().getUser().getName());
                    Log.d(TAG, "User Email: " + response.body().getUser().getEmail());

                    liveData.setValue(response.body());

                } else {
                    Log.e(TAG, "Login Failed");
                    Log.e(TAG, "Error Body: " + response.errorBody());

                    liveData.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {

                Log.e(TAG, "API Failure");
                Log.e(TAG, "Error: " + t.getMessage(), t);

                liveData.setValue(null);
            }
        });

        return liveData;
    }
}


//package com.tpipay.hrportal;
//
//import androidx.lifecycle.MutableLiveData;
//
//import retrofit2.Call;
//import retrofit2.Callback;
//import retrofit2.Response;
//
//public class LoginRepository {
//
//    private final ApiService apiService;
//
//    public LoginRepository() {
//        apiService = RetrofitClient.getApiService();
//    }
//
//    public MutableLiveData<LoginResponse> login(String email, String password) {
//
//        MutableLiveData<LoginResponse> liveData = new MutableLiveData<>();
//
//        apiService.login(email, password).enqueue(new Callback<LoginResponse>() {
//            @Override
//            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
//                liveData.setValue(response.body());
//            }
//
//            @Override
//            public void onFailure(Call<LoginResponse> call, Throwable t) {
//                liveData.setValue(null);
//            }
//        });
//
//        return liveData;
//    }
//}
//
