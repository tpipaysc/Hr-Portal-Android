package com.tpipay.hrportal;


public class LeaveResponse {
    public boolean status;
    public String message;

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public LeaveData getData() {
        return data;
    }

    public void setData(LeaveData data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LeaveData data;
}

