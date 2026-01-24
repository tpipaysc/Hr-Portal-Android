package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

public class LoginViewModel extends ViewModel {

    private final LoginRepository repository;

    public LoginViewModel() {
        repository = new LoginRepository();
    }

    public LiveData<LoginResponse> login(String email, String password) {
        return repository.login(email, password);
    }
}
