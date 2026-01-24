package com.tpipay.hrportal;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;



public class ChangePasswordViewModel extends ViewModel {

    private final ChangePasswordRepository repository =
            new ChangePasswordRepository();

    public LiveData<CommonResponse> changePassword(
            String token,
            ChangePasswordRequest request
    ) {
        return repository.changePassword(token, request);
    }
}

