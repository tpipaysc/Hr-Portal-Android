package com.tpipay.hrportal;

public class Summary {
    private int present, absent, half_day, wfh, on_leave, late;

    public int getPresent() { return present; }

    public void setPresent(int present) {
        this.present = present;
    }

    public void setAbsent(int absent) {
        this.absent = absent;
    }

    public void setHalf_day(int half_day) {
        this.half_day = half_day;
    }

    public void setWfh(int wfh) {
        this.wfh = wfh;
    }

    public void setOn_leave(int on_leave) {
        this.on_leave = on_leave;
    }

    public void setLate(int late) {
        this.late = late;
    }

    public int getAbsent() { return absent; }
    public int getHalf_day() { return half_day; }
    public int getWfh() { return wfh; }
    public int getOn_leave() { return on_leave; }
    public int getLate() { return late; }
}

