package com.tpipay.hrportal;

import java.util.List;

public class AttendanceResponse {

    private boolean status;

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getTotal_days() {
        return total_days;
    }

    public void setTotal_days(int total_days) {
        this.total_days = total_days;
    }

    public void setSummary(Summary summary) {
        this.summary = summary;
    }

    public void setData(List<AttendanceItem> data) {
        this.data = data;
    }

    private String message;
    private int month, year, total_days;
    private Summary summary;
    private List<AttendanceItem> data;

    public boolean isStatus() { return status; }
    public Summary getSummary() { return summary; }
    public List<AttendanceItem> getData() { return data; }
}

