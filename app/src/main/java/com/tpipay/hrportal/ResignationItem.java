package com.tpipay.hrportal;

public class ResignationItem {

    public int id;
    public String status;
    public String resignation_date;
    public String last_working_date;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getResignation_date() {
        return resignation_date;
    }

    public void setResignation_date(String resignation_date) {
        this.resignation_date = resignation_date;
    }

    public String getLast_working_date() {
        return last_working_date;
    }

    public void setLast_working_date(String last_working_date) {
        this.last_working_date = last_working_date;
    }

    public int getNotice_period() {
        return notice_period;
    }

    public void setNotice_period(int notice_period) {
        this.notice_period = notice_period;
    }

    public String getManager_name() {
        return manager_name;
    }

    public void setManager_name(String manager_name) {
        this.manager_name = manager_name;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getHandover_details() {
        return handover_details;
    }

    public void setHandover_details(String handover_details) {
        this.handover_details = handover_details;
    }

    public String getAttachment() {
        return attachment;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public int notice_period;
    public String manager_name;
    public String reason;
    public String handover_details;
    public String attachment;
}

