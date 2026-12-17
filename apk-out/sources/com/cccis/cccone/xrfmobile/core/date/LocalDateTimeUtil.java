package com.cccis.cccone.xrfmobile.core.date;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.format.DateTimeFormat;
import kotlinx.datetime.format.DateTimeFormatBuilder;
import kotlinx.datetime.format.DateTimeFormatBuilderKt;
import kotlinx.datetime.format.Padding;
import kotlinx.datetime.format.UnicodeKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: LocalDateTimeUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/date/LocalDateTimeUtil;", "", "<init>", "()V", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalDateTimeUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: LocalDateTimeUtil.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/date/LocalDateTimeUtil$Companion;", "", "<init>", "()V", "getStandardDateFormat", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDateTime;", "twoDigitYear", "", "getStandardTimeFormat", "Lkotlinx/datetime/LocalTime;", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ DateTimeFormat getStandardDateFormat$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.getStandardDateFormat(z);
        }

        static final Unit getStandardDateFormat$lambda$0(DateTimeFormatBuilder.WithDateTime Format) {
            Intrinsics.checkNotNullParameter(Format, "$this$Format");
            UnicodeKt.byUnicodePattern(Format, "M/d/uu");
            return Unit.INSTANCE;
        }

        public final DateTimeFormat<LocalDateTime> getStandardDateFormat(boolean twoDigitYear) {
            if (twoDigitYear) {
                return LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.xrfmobile.core.date.LocalDateTimeUtil$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LocalDateTimeUtil.Companion.getStandardDateFormat$lambda$0((DateTimeFormatBuilder.WithDateTime) obj);
                    }
                });
            }
            return LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.xrfmobile.core.date.LocalDateTimeUtil$Companion$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LocalDateTimeUtil.Companion.getStandardDateFormat$lambda$1((DateTimeFormatBuilder.WithDateTime) obj);
                }
            });
        }

        static final Unit getStandardDateFormat$lambda$1(DateTimeFormatBuilder.WithDateTime Format) {
            Intrinsics.checkNotNullParameter(Format, "$this$Format");
            UnicodeKt.byUnicodePattern(Format, "M/d/uuuu");
            return Unit.INSTANCE;
        }

        public final DateTimeFormat<LocalTime> getStandardTimeFormat() {
            return LocalTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.xrfmobile.core.date.LocalDateTimeUtil$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LocalDateTimeUtil.Companion.getStandardTimeFormat$lambda$0((DateTimeFormatBuilder.WithTime) obj);
                }
            });
        }

        static final Unit getStandardTimeFormat$lambda$0(DateTimeFormatBuilder.WithTime Format) {
            Intrinsics.checkNotNullParameter(Format, "$this$Format");
            Format.amPmHour(Padding.NONE);
            DateTimeFormatBuilder.WithTime withTime = Format;
            DateTimeFormatBuilderKt.m13656char(withTime, AbstractJsonLexerKt.COLON);
            DateTimeFormatBuilder.WithTime.minute$default(Format, null, 1, null);
            DateTimeFormatBuilderKt.m13656char(withTime, ' ');
            Format.amPmMarker("AM", "PM");
            return Unit.INSTANCE;
        }
    }
}
