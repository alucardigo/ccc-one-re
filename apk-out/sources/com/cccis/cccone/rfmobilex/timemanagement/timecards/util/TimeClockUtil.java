package com.cccis.cccone.rfmobilex.timemanagement.timecards.util;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.google.firebase.perf.util.Constants;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Instant;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.datetime.FixedOffsetTimeZone;
import kotlinx.datetime.InstantKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;
import kotlinx.datetime.format.DateTimeFormat;
import kotlinx.datetime.format.DateTimeFormatBuilder;
import kotlinx.datetime.format.DateTimeFormatBuilderKt;
import kotlinx.datetime.format.DayOfWeekNames;
import kotlinx.datetime.format.MonthNames;
import kotlinx.datetime.format.Padding;
import kotlinx.io.files.FileSystemKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.slf4j.Marker;

/* JADX INFO: compiled from: TimeClockUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/TimeClockUtil;", "", "<init>", "()V", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: TimeClockUtil.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0015\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u00020\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0005J\u000e\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0013J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\tJ$\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010 \u001a\u00020\u0005J\u0016\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013J\u0010\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\tJ\u0010\u0010&\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\tJ\u000e\u0010'\u001a\u00020\t2\u0006\u0010%\u001a\u00020\tJ\u0010\u0010(\u001a\u0004\u0018\u00010\t2\u0006\u0010)\u001a\u00020*¨\u0006+"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/TimeClockUtil$Companion;", "", "<init>", "()V", "minutesFromSeconds", "", "seconds", "(Ljava/lang/Long;)Ljava/lang/Long;", "formattedTotalHours", "", "totalHoursInSeconds", "(Ljava/lang/Long;)Ljava/lang/String;", "formattedTotalHoursForHeader", "hoursToSeconds", "value", "", "(Ljava/lang/Double;)J", "clockedOutFormattedDateTime", "dateTime", "Lkotlinx/datetime/LocalDateTime;", "formattedBreakTimerText", "remainingTimeInSeconds", "formattedExceededBreakTimerText", "exceededTimeInSeconds", "formattedBreakDurationText", "durationInSeconds", "formattedPunchConfirmationDateTime", "date", "parsePunchInDateTime", "elapsedSecondsFromPunchDateTimes", "punchInDateTime", "punchOutDateTime", "fallbackSeconds", "getDifferenceInSeconds", "start", "end", "formatPunchHistoryTime", "dateTimeString", "formatPaysheetTimeCardDateTime", "formatPaysheetTimeCardDisplayDate", "formatPunchHistoryDuration", "punchItem", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Long minutesFromSeconds(Long seconds) {
            if (seconds != null) {
                return Long.valueOf(seconds.longValue() / 60);
            }
            return null;
        }

        public final String formattedTotalHours(Long totalHoursInSeconds) {
            if (totalHoursInSeconds != null) {
                return (totalHoursInSeconds.longValue() / 3600) + "h " + ((totalHoursInSeconds.longValue() % 3600) / 60) + "m  " + (totalHoursInSeconds.longValue() % 60) + "s";
            }
            return "0h 0m 0s";
        }

        public final String formattedTotalHoursForHeader(Long totalHoursInSeconds) {
            if (totalHoursInSeconds != null) {
                return (totalHoursInSeconds.longValue() / 3600) + "h " + ((totalHoursInSeconds.longValue() % 3600) / 60) + "m";
            }
            return "0h 0m";
        }

        public final long hoursToSeconds(Double value) {
            if (value == null) {
                return 0L;
            }
            Duration.Companion companion = Duration.INSTANCE;
            return Duration.m13425getInWholeSecondsimpl(DurationKt.toDuration(value.doubleValue(), DurationUnit.HOURS));
        }

        public static /* synthetic */ String clockedOutFormattedDateTime$default(Companion companion, LocalDateTime localDateTime, int i, Object obj) {
            if ((i & 1) != 0) {
                localDateTime = null;
            }
            return companion.clockedOutFormattedDateTime(localDateTime);
        }

        public final String clockedOutFormattedDateTime(LocalDateTime dateTime) {
            DateTimeFormat<LocalDateTime> dateTimeFormatFormat = LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TimeClockUtil.Companion.clockedOutFormattedDateTime$lambda$0((DateTimeFormatBuilder.WithDateTime) obj);
                }
            });
            if (dateTime == null) {
                dateTime = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
            }
            return dateTimeFormatFormat.format(dateTime);
        }

        static final Unit clockedOutFormattedDateTime$lambda$0(DateTimeFormatBuilder.WithDateTime Format) {
            Intrinsics.checkNotNullParameter(Format, "$this$Format");
            DateTimeFormatBuilder.WithDateTime withDateTime = Format;
            DateTimeFormatBuilder.WithYearMonth.monthNumber$default(withDateTime, null, 1, null);
            DateTimeFormatBuilder.WithDateTime withDateTime2 = Format;
            DateTimeFormatBuilderKt.m13656char(withDateTime2, FileSystemKt.UnixPathSeparator);
            DateTimeFormatBuilder.WithDate.day$default(Format, null, 1, null);
            DateTimeFormatBuilderKt.m13656char(withDateTime2, FileSystemKt.UnixPathSeparator);
            DateTimeFormatBuilder.WithYearMonth.year$default(withDateTime, null, 1, null);
            DateTimeFormatBuilderKt.m13656char(withDateTime2, ' ');
            DateTimeFormatBuilder.WithDateTime withDateTime3 = Format;
            DateTimeFormatBuilder.WithTime.hour$default(withDateTime3, null, 1, null);
            DateTimeFormatBuilderKt.m13656char(withDateTime2, AbstractJsonLexerKt.COLON);
            DateTimeFormatBuilder.WithTime.minute$default(withDateTime3, null, 1, null);
            DateTimeFormatBuilderKt.m13656char(withDateTime2, AbstractJsonLexerKt.COLON);
            DateTimeFormatBuilder.WithTime.second$default(withDateTime3, null, 1, null);
            DateTimeFormatBuilderKt.m13656char(withDateTime2, ' ');
            Format.amPmMarker("AM", "PM");
            return Unit.INSTANCE;
        }

        public final String formattedBreakTimerText(long remainingTimeInSeconds) {
            String str;
            long j = remainingTimeInSeconds / 3600;
            long j2 = (remainingTimeInSeconds % 3600) / 60;
            long j3 = remainingTimeInSeconds % 60;
            String str2 = "";
            String str3 = j < 10 ? "0" : "";
            String str4 = j2 < 10 ? "0" : "";
            String str5 = j3 >= 10 ? "" : "0";
            if (j > 0) {
                str = str3 + j + ServerSentEventKt.COLON;
            } else {
                str = "";
            }
            if (j > 0 || j2 > 0) {
                str2 = str4 + j2 + ServerSentEventKt.COLON;
            }
            return str + str2 + (str5 + j3);
        }

        public final String formattedExceededBreakTimerText(long exceededTimeInSeconds) {
            long j = exceededTimeInSeconds / 3600;
            long j2 = (exceededTimeInSeconds % 3600) / 60;
            long j3 = exceededTimeInSeconds % 60;
            return Marker.ANY_NON_NULL_MARKER + (j < 10 ? "0" : "") + j + ServerSentEventKt.COLON + (j2 < 10 ? "0" : "") + j2 + ServerSentEventKt.COLON + (j3 >= 10 ? "" : "0") + j3;
        }

        public final String formattedBreakDurationText(long durationInSeconds) {
            String str;
            long j = durationInSeconds / 3600;
            long j2 = (durationInSeconds % 3600) / 60;
            String str2 = "";
            if (j > 0) {
                str = j + "h ";
            } else {
                str = "";
            }
            if (j2 > 0) {
                str2 = j2 + " Min";
            }
            return str + str2;
        }

        public final String formattedPunchConfirmationDateTime(final LocalDateTime date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil$Companion$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TimeClockUtil.Companion.formattedPunchConfirmationDateTime$lambda$0(date, (DateTimeFormatBuilder.WithDateTime) obj);
                }
            }).format(date);
        }

        static final Unit formattedPunchConfirmationDateTime$lambda$0(LocalDateTime localDateTime, DateTimeFormatBuilder.WithDateTime Format) {
            Intrinsics.checkNotNullParameter(Format, "$this$Format");
            Format.amPmHour(Padding.NONE);
            DateTimeFormatBuilder.WithDateTime withDateTime = Format;
            DateTimeFormatBuilderKt.m13656char(withDateTime, AbstractJsonLexerKt.COLON);
            Format.minute(Padding.ZERO);
            DateTimeFormatBuilderKt.m13656char(withDateTime, AbstractJsonLexerKt.COLON);
            Format.second(Padding.ZERO);
            DateTimeFormatBuilderKt.m13656char(withDateTime, ' ');
            Format.amPmMarker("AM", "PM");
            DateTimeFormatBuilderKt.m13656char(withDateTime, AbstractJsonLexerKt.COMMA);
            DateTimeFormatBuilderKt.m13656char(withDateTime, ' ');
            Format.monthName(new MonthNames("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"));
            DateTimeFormatBuilderKt.m13656char(withDateTime, ' ');
            Format.chars(LocalDateTime_ExtKt.ordinalDayOfTheMonth(localDateTime));
            DateTimeFormatBuilderKt.m13656char(withDateTime, ' ');
            DateTimeFormatBuilder.WithYearMonth.year$default(Format, null, 1, null);
            return Unit.INSTANCE;
        }

        public final LocalDateTime parsePunchInDateTime(String value) {
            String str = value;
            if (str == null || StringsKt.isBlank(str)) {
                return null;
            }
            try {
                try {
                    return LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, value, null, 2, null);
                } catch (Throwable unused) {
                    return TimeZoneKt.toLocalDateTime(Instant.INSTANCE.parse(value), TimeZone.INSTANCE.getUTC());
                }
            } catch (Throwable unused2) {
                return null;
            }
        }

        public static /* synthetic */ long elapsedSecondsFromPunchDateTimes$default(Companion companion, String str, String str2, long j, int i, Object obj) {
            if ((i & 4) != 0) {
                j = 0;
            }
            return companion.elapsedSecondsFromPunchDateTimes(str, str2, j);
        }

        public final long elapsedSecondsFromPunchDateTimes(String punchInDateTime, String punchOutDateTime, long fallbackSeconds) {
            String str;
            String str2 = punchInDateTime;
            if (str2 == null || StringsKt.isBlank(str2) || (str = punchOutDateTime) == null || StringsKt.isBlank(str)) {
                return RangesKt.coerceAtLeast(fallbackSeconds, 0L);
            }
            try {
                LocalDateTime punchInDateTime2 = parsePunchInDateTime(punchInDateTime);
                Instant instant$default = punchInDateTime2 != null ? TimeZoneKt__TimeZoneJvmKt.toInstant$default(punchInDateTime2, TimeZone.INSTANCE.getUTC(), (OverloadMarker) null, 2, (Object) null) : null;
                LocalDateTime punchInDateTime3 = parsePunchInDateTime(punchOutDateTime);
                Instant instant$default2 = punchInDateTime3 != null ? TimeZoneKt__TimeZoneJvmKt.toInstant$default(punchInDateTime3, TimeZone.INSTANCE.getUTC(), (OverloadMarker) null, 2, (Object) null) : null;
                if (instant$default != null && instant$default2 != null) {
                    return RangesKt.coerceAtLeast(Duration.m13425getInWholeSecondsimpl(instant$default2.m13515minusUwyO8pc(instant$default)), 0L);
                }
                return RangesKt.coerceAtLeast(fallbackSeconds, 0L);
            } catch (Throwable unused) {
                return RangesKt.coerceAtLeast(fallbackSeconds, 0L);
            }
        }

        public final long getDifferenceInSeconds(LocalDateTime start, LocalDateTime end) {
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(end, "end");
            FixedOffsetTimeZone utc = TimeZone.INSTANCE.getUTC();
            return InstantKt.until(TimeZoneKt__TimeZoneJvmKt.toInstant$default(start, utc, (OverloadMarker) null, 2, (Object) null), TimeZoneKt__TimeZoneJvmKt.toInstant$default(end, utc, (OverloadMarker) null, 2, (Object) null), DateTimeUnit.INSTANCE.getSECOND());
        }

        public final String formatPunchHistoryTime(String dateTimeString) {
            LocalDateTime localDateTimeFromUtc;
            LocalDateTime punchInDateTime = parsePunchInDateTime(dateTimeString);
            if (punchInDateTime == null || (localDateTimeFromUtc = LocalDateTime_ExtKt.fromUtc(punchInDateTime)) == null) {
                return "";
            }
            return LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TimeClockUtil.Companion.formatPunchHistoryTime$lambda$0((DateTimeFormatBuilder.WithDateTime) obj);
                }
            }).format(localDateTimeFromUtc);
        }

        static final Unit formatPunchHistoryTime$lambda$0(DateTimeFormatBuilder.WithDateTime Format) {
            Intrinsics.checkNotNullParameter(Format, "$this$Format");
            DateTimeFormatBuilder.WithDateTime withDateTime = Format;
            DateTimeFormatBuilder.WithTime.amPmHour$default(withDateTime, null, 1, null);
            DateTimeFormatBuilder.WithDateTime withDateTime2 = Format;
            DateTimeFormatBuilderKt.m13656char(withDateTime2, AbstractJsonLexerKt.COLON);
            DateTimeFormatBuilder.WithTime.minute$default(withDateTime, null, 1, null);
            DateTimeFormatBuilderKt.m13656char(withDateTime2, ' ');
            Format.amPmMarker("AM", "PM");
            return Unit.INSTANCE;
        }

        public final String formatPaysheetTimeCardDateTime(String dateTimeString) {
            LocalDateTime localDateTimeFromUtc;
            LocalDateTime punchInDateTime = parsePunchInDateTime(dateTimeString);
            if (punchInDateTime == null || (localDateTimeFromUtc = LocalDateTime_ExtKt.fromUtc(punchInDateTime)) == null) {
                return "";
            }
            return LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil$Companion$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TimeClockUtil.Companion.formatPaysheetTimeCardDateTime$lambda$0((DateTimeFormatBuilder.WithDateTime) obj);
                }
            }).format(localDateTimeFromUtc);
        }

        static final Unit formatPaysheetTimeCardDateTime$lambda$0(DateTimeFormatBuilder.WithDateTime Format) {
            Intrinsics.checkNotNullParameter(Format, "$this$Format");
            DateTimeFormatBuilder.WithYearMonth.monthNumber$default(Format, null, 1, null);
            DateTimeFormatBuilder.WithDateTime withDateTime = Format;
            DateTimeFormatBuilderKt.m13656char(withDateTime, FileSystemKt.UnixPathSeparator);
            DateTimeFormatBuilder.WithDate.day$default(Format, null, 1, null);
            DateTimeFormatBuilderKt.m13656char(withDateTime, FileSystemKt.UnixPathSeparator);
            Format.yearTwoDigits(Constants.MAX_URL_LENGTH);
            DateTimeFormatBuilderKt.m13656char(withDateTime, ' ');
            DateTimeFormatBuilder.WithDateTime withDateTime2 = Format;
            DateTimeFormatBuilder.WithTime.amPmHour$default(withDateTime2, null, 1, null);
            DateTimeFormatBuilderKt.m13656char(withDateTime, AbstractJsonLexerKt.COLON);
            DateTimeFormatBuilder.WithTime.minute$default(withDateTime2, null, 1, null);
            DateTimeFormatBuilderKt.m13656char(withDateTime, ' ');
            Format.amPmMarker("am", "pm");
            return Unit.INSTANCE;
        }

        public final String formatPaysheetTimeCardDisplayDate(String dateTimeString) {
            LocalDateTime localDateTimeFromUtc;
            Intrinsics.checkNotNullParameter(dateTimeString, "dateTimeString");
            LocalDateTime punchInDateTime = parsePunchInDateTime(dateTimeString);
            if (punchInDateTime == null || (localDateTimeFromUtc = LocalDateTime_ExtKt.fromUtc(punchInDateTime)) == null) {
                return "";
            }
            return LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil$Companion$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TimeClockUtil.Companion.formatPaysheetTimeCardDisplayDate$lambda$0((DateTimeFormatBuilder.WithDateTime) obj);
                }
            }).format(localDateTimeFromUtc);
        }

        static final Unit formatPaysheetTimeCardDisplayDate$lambda$0(DateTimeFormatBuilder.WithDateTime Format) {
            Intrinsics.checkNotNullParameter(Format, "$this$Format");
            Format.dayOfWeek(new DayOfWeekNames("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"));
            DateTimeFormatBuilder.WithDateTime withDateTime = Format;
            DateTimeFormatBuilderKt.m13656char(withDateTime, AbstractJsonLexerKt.COMMA);
            DateTimeFormatBuilderKt.m13656char(withDateTime, ' ');
            DateTimeFormatBuilder.WithYearMonth.monthNumber$default(Format, null, 1, null);
            DateTimeFormatBuilderKt.m13656char(withDateTime, FileSystemKt.UnixPathSeparator);
            DateTimeFormatBuilder.WithDate.day$default(Format, null, 1, null);
            DateTimeFormatBuilderKt.m13656char(withDateTime, FileSystemKt.UnixPathSeparator);
            Format.yearTwoDigits(Constants.MAX_URL_LENGTH);
            return Unit.INSTANCE;
        }

        public final String formatPunchHistoryDuration(PunchTypeItem punchItem) {
            Intrinsics.checkNotNullParameter(punchItem, "punchItem");
            Long durationInSeconds = punchItem.getDurationInSeconds();
            if (durationInSeconds == null) {
                return null;
            }
            durationInSeconds.longValue();
            return formattedTotalHoursForHeader(durationInSeconds);
        }
    }
}
