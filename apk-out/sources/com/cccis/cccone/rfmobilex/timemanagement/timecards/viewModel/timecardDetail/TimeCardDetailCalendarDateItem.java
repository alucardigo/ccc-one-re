package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DayOfWeek;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TimeCardDetailCalendarDateItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002*+B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\rHÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0017¨\u0006,"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailCalendarDateItem;", "", "id", "", "date", "Lkotlinx/datetime/LocalDateTime;", "dayAbbreviation", "dayOfMonth", "isSelected", "", "<init>", "(Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getDate", "()Lkotlinx/datetime/LocalDateTime;", "getDayAbbreviation", "getDayOfMonth", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "Companion", "$serializer", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeCardDetailCalendarDateItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LocalDateTime date;
    private final String dayAbbreviation;
    private final String dayOfMonth;
    private final String id;
    private final boolean isSelected;

    public static /* synthetic */ TimeCardDetailCalendarDateItem copy$default(TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem, String str, LocalDateTime localDateTime, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = timeCardDetailCalendarDateItem.id;
        }
        if ((i & 2) != 0) {
            localDateTime = timeCardDetailCalendarDateItem.date;
        }
        if ((i & 4) != 0) {
            str2 = timeCardDetailCalendarDateItem.dayAbbreviation;
        }
        if ((i & 8) != 0) {
            str3 = timeCardDetailCalendarDateItem.dayOfMonth;
        }
        if ((i & 16) != 0) {
            z = timeCardDetailCalendarDateItem.isSelected;
        }
        boolean z2 = z;
        String str4 = str2;
        return timeCardDetailCalendarDateItem.copy(str, localDateTime, str4, str3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDayAbbreviation() {
        return this.dayAbbreviation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDayOfMonth() {
        return this.dayOfMonth;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final TimeCardDetailCalendarDateItem copy(String id, LocalDateTime date, String dayAbbreviation, String dayOfMonth, boolean isSelected) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(dayAbbreviation, "dayAbbreviation");
        Intrinsics.checkNotNullParameter(dayOfMonth, "dayOfMonth");
        return new TimeCardDetailCalendarDateItem(id, date, dayAbbreviation, dayOfMonth, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeCardDetailCalendarDateItem)) {
            return false;
        }
        TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem = (TimeCardDetailCalendarDateItem) other;
        return Intrinsics.areEqual(this.id, timeCardDetailCalendarDateItem.id) && Intrinsics.areEqual(this.date, timeCardDetailCalendarDateItem.date) && Intrinsics.areEqual(this.dayAbbreviation, timeCardDetailCalendarDateItem.dayAbbreviation) && Intrinsics.areEqual(this.dayOfMonth, timeCardDetailCalendarDateItem.dayOfMonth) && this.isSelected == timeCardDetailCalendarDateItem.isSelected;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.date.hashCode()) * 31) + this.dayAbbreviation.hashCode()) * 31) + this.dayOfMonth.hashCode()) * 31) + Boolean.hashCode(this.isSelected);
    }

    public String toString() {
        return "TimeCardDetailCalendarDateItem(id=" + this.id + ", date=" + this.date + ", dayAbbreviation=" + this.dayAbbreviation + ", dayOfMonth=" + this.dayOfMonth + ", isSelected=" + this.isSelected + ")";
    }

    public /* synthetic */ TimeCardDetailCalendarDateItem(int i, String str, LocalDateTime localDateTime, String str2, String str3, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, TimeCardDetailCalendarDateItem$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.date = localDateTime;
        this.dayAbbreviation = str2;
        this.dayOfMonth = str3;
        this.isSelected = z;
    }

    public TimeCardDetailCalendarDateItem(String id, LocalDateTime date, String dayAbbreviation, String dayOfMonth, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(dayAbbreviation, "dayAbbreviation");
        Intrinsics.checkNotNullParameter(dayOfMonth, "dayOfMonth");
        this.id = id;
        this.date = date;
        this.dayAbbreviation = dayAbbreviation;
        this.dayOfMonth = dayOfMonth;
        this.isSelected = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeCardDetailCalendarDateItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, LocalDateTimeSerializer.INSTANCE, self.date);
        output.encodeStringElement(serialDesc, 2, self.dayAbbreviation);
        output.encodeStringElement(serialDesc, 3, self.dayOfMonth);
        output.encodeBooleanElement(serialDesc, 4, self.isSelected);
    }

    public final String getId() {
        return this.id;
    }

    public final LocalDateTime getDate() {
        return this.date;
    }

    public final String getDayAbbreviation() {
        return this.dayAbbreviation;
    }

    public final String getDayOfMonth() {
        return this.dayOfMonth;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    /* JADX INFO: compiled from: TimeCardDetailCalendarDateItem.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailCalendarDateItem$Companion;", "", "<init>", "()V", "dayAbbreviationFrom", "", "dayOfWeek", "Lkotlinx/datetime/DayOfWeek;", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailCalendarDateItem;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: TimeCardDetailCalendarDateItem.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DayOfWeek.values().length];
                try {
                    iArr[DayOfWeek.MONDAY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DayOfWeek.TUESDAY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DayOfWeek.WEDNESDAY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DayOfWeek.THURSDAY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DayOfWeek.FRIDAY.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[DayOfWeek.SATURDAY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[DayOfWeek.SUNDAY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeCardDetailCalendarDateItem> serializer() {
            return TimeCardDetailCalendarDateItem$$serializer.INSTANCE;
        }

        public final String dayAbbreviationFrom(DayOfWeek dayOfWeek) {
            Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
            switch (WhenMappings.$EnumSwitchMapping$0[dayOfWeek.ordinal()]) {
                case 1:
                    return "Mon";
                case 2:
                    return "Tue";
                case 3:
                    return "Wed";
                case 4:
                    return "Thu";
                case 5:
                    return "Fri";
                case 6:
                    return "Sat";
                case 7:
                    return "Sun";
                default:
                    return "";
            }
        }
    }
}
