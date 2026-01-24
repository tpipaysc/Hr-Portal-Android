package com.tpipay.hrportal;

public class UpdateWorkResponse {
    public boolean status;
    public String message;
    public Data data;

    public static class Data {
        public int getWork_id() {
            return work_id;
        }

        public void setWork_id(int work_id) {
            this.work_id = work_id;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getNotes() {
            return notes;
        }

        public void setNotes(String notes) {
            this.notes = notes;
        }

        public boolean isWork_report_created() {
            return work_report_created;
        }

        public void setWork_report_created(boolean work_report_created) {
            this.work_report_created = work_report_created;
        }

        public int work_id;
        public String status;
        public String notes;
        public boolean work_report_created;
    }
}

