package com.tpipay.hrportal;

public class WorkReportResponse {
    public boolean success;
    public String message;
    public WorkReportData data;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public WorkReportData getData() {
        return data;
    }

    public void setData(WorkReportData data) {
        this.data = data;
    }
}


