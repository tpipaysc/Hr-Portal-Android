package com.tpipay.hrportal;


public class ProfileResponse {

    private boolean status;
    private String message;
    private ProfileData data;

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setData(ProfileData data) {
        this.data = data;
    }

    public boolean isStatus() { return status; }
    public String getMessage() { return message; }
    public ProfileData getData() { return data; }
}

