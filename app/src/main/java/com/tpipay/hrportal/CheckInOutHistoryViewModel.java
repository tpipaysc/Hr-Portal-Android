package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;
public class CheckInOutHistoryViewModel extends ViewModel {

    private final CheckInOutHistoryRepository repository;
    private final MutableLiveData<List<CheckInOutItem>> historyLiveData
            = new MutableLiveData<>();

    public CheckInOutHistoryViewModel() {
        repository = new CheckInOutHistoryRepository();
    }

    public LiveData<List<CheckInOutItem>> getHistory(String token) {
        repository.getHistory(token, historyLiveData);
        return historyLiveData;
    }
}
