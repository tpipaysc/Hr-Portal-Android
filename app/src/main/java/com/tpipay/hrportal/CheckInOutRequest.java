package com.tpipay.hrportal;


public class CheckInOutRequest {

    private String type;

    public void setType(String type) {
        this.type = type;
    }

    public CheckInOutRequest(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}

