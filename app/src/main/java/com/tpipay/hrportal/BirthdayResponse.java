package com.tpipay.hrportal;

import java.util.List;

public class BirthdayResponse {

    private boolean status;
    private String message;
    private String month;
    private List<BirthdayModel> data;

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public void setData(List<BirthdayModel> data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public String getMonth() {
        return month;
    }

    public List<BirthdayModel> getData() {
        return data;
    }
}

