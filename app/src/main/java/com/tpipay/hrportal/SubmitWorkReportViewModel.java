package com.tpipay.hrportal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import kotlin.Result;

public class SubmitWorkReportViewModel extends ViewModel {

    private final WorkReportRepository repository = new WorkReportRepository();

    public LiveData<WorkReportResponse> submitReport(
            String token,
            String projectName,
            String tasksDone,
            String issues,
            String nextPlan
    ) {
        return repository.submitReport(token, projectName, tasksDone, issues, nextPlan);
    }
}

