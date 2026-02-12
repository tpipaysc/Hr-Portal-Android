package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CertificatesRepository {

    private final ApiService api;

    public CertificatesRepository(ApiService api) {
        this.api = api;
    }

    // ✅ GET
    public MutableLiveData<MyCertificatesResponse> getCertificates(String token) {
        MutableLiveData<MyCertificatesResponse> liveData = new MutableLiveData<>();

        api.getCertificates("Bearer " + token)
                .enqueue(new Callback<MyCertificatesResponse>() {
                    @Override
                    public void onResponse(Call<MyCertificatesResponse> call,
                                           Response<MyCertificatesResponse> response) {
                        liveData.setValue(response.body());
                    }

                    @Override
                    public void onFailure(Call<MyCertificatesResponse> call, Throwable t) {
                        liveData.setValue(null);
                    }
                });
        return liveData;
    }

    // ✅ POST
    public MutableLiveData<UploadCertificateResponse> uploadCertificate(
            String token,
            RequestBody label,
            MultipartBody.Part file
    ) {
        MutableLiveData<UploadCertificateResponse> liveData = new MutableLiveData<>();

        api.uploadCertificate("Bearer " + token, label, file)
                .enqueue(new Callback<UploadCertificateResponse>() {
                    @Override
                    public void onResponse(Call<UploadCertificateResponse> call,
                                           Response<UploadCertificateResponse> response) {
                        liveData.setValue(response.body());
                    }

                    @Override
                    public void onFailure(Call<UploadCertificateResponse> call, Throwable t) {
                        liveData.setValue(null);
                    }
                });
        return liveData;
    }

    public LiveData<CommonResponse> delete(String token, int id) {
        MutableLiveData<CommonResponse> liveData = new MutableLiveData<>();

        api.deleteCertificate("Bearer " + token, id)
                .enqueue(new Callback<CommonResponse>() {
                    @Override
                    public void onResponse(Call<CommonResponse> call,
                                           Response<CommonResponse> response) {
                        liveData.postValue(response.body());
                    }

                    @Override
                    public void onFailure(Call<CommonResponse> call, Throwable t) {
                        liveData.postValue(null);
                    }
                });

        return liveData;
    }
}

