package com.cccis.framework.core.common.tools;

import io.ktor.sse.ServerSentEventKt;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import kotlin.time.DurationKt;

/* JADX INFO: loaded from: classes7.dex */
public final class DateTimeUtil {
    public static final String TODAY = "Today";
    public static final String TOMORROW = "Tomorrow";
    public static final String YESTERDAY = "Yesterday";

    public static Date convertToDateUnsafe(String str, String str2) throws ParseException {
        return new SimpleDateFormat(str2, Locale.US).parse(str);
    }

    public static long millisBetween(Date date, Date date2) {
        return Math.abs(date.getTime() - date2.getTime());
    }

    public static long daysBetween(Date date, Date date2) {
        return Math.abs(date.getTime() - date2.getTime()) / 86400000;
    }

    public static final long hoursBetween(Date date, Date date2) {
        return Math.abs(date.getTime() - date2.getTime()) / DurationKt.MILLIS_IN_HOUR;
    }

    public static String convertToString(Date date, String str) {
        if (date == null) {
            return null;
        }
        return new SimpleDateFormat(str, Locale.getDefault()).format(date);
    }

    public static String convertToFriendlyDateTimeString(Date date, String str) {
        return convertToFriendlyDateTimeString(date, str, "h:mm a");
    }

    public static String convertToFriendlyDateTimeString(Date date, String str, String str2) {
        return convertToFriendlyDateString(date, str, true) + ServerSentEventKt.SPACE + new SimpleDateFormat(str2, Locale.getDefault()).format(date);
    }

    public static String convertToFriendlyDateString(Date date, String str, boolean z) {
        Date dateWithoutTime = getDateWithoutTime(new Date());
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(dateWithoutTime);
        gregorianCalendar.add(5, 1);
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTime(dateWithoutTime);
        gregorianCalendar2.add(5, -1);
        if (z) {
            date = getDateWithoutTime(date);
        }
        Date time = gregorianCalendar.getTime();
        Date time2 = gregorianCalendar2.getTime();
        if (date.compareTo(dateWithoutTime) == 0) {
            return TODAY;
        }
        if (date.compareTo(time) == 0) {
            return TOMORROW;
        }
        if (date.compareTo(time2) == 0) {
            return YESTERDAY;
        }
        return convertToString(date, str);
    }

    public static Date getDateWithoutTime(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        gregorianCalendar.set(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5), 0, 0, 0);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTime();
    }
}
