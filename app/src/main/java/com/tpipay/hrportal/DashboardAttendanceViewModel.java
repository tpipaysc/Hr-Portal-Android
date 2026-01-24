package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

public class DashboardAttendanceViewModel extends ViewModel {

    private final DashboardAttendanceRepository repository =
            new DashboardAttendanceRepository();

    public LiveData<List<AttendanceDayModel>> getLast7Days(String token) {
        repository.fetchLast7Days(token);
        return repository.getAttendanceList();
    }

    public LiveData<Summary> getSummary() {
        return repository.getSummary();
    }



}


//public class DashboardAttendanceViewModel extends ViewModel {
//
//    private final DashboardAttendanceRepository repository =
//            new DashboardAttendanceRepository();
//
//    public LiveData<List<AttendanceDayModel>> getLast7Days(String token) {
//        return repository.fetchLast7Days(token);
//    }
//}

