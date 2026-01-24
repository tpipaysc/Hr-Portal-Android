package com.tpipay.hrportal;

public class AttendanceDayModel {

    private String date;
    private String status;
    private String inTime;
    private String outTime;

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getInTime() {
        return inTime;
    }

    public void setInTime(String inTime) {
        this.inTime = inTime;
    }

    public String getOutTime() {
        return outTime;
    }

    public void setOutTime(String outTime) {
        this.outTime = outTime;
    }

    public AttendanceDayModel(String date, String status,
                              String inTime, String outTime) {
        this.date = date;
        this.status = status;
        this.inTime = inTime;
        this.outTime = outTime;
    }

    // getters
}


