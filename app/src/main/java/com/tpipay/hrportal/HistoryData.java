package com.tpipay.hrportal;

import java.util.List;

public class HistoryData {
    private List<CheckInOutItem> data;

    public void setData(List<CheckInOutItem> data) {
        this.data = data;
    }

    public List<CheckInOutItem> getData() {
        return data;
    }
}

