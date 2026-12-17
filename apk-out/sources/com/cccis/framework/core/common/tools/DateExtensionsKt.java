package com.cccis.framework.core.common.tools;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.text.ParseException;
import java.util.Date;
import java.util.GregorianCalendar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.DateTimeUtils;
import org.threeten.bp.Instant;
import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalDateTime;
import org.threeten.bp.Month;
import org.threeten.bp.OffsetDateTime;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;
import org.threeten.bp.format.DateTimeFormatter;
import org.threeten.bp.temporal.ChronoUnit;

/* JADX INFO: compiled from: DateExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0004\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\u0004\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\u0003\u001a\u0014\u0010\t\u001a\u00020\b*\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0001\u001a\n\u0010\u000b\u001a\u00020\f*\u00020\r\u001a\n\u0010\u000e\u001a\u00020\u0004*\u00020\u0003\u001a\n\u0010\u000e\u001a\u00020\u0004*\u00020\b\u001a\n\u0010\u000f\u001a\u00020\f*\u00020\f\u001a\u000e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\f\u001a\u000e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\f\u001a\u0016\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015\u001a\u0014\u0010\u000e\u001a\u00020\u0004*\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u0001\u001a\u0014\u0010\u001f\u001a\u00020\u0015*\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u001a\n\u0010#\u001a\u00020\u0015*\u00020\u0003\u001a\n\u0010$\u001a\u00020%*\u00020\u0004\u001a\n\u0010&\u001a\u00020\u0004*\u00020\u0004\"\u000e\u0010\u0017\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000\"\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b\"\u001b\u0010 \u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b!\u0010\u001b¨\u0006'"}, d2 = {"currentZoneOffset", "Lorg/threeten/bp/ZoneOffset;", "toLocalDate", "Lorg/threeten/bp/LocalDate;", "Ljava/util/Date;", "toLocalDateTime", "Lorg/threeten/bp/LocalDateTime;", "toUtcOffsetDateTime", "Lorg/threeten/bp/OffsetDateTime;", "toOffsetDateTime", "atOffset", "toZeroIndexedMonth", "", "Lorg/threeten/bp/Month;", "toDate", "toOneIndexedMonth", "dec31OfYear", "year", "firstDayOfYear", "parseDateUnsafe", "value", "", "format", "defaultFriendlyDateFormat", "defaultFormatter", "Lorg/threeten/bp/format/DateTimeFormatter;", "getDefaultFormatter", "()Lorg/threeten/bp/format/DateTimeFormatter;", "defaultFormatter$delegate", "Lkotlin/Lazy;", TypedValues.CycleType.S_WAVE_OFFSET, "friendlyDateString", "dateWithDayFormatter", "getDateWithDayFormatter", "dateWithDayFormatter$delegate", "friendlyFormatWithDay", "isToday", "", "withoutSeconds", "FrameworkCore"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DateExtensionsKt {
    private static final String defaultFriendlyDateFormat = "MM/dd/yy";
    private static final Lazy defaultFormatter$delegate = LazyKt.lazy(new Function0() { // from class: com.cccis.framework.core.common.tools.DateExtensionsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DateTimeFormatter.ofPattern(DateExtensionsKt.defaultFriendlyDateFormat);
        }
    });
    private static final Lazy dateWithDayFormatter$delegate = LazyKt.lazy(new Function0() { // from class: com.cccis.framework.core.common.tools.DateExtensionsKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DateTimeFormatter.ofPattern("EEEE, MM/dd/yyyy");
        }
    });

    public static final int toOneIndexedMonth(int i) {
        return i + 1;
    }

    public static final ZoneOffset currentZoneOffset() {
        ZoneOffset offset = OffsetDateTime.now().getOffset();
        Intrinsics.checkNotNullExpressionValue(offset, "getOffset(...)");
        return offset;
    }

    public static final LocalDate toLocalDate(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        LocalDate localDate = Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    public static final LocalDateTime toLocalDateTime(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        LocalDateTime localDateTime = Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDateTime();
        Intrinsics.checkNotNullExpressionValue(localDateTime, "toLocalDateTime(...)");
        return localDateTime;
    }

    public static final OffsetDateTime toUtcOffsetDateTime(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        ZoneOffset UTC = ZoneOffset.UTC;
        Intrinsics.checkNotNullExpressionValue(UTC, "UTC");
        return toOffsetDateTime(date, UTC);
    }

    public static final OffsetDateTime toUtcOffsetDateTime(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        OffsetDateTime offsetDateTimeAtOffset = localDate.atStartOfDay().atOffset(ZoneOffset.UTC);
        Intrinsics.checkNotNullExpressionValue(offsetDateTimeAtOffset, "atOffset(...)");
        return offsetDateTimeAtOffset;
    }

    public static final OffsetDateTime toOffsetDateTime(Date date, ZoneOffset atOffset) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(atOffset, "atOffset");
        OffsetDateTime offsetDateTimeAtOffset = DateTimeUtils.toInstant(date).atOffset(atOffset);
        Intrinsics.checkNotNullExpressionValue(offsetDateTimeAtOffset, "atOffset(...)");
        return offsetDateTimeAtOffset;
    }

    public static /* synthetic */ OffsetDateTime toOffsetDateTime$default(Date date, ZoneOffset zoneOffset, int i, Object obj) {
        if ((i & 1) != 0) {
            zoneOffset = currentZoneOffset();
        }
        return toOffsetDateTime(date, zoneOffset);
    }

    public static final int toZeroIndexedMonth(Month month) {
        Intrinsics.checkNotNullParameter(month, "<this>");
        return month.getValue() - 1;
    }

    public static final Date toDate(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Date date = DateTimeUtils.toDate(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Intrinsics.checkNotNullExpressionValue(date, "toDate(...)");
        return date;
    }

    public static final Date toDate(OffsetDateTime offsetDateTime) {
        Intrinsics.checkNotNullParameter(offsetDateTime, "<this>");
        Date date = DateTimeUtils.toDate(offsetDateTime.toInstant());
        Intrinsics.checkNotNullExpressionValue(date, "toDate(...)");
        return date;
    }

    public static final LocalDate dec31OfYear(int i) {
        LocalDate localDateOf = LocalDate.of(i, Month.DECEMBER, 31);
        Intrinsics.checkNotNull(localDateOf);
        return localDateOf;
    }

    public static final LocalDate firstDayOfYear(int i) {
        LocalDate localDateOf = LocalDate.of(i, Month.JANUARY, 1);
        Intrinsics.checkNotNull(localDateOf);
        return localDateOf;
    }

    public static final LocalDate parseDateUnsafe(String value, String format) throws ParseException {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(format, "format");
        LocalDate localDate = LocalDate.parse(value, DateTimeFormatter.ofPattern(format));
        Intrinsics.checkNotNull(localDate);
        return localDate;
    }

    private static final DateTimeFormatter getDefaultFormatter() {
        Object value = defaultFormatter$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DateTimeFormatter) value;
    }

    public static final Date toDate(LocalDateTime localDateTime, ZoneOffset offset) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        Intrinsics.checkNotNullParameter(offset, "offset");
        return new Date(localDateTime.toEpochSecond(offset));
    }

    public static /* synthetic */ Date toDate$default(LocalDateTime localDateTime, ZoneOffset zoneOffset, int i, Object obj) {
        if ((i & 1) != 0) {
            zoneOffset = currentZoneOffset();
        }
        return toDate(localDateTime, zoneOffset);
    }

    public static /* synthetic */ String friendlyDateString$default(LocalDate localDate, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = defaultFriendlyDateFormat;
        }
        return friendlyDateString(localDate, str);
    }

    public static final String friendlyDateString(LocalDate localDate, String format) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        LocalDate localDateNow = LocalDate.now();
        if (localDate.isEqual(localDateNow)) {
            return DateTimeUtil.TODAY;
        }
        if (localDate.isEqual(localDateNow.plusDays(1L))) {
            return DateTimeUtil.TOMORROW;
        }
        if (localDate.isEqual(localDateNow.minusDays(1L))) {
            return DateTimeUtil.YESTERDAY;
        }
        String str = (Intrinsics.areEqual(format, defaultFriendlyDateFormat) ? getDefaultFormatter() : DateTimeFormatter.ofPattern(format)).format(localDate);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static final DateTimeFormatter getDateWithDayFormatter() {
        Object value = dateWithDayFormatter$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DateTimeFormatter) value;
    }

    public static final String friendlyFormatWithDay(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        LocalDate localDateNow = LocalDate.now();
        if (localDate.isEqual(localDateNow)) {
            return DateTimeUtil.TODAY;
        }
        if (localDate.isEqual(localDateNow.plusDays(1L))) {
            return DateTimeUtil.TOMORROW;
        }
        if (localDate.isEqual(localDateNow.minusDays(1L))) {
            return DateTimeUtil.YESTERDAY;
        }
        String str = getDateWithDayFormatter().format(localDate);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final boolean isToday(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return ChronoUnit.DAYS.between(toLocalDate(date), LocalDate.now()) == 0;
    }

    public static final Date withoutSeconds(Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        gregorianCalendar.set(13, 0);
        gregorianCalendar.set(14, 0);
        Date time = gregorianCalendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }
}
