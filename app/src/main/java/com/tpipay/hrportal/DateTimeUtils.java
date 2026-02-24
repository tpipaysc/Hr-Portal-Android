package com.tpipay.hrportal;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class DateTimeUtils {

    // API date format (Laravel / ISO)
    private static final String API_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSSSSS'Z'";

    private static Date parseDate(String apiDate) {
        if (apiDate == null || apiDate.trim().isEmpty()) {
            return null;
        }

        try {
            SimpleDateFormat sdf =
                    new SimpleDateFormat(API_FORMAT, Locale.getDefault());
            sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
            return sdf.parse(apiDate);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    /** Only Date → 17 Feb 2026 */
    public static String onlyDate(String apiDate) {
        Date date = parseDate(apiDate);
        if (date == null) return "-";

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        sdf.setTimeZone(TimeZone.getTimeZone("Asia/Kolkata"));
        return sdf.format(date);
    }

    /** Only Time → 12:06 PM (12-hour) */
    public static String onlyTime12Hr(String apiDate) {
        Date date = parseDate(apiDate);
        if (date == null) return "-";

        SimpleDateFormat sdf =
                new SimpleDateFormat("hh:mm a", Locale.getDefault());
        sdf.setTimeZone(TimeZone.getTimeZone("Asia/Kolkata"));
        return sdf.format(date);
    }

    /** Only Time → 12:06 (24-hour) */
    public static String onlyTime24Hr(String apiDate) {
        Date date = parseDate(apiDate);
        if (date == null) return "-";

        SimpleDateFormat sdf =
                new SimpleDateFormat("HH:mm", Locale.getDefault());
        sdf.setTimeZone(TimeZone.getTimeZone("Asia/Kolkata"));
        return sdf.format(date);
    }
}
