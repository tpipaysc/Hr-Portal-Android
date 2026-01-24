package com.tpipay.hrportal;

import java.util.List;

public class LeaveListResponse {
    public boolean status;
    public String message;

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<LeaveItem> getData() {
        return data;
    }

    public void setData(List<LeaveItem> data) {
        this.data = data;
    }

    public List<LeaveItem> data;
}

