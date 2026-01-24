package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

public class AttendanceViewModel extends ViewModel {

    private AttendanceRepository repository;

    public AttendanceViewModel() {
        repository = new AttendanceRepository();
    }

    public LiveData<AttendanceResponse> fetchAttendance(
            String token, int month, int year) {
        return repository.getAttendance(token, month, year);
    }
}

