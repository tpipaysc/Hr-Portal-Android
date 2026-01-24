package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;

public class LeaveListViewModel extends ViewModel {

    private final LeaveRepository repository =
            new LeaveRepository();

    public LiveData<List<LeaveItem>> getLeaves(
            String token,
            String fromDate,
            String toDate
    ) {
        return repository.fetchLeaveList(
                token, fromDate, toDate
        );
    }
}

