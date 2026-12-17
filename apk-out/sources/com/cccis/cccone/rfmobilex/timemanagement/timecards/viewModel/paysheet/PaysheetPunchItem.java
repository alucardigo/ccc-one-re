package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.paysheet;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponseRepairOrder;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchTypeItemUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetTimecardModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015JL\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006&"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetPunchItem;", "", "punchId", "", "allocatedTo", "", "laborType", "clockInDateTime", "clockOutDateTime", "totalHours", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getPunchId", "()J", "getAllocatedTo", "()Ljava/lang/String;", "getLaborType", "getClockInDateTime", "getClockOutDateTime", "getTotalHours", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetPunchItem;", "equals", "", "other", "hashCode", "", "toString", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaysheetPunchItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String allocatedTo;
    private final String clockInDateTime;
    private final String clockOutDateTime;
    private final String laborType;
    private final long punchId;
    private final Double totalHours;

    public static /* synthetic */ PaysheetPunchItem copy$default(PaysheetPunchItem paysheetPunchItem, long j, String str, String str2, String str3, String str4, Double d, int i, Object obj) {
        if ((i & 1) != 0) {
            j = paysheetPunchItem.punchId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = paysheetPunchItem.allocatedTo;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = paysheetPunchItem.laborType;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = paysheetPunchItem.clockInDateTime;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = paysheetPunchItem.clockOutDateTime;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            d = paysheetPunchItem.totalHours;
        }
        return paysheetPunchItem.copy(j2, str5, str6, str7, str8, d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPunchId() {
        return this.punchId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAllocatedTo() {
        return this.allocatedTo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLaborType() {
        return this.laborType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClockInDateTime() {
        return this.clockInDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getTotalHours() {
        return this.totalHours;
    }

    public final PaysheetPunchItem copy(long punchId, String allocatedTo, String laborType, String clockInDateTime, String clockOutDateTime, Double totalHours) {
        Intrinsics.checkNotNullParameter(allocatedTo, "allocatedTo");
        Intrinsics.checkNotNullParameter(laborType, "laborType");
        Intrinsics.checkNotNullParameter(clockInDateTime, "clockInDateTime");
        Intrinsics.checkNotNullParameter(clockOutDateTime, "clockOutDateTime");
        return new PaysheetPunchItem(punchId, allocatedTo, laborType, clockInDateTime, clockOutDateTime, totalHours);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaysheetPunchItem)) {
            return false;
        }
        PaysheetPunchItem paysheetPunchItem = (PaysheetPunchItem) other;
        return this.punchId == paysheetPunchItem.punchId && Intrinsics.areEqual(this.allocatedTo, paysheetPunchItem.allocatedTo) && Intrinsics.areEqual(this.laborType, paysheetPunchItem.laborType) && Intrinsics.areEqual(this.clockInDateTime, paysheetPunchItem.clockInDateTime) && Intrinsics.areEqual(this.clockOutDateTime, paysheetPunchItem.clockOutDateTime) && Intrinsics.areEqual((Object) this.totalHours, (Object) paysheetPunchItem.totalHours);
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.punchId) * 31) + this.allocatedTo.hashCode()) * 31) + this.laborType.hashCode()) * 31) + this.clockInDateTime.hashCode()) * 31) + this.clockOutDateTime.hashCode()) * 31;
        Double d = this.totalHours;
        return iHashCode + (d == null ? 0 : d.hashCode());
    }

    public String toString() {
        return "PaysheetPunchItem(punchId=" + this.punchId + ", allocatedTo=" + this.allocatedTo + ", laborType=" + this.laborType + ", clockInDateTime=" + this.clockInDateTime + ", clockOutDateTime=" + this.clockOutDateTime + ", totalHours=" + this.totalHours + ")";
    }

    public PaysheetPunchItem(long j, String allocatedTo, String laborType, String clockInDateTime, String clockOutDateTime, Double d) {
        Intrinsics.checkNotNullParameter(allocatedTo, "allocatedTo");
        Intrinsics.checkNotNullParameter(laborType, "laborType");
        Intrinsics.checkNotNullParameter(clockInDateTime, "clockInDateTime");
        Intrinsics.checkNotNullParameter(clockOutDateTime, "clockOutDateTime");
        this.punchId = j;
        this.allocatedTo = allocatedTo;
        this.laborType = laborType;
        this.clockInDateTime = clockInDateTime;
        this.clockOutDateTime = clockOutDateTime;
        this.totalHours = d;
    }

    public final long getPunchId() {
        return this.punchId;
    }

    public final String getAllocatedTo() {
        return this.allocatedTo;
    }

    public final String getLaborType() {
        return this.laborType;
    }

    public final String getClockInDateTime() {
        return this.clockInDateTime;
    }

    public final String getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    public final Double getTotalHours() {
        return this.totalHours;
    }

    /* JADX INFO: compiled from: PaysheetTimecardModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetPunchItem$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetPunchItem;", "punch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunch;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PaysheetPunchItem create(TimecardPunch punch) {
            String paysheetTimeCardDateTime;
            String laborAccountName;
            Intrinsics.checkNotNullParameter(punch, "punch");
            long timecardPunchId = punch.getTimecardPunchId();
            String punchDescription = PunchTypeItemUtil.INSTANCE.getPunchDescription(punch);
            TimecardResponseRepairOrder timecardResponseRepairOrder = (TimecardResponseRepairOrder) CollectionsKt.firstOrNull((List) punch.getRepairOrders());
            String str = (timecardResponseRepairOrder == null || (laborAccountName = timecardResponseRepairOrder.getLaborAccountName()) == null) ? "--" : laborAccountName;
            String paysheetTimeCardDateTime2 = TimeClockUtil.INSTANCE.formatPaysheetTimeCardDateTime(punch.getPunchInDateTime());
            String punchOutDateTime = punch.getPunchOutDateTime();
            return new PaysheetPunchItem(timecardPunchId, punchDescription, str, paysheetTimeCardDateTime2, (punchOutDateTime == null || (paysheetTimeCardDateTime = TimeClockUtil.INSTANCE.formatPaysheetTimeCardDateTime(punchOutDateTime)) == null) ? "--" : paysheetTimeCardDateTime, punch.getHours());
        }
    }
}
