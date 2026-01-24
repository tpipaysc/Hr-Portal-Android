package com.tpipay.hrportal;


public class TaskModel {

    private String title;
    private String startDate;
    private String endDate;
    private int progress;   // 0–100
    private String status;  // Completed | Processing | Pending

    public TaskModel(String title,
                     String startDate,
                     String endDate,
                     int progress,
                     String status) {
        this.title = title;
        this.startDate = startDate;
        this.endDate = endDate;
        this.progress = progress;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public int getProgress() {
        return progress;
    }

    public String getStatus() {
        return status;
    }
}

