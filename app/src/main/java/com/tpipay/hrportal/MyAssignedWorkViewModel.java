package com.tpipay.hrportal;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;

public class MyAssignedWorkViewModel extends ViewModel {

    private final AssignedWorkRepository repository;

    public MyAssignedWorkViewModel() {
        repository = new AssignedWorkRepository(
                RetrofitClient.getApiService()
        );
    }

    public LiveData<List<AssignedWork>> loadAssignedWork(String token) {
        return repository.getAssignedWork(token);
    }

    public LiveData<Boolean> updateAssignedWork(
            String token,
            int workId,
            String status,
            String notes
    ) {
        Log.d("UPDATE_API", "Calling update API for workId = " + workId);
        return repository.updateAssignedWork(token, workId, status, notes);
    }

}
