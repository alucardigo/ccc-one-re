package com.cccis.framework.monthYearPicker;

import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.utilities.script.JavascriptRunner;

/* JADX INFO: compiled from: MonthYearUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0019\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/framework/monthYearPicker/MonthYearUtil;", "", "<init>", "()V", "getCalendarForLocale", "Ljava/util/Calendar;", "oldCalendar", JavascriptRunner.GuideContext.LOCALE, "Ljava/util/Locale;", "isNumericMonths", "", "value", "", "", "([Ljava/lang/String;)Z", "FrameworkMonthYearPicker"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MonthYearUtil {
    public static final MonthYearUtil INSTANCE = new MonthYearUtil();

    private MonthYearUtil() {
    }

    public final Calendar getCalendarForLocale(Calendar oldCalendar, Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Calendar calendar = Calendar.getInstance(locale);
        if (oldCalendar == null) {
            Intrinsics.checkNotNull(calendar);
            return calendar;
        }
        calendar.setTimeInMillis(oldCalendar.getTimeInMillis());
        Intrinsics.checkNotNullExpressionValue(calendar, "apply(...)");
        return calendar;
    }

    public final boolean isNumericMonths(String[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return Character.isDigit(value[0].charAt(0));
    }
}
