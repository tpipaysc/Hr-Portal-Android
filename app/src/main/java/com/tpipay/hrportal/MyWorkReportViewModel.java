package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

public class MyWorkReportViewModel extends ViewModel {

    private MyWorkReportRepository repository;

    public MyWorkReportViewModel() {
        repository = new MyWorkReportRepository();
    }

    public LiveData<List<MyWorkReport>> fetchReports(String token) {
        return repository.getMyReports(token);
    }
}

