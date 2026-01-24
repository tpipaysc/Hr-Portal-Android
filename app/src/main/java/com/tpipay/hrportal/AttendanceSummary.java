package com.tpipay.hrportal;

public class AttendanceSummary {

    private int present;
    private int absent;
    private int on_leave;



    public void setPresent(int present) {
        this.present = present;
    }

    public void setAbsent(int absent) {
        this.absent = absent;
    }

    public void setOn_leave(int on_leave) {
        this.on_leave = on_leave;
    }

    public int getPresent() {
        return present;
    }

    public int getAbsent() {
        return absent;
    }

    public int getOn_leave() {
        return on_leave;
    }
}

