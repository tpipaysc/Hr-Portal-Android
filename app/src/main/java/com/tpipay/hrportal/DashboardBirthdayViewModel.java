package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

public class DashboardBirthdayViewModel extends ViewModel {

    private final DashboardBirthdayRepository repository =
            new DashboardBirthdayRepository();

    public LiveData<List<BirthdayModel>> getBirthdays(String token) {
        repository.fetchBirthdays(token);
        return repository.getBirthdays();
    }
}
