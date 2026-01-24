package com.tpipay.hrportal;


import java.util.List;

public class HolidayResponse {
    private boolean status;
    private String message;
    private String year;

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

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public void setData(List<HolidayModel> data) {
        this.data = data;
    }

    private List<HolidayModel> data;

    public List<HolidayModel> getData() {
        return data;
    }
}

