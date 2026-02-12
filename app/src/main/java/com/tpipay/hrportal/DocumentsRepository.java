package com.tpipay.hrportal;


import androidx.lifecycle.MutableLiveData;


import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DocumentsRepository {

    private final ApiService apiService;

    public DocumentsRepository(ApiService apiService) {
        this.apiService = apiService;
    }

    public MutableLiveData<MyDocumentsResponse> getDocuments(String token) {

        MutableLiveData<MyDocumentsResponse> liveData = new MutableLiveData<>();

        apiService.getMyDocuments(
                "Bearer " + token,
                "application/json"
        ).enqueue(new Callback<MyDocumentsResponse>() {
            @Override
            public void onResponse(Call<MyDocumentsResponse> call,
                                   Response<MyDocumentsResponse> response) {

                liveData.setValue(response.body());
            }

            @Override
            public void onFailure(Call<MyDocumentsResponse> call, Throwable t) {
                liveData.setValue(null);
            }
        });

        return liveData;
    }


}

