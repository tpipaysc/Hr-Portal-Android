package com.tpipay.hrportal;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

public class CheckInOutViewModel extends ViewModel {

    private final CheckInOutRepository repository =
            new CheckInOutRepository();

    public LiveData<CommonResponse> checkInOut(
            String token,
            String type
    ) {
        return repository.checkInOut(token, type);
    }
}

