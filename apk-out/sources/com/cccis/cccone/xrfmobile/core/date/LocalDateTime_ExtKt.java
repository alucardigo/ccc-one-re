package com.cccis.cccone.xrfmobile.core.date;

import com.cccis.framework.core.common.tools.DateTimeUtil;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Clock;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalDateTimeKt;
import kotlinx.datetime.LocalTimeKt;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;
import kotlinx.datetime.format.DateTimeFormatBuilder;
import kotlinx.datetime.format.UnicodeKt;

/* JADX INFO: compiled from: LocalDateTime+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u0001\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0002*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0002*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0002*\u00020\u0002\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t\u001a\u0014\u0010\n\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\t\u001a\n\u0010\u000b\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\f\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\r\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u000e\u001a\u00020\u0001*\u00020\u0002¨\u0006\u000f"}, d2 = {"format", "", "Lkotlinx/datetime/LocalDateTime;", "toCentralFromUtc", "fromCentral", "fromUtc", "toUtc", "toStandardDateString", "twoDigitYear", "", "toStandardDateTimeString", "toStandardTimeString", "formatAsRelativeDate", "formatAsRelativeDay", "ordinalDayOfTheMonth", "core"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LocalDateTime_ExtKt {
    public static final String format(LocalDateTime localDateTime, final String format) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return LocalDateTimeKt.format(localDateTime, LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LocalDateTime_ExtKt.format$lambda$0(format, (DateTimeFormatBuilder.WithDateTime) obj);
            }
        }));
    }

    static final Unit format$lambda$0(String str, DateTimeFormatBuilder.WithDateTime Format) {
        Intrinsics.checkNotNullParameter(Format, "$this$Format");
        UnicodeKt.byUnicodePattern(Format, str);
        return Unit.INSTANCE;
    }

    public static final LocalDateTime toCentralFromUtc(LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        return TimeZoneKt.toLocalDateTime(TimeZoneKt__TimeZoneJvmKt.toInstant$default(localDateTime, TimeZone.INSTANCE.getUTC(), (OverloadMarker) null, 2, (Object) null), TimeZone.INSTANCE.of("America/Chicago"));
    }

    public static final LocalDateTime fromCentral(LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        return TimeZoneKt.toLocalDateTime(TimeZoneKt__TimeZoneJvmKt.toInstant$default(localDateTime, TimeZone.INSTANCE.of("America/Chicago"), (OverloadMarker) null, 2, (Object) null), TimeZone.INSTANCE.currentSystemDefault());
    }

    public static final LocalDateTime fromUtc(LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        return TimeZoneKt.toLocalDateTime(TimeZoneKt__TimeZoneJvmKt.toInstant$default(localDateTime, TimeZone.INSTANCE.getUTC(), (OverloadMarker) null, 2, (Object) null), TimeZone.INSTANCE.currentSystemDefault());
    }

    public static final LocalDateTime toUtc(LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        return TimeZoneKt.toLocalDateTime(TimeZoneKt__TimeZoneJvmKt.toInstant$default(localDateTime, TimeZone.INSTANCE.currentSystemDefault(), (OverloadMarker) null, 2, (Object) null), TimeZone.INSTANCE.getUTC());
    }

    public static /* synthetic */ String toStandardDateString$default(LocalDateTime localDateTime, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return toStandardDateString(localDateTime, z);
    }

    public static final String toStandardDateString(LocalDateTime localDateTime, boolean z) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        return LocalDateTimeKt.format(localDateTime, LocalDateTimeUtil.INSTANCE.getStandardDateFormat(z));
    }

    public static /* synthetic */ String toStandardDateTimeString$default(LocalDateTime localDateTime, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return toStandardDateTimeString(localDateTime, z);
    }

    public static final String toStandardDateTimeString(LocalDateTime localDateTime, boolean z) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        String str = LocalTimeKt.format(localDateTime.getTime(), LocalDateTimeUtil.INSTANCE.getStandardTimeFormat());
        return LocalDateTimeKt.format(localDateTime, LocalDateTimeUtil.INSTANCE.getStandardDateFormat(z)) + ServerSentEventKt.SPACE + str;
    }

    public static final String toStandardTimeString(LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        return LocalTimeKt.format(localDateTime.getTime(), LocalDateTimeUtil.INSTANCE.getStandardTimeFormat());
    }

    public static final String formatAsRelativeDate(LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        LocalDate date = TimeZoneKt.toLocalDateTime(Clock.System.INSTANCE.now(), TimeZone.INSTANCE.currentSystemDefault()).getDate();
        LocalDate date2 = localDateTime.getDate();
        if (Intrinsics.areEqual(date2, date)) {
            return DateTimeUtil.TODAY;
        }
        if (Intrinsics.areEqual(date2, LocalDateKt.minus(date, 1, (DateTimeUnit.DateBased) DateTimeUnit.INSTANCE.getDAY()))) {
            return DateTimeUtil.YESTERDAY;
        }
        return localDateTime.m13653getDayOfWeek().name() + ServerSentEventKt.SPACE + format(localDateTime, "MM/dd");
    }

    public static final String formatAsRelativeDay(LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        LocalDate date = TimeZoneKt.toLocalDateTime(Clock.System.INSTANCE.now(), TimeZone.INSTANCE.currentSystemDefault()).getDate();
        LocalDate date2 = localDateTime.getDate();
        if (Intrinsics.areEqual(date2, date)) {
            return DateTimeUtil.TODAY;
        }
        return Intrinsics.areEqual(date2, LocalDateKt.minus(date, 1, (DateTimeUnit.DateBased) DateTimeUnit.INSTANCE.getDAY())) ? DateTimeUtil.YESTERDAY : localDateTime.m13653getDayOfWeek().name();
    }

    public static final String ordinalDayOfTheMonth(LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        int day = localDateTime.getDay();
        String str = "th";
        if (11 > day || day >= 14) {
            int i = day % 10;
            if (i == 1) {
                str = "st";
            } else if (i == 2) {
                str = "nd";
            } else if (i == 3) {
                str = "rd";
            }
        }
        return day + str;
    }
}
