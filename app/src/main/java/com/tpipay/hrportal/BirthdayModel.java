package com.tpipay.hrportal;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class BirthdayModel {

    private int id;
    private String name;
    private String dob; // yyyy-MM-dd

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDob() {
        return dob;
    }

    // ✅ FORMAT: 2003-01-01 → 01 Jan
    public String getFormattedDate() {
        try {
            SimpleDateFormat input =
                    new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat output =
                    new SimpleDateFormat("dd MMM", Locale.getDefault());

            Date date = input.parse(dob);
            return output.format(date);

        } catch (ParseException e) {
            return dob; // fallback
        }
    }
}



//package com.tpipay.hrportal;
//
//public class BirthdayModel {
//
//    private int id;
//    private String name;
//    private String dob;
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public void setDob(String dob) {
//        this.dob = dob;
//    }
//
//    public int getId() {
//        return id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public String getDob() {
//        return dob;
//    }
//
//    // yyyy-MM-dd → dd
//    public String getDay() {
//        return dob.substring(8, 10);
//    }
//}
