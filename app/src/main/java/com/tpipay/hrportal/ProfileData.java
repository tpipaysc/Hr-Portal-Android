package com.tpipay.hrportal;

public class ProfileData {

    private String name;
    private String email;
    private String role;
    private String designation;
    private String mobile;
    private String dob;
    private String paddress;
    private String caddress;

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public void setPaddress(String paddress) {
        this.paddress = paddress;
    }

    public void setCaddress(String caddress) {
        this.caddress = caddress;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getDesignation() { return designation; }
    public String getMobile() { return mobile; }
    public String getDob() { return dob; }
    public String getPaddress() { return paddress; }
    public String getCaddress() { return caddress; }
}
