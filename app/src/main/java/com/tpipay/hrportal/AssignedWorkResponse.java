package com.tpipay.hrportal;

import java.util.List;

public class AssignedWorkResponse {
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

    public List<AssignedWork> getData() {
        return data;
    }

    public void setData(List<AssignedWork> data) {
        this.data = data;
    }

    public List<AssignedWork> data;
}

