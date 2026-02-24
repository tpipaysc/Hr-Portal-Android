package com.tpipay.hrportal;

public class CheckInOutItem {

    private String checkin;
    private String checkout;
    private String totaltime;

    public String getCheckin() {
        return checkin;
    }

    public void setCheckin(String checkin) {
        this.checkin = checkin;
    }

    public void setCheckout(String checkout) {
        this.checkout = checkout;
    }

    public void setTotaltime(String totaltime) {
        this.totaltime = totaltime;
    }

    public String getCheckout() {
        return checkout;
    }

    public String getTotaltime() {
        return totaltime;
    }
}

