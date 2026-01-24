package com.tpipay.hrportal;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;



public class LeaveViewModel extends ViewModel {

    private final LeaveRepository repository = new LeaveRepository();

    public LiveData<LeaveResponse> submitLeave(
            String token,
            LeaveRequestBody body) {

        return repository.submitLeave(token, body);
    }
}

