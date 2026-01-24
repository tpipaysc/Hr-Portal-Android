package com.tpipay.hrportal;


public class LeaveRequestBody {

    public String from_date;
    public String to_date;
    public String reason;
    public String leave_type;
    public String half_day_period;   // morning / afternoon
    public String work_location;     // optional

    public String getFrom_date() {
        return from_date;
    }

    public void setFrom_date(String from_date) {
        this.from_date = from_date;
    }

    public String getTo_date() {
        return to_date;
    }

    public void setTo_date(String to_date) {
        this.to_date = to_date;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getLeave_type() {
        return leave_type;
    }

    public void setLeave_type(String leave_type) {
        this.leave_type = leave_type;
    }

    public String getHalf_day_period() {
        return half_day_period;
    }

    public void setHalf_day_period(String half_day_period) {
        this.half_day_period = half_day_period;
    }

    public String getWork_location() {
        return work_location;
    }

    public void setWork_location(String work_location) {
        this.work_location = work_location;
    }

    public LeaveRequestBody(String from_date,
                            String to_date,
                            String reason,
                            String leave_type,
                            String half_day_period,
                            String work_location) {
        this.from_date = from_date;
        this.to_date = to_date;
        this.reason = reason;
        this.leave_type = leave_type;
        this.half_day_period = half_day_period;
        this.work_location = work_location;
    }
}

