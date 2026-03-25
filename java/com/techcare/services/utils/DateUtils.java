package com.techcare.services.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class DateUtils {

    private static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static final String DISPLAY_DATE_FORMAT = "MMM dd, yyyy";
    private static final String DISPLAY_TIME_FORMAT = "hh:mm a";

    public static String formatDate(String dateString) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT, Locale.getDefault());
            Date date = sdf.parse(dateString);
            SimpleDateFormat displayFormat = new SimpleDateFormat(DISPLAY_DATE_FORMAT, Locale.getDefault());
            return displayFormat.format(date);
        } catch (ParseException e) {
            return dateString;
        }
    }

    public static String formatTime(String dateString) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT, Locale.getDefault());
            Date date = sdf.parse(dateString);
            SimpleDateFormat timeFormat = new SimpleDateFormat(DISPLAY_TIME_FORMAT, Locale.getDefault());
            return timeFormat.format(date);
        } catch (ParseException e) {
            return dateString;
        }
    }

    public static String getRelativeTime(String dateString) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT, Locale.getDefault());
            Date date = sdf.parse(dateString);
            Date now = new Date();

            long diff = now.getTime() - date.getTime();
            long days = TimeUnit.MILLISECONDS.toDays(diff);

            if (days == 0) {
                return "Today";
            } else if (days == 1) {
                return "Yesterday";
            } else if (days < 7) {
                return days + " days ago";
            } else {
                return formatDate(dateString);
            }
        } catch (ParseException e) {
            return dateString;
        }
    }

    public static String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT, Locale.getDefault());
        return sdf.format(new Date());
    }
}
