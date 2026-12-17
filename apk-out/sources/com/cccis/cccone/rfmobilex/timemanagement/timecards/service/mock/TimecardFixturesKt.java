package com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock;

import androidx.core.app.NotificationCompat;
import androidx.window.core.layout.WindowSizeClass;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PayStatus;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchSource;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchStatus;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchVoidReasonType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardAlert;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponseRepairOrder;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponseTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.WagePayType;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessorKt;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import external.sdk.pendo.io.mozilla.javascript.Context;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.datetime.InstantKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;

/* JADX INFO: compiled from: TimecardFixtures.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0001H\u0000\u001aÍ\u0001\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\b2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0002\u0010&\u001a\u0089\u0001\u0010'\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010,\u001a\u00020\u00042\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010/2\n\b\u0002\u00102\u001a\u0004\u0018\u00010/2\b\b\u0002\u00103\u001a\u0002042\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\bH\u0002¢\u0006\u0002\u00105\u001a\u0010\u00106\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a\u0010\u00107\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a \u00108\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00109\u001a\u00020\u00012\u0006\u0010:\u001a\u00020\u0001H\u0002\u001a(\u0010;\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010<\u001a\u00020\"2\u0006\u0010:\u001a\u00020\u00012\u0006\u0010=\u001a\u00020\u0001H\u0002\u001a\u0010\u0010>\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a\u0010\u0010?\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a\u0010\u0010@\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a\u0010\u0010A\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\fH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001d\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C¢\u0006\b\n\u0000\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"mockWorkerId", "", "mockRepairFacilityId", "mockWorkerName", "", "mockTimecardId", "", "mockRepairOrders", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponseRepairOrder;", "utcMinus", "now", "Lkotlinx/datetime/LocalDateTime;", "minutes", "punch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunch;", "id", "punchInDateTime", "type", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;", "paidType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PayStatus;", "punchOutDateTime", "durationSeconds", "breakAllowedDurationSeconds", "repairOrders", "teams", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponseTeam;", "punchInNote", "punchOutNote", "managerNote", "alerts", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardAlert;", "isRevised", "", "isVoided", "voidReason", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchVoidReasonType;", "(JLjava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PayStatus;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchVoidReasonType;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunch;", "timecard", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchStatus;", "punches", "clockInDateTime", "clockOutDateTime", "totalHours", "", "workedHours", "paidBreakHours", "unpaidBreakHours", "wagePayType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/WagePayType;", "(Lkotlinx/datetime/LocalDateTime;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchStatus;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/WagePayType;Ljava/util/List;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "clockedInWork", "clockedInTeam", "clockedInRepairOrders", "count", "minutesAgo", "onBreak", "paid", "allowedMinutes", "activeClockedOutSummary", "detailFullDay", "detailAlertsAndNotes", "detailInconsistent", "DEFAULT_MATRIX", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/TimecardScenario;", "getDEFAULT_MATRIX", "()Ljava/util/Map;", "timemanagement"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimecardFixturesKt {
    private static final int mockRepairFacilityId = 1;
    private static final long mockTimecardId = 90100;
    private static final int mockWorkerId = 501;
    private static final String mockWorkerName = "Mock Worker";
    private static final List<TimecardResponseRepairOrder> mockRepairOrders = CollectionsKt.listOf((Object[]) new TimecardResponseRepairOrder[]{new TimecardResponseRepairOrder(91001, "RO-91001", 101, "Body Labor"), new TimecardResponseRepairOrder(91002, "RO-91002", 201, "Paint Labor"), new TimecardResponseRepairOrder(91003, "RO-91003", 301, "Mechanical Labor")});
    private static final Map<Integer, TimecardScenario> DEFAULT_MATRIX = MapsKt.mapOf(TuplesKt.to(0, TimecardScenario.CLOCKED_IN_MULTI_RO_OVER_12H), TuplesKt.to(-1, TimecardScenario.DETAIL_FULL_DAY), TuplesKt.to(-2, TimecardScenario.DETAIL_ALERTS_AND_NOTES), TuplesKt.to(-3, TimecardScenario.ERROR), TuplesKt.to(-4, TimecardScenario.CLOCKED_OUT_ZERO), TuplesKt.to(-5, TimecardScenario.DETAIL_INCONSISTENT), TuplesKt.to(-6, TimecardScenario.ACTIVE_CLOCKED_OUT_SUMMARY));

    public static final String utcMinus(LocalDateTime now, int i) {
        Intrinsics.checkNotNullParameter(now, "now");
        return TimeZoneKt.toLocalDateTime(InstantKt.minus(TimeZoneKt__TimeZoneJvmKt.toInstant$default(LocalDateTime_ExtKt.toUtc(now), TimeZone.INSTANCE.getUTC(), (OverloadMarker) null, 2, (Object) null), i, (DateTimeUnit) DateTimeUnit.INSTANCE.getMINUTE(), (TimeZone) TimeZone.INSTANCE.getUTC()), TimeZone.INSTANCE.getUTC()).toString();
    }

    static /* synthetic */ TimecardPunch punch$default(long j, String str, PunchType punchType, PayStatus payStatus, LocalDateTime localDateTime, String str2, Long l, Long l2, List list, List list2, String str3, String str4, String str5, List list3, boolean z, boolean z2, PunchVoidReasonType punchVoidReasonType, int i, Object obj) {
        return punch(j, str, punchType, payStatus, localDateTime, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : l, (i & 128) != 0 ? null : l2, (i & 256) != 0 ? CollectionsKt.emptyList() : list, (i & 512) != 0 ? CollectionsKt.emptyList() : list2, (i & 1024) != 0 ? null : str3, (i & 2048) != 0 ? null : str4, (i & 4096) != 0 ? null : str5, (i & 8192) != 0 ? CollectionsKt.emptyList() : list3, (i & 16384) != 0 ? false : z, (32768 & i) != 0 ? false : z2, (i & 65536) != 0 ? null : punchVoidReasonType);
    }

    private static final TimecardPunch punch(long j, String str, PunchType punchType, PayStatus payStatus, LocalDateTime localDateTime, String str2, Long l, Long l2, List<TimecardResponseRepairOrder> list, List<TimecardResponseTeam> list2, String str3, String str4, String str5, List<? extends TimecardAlert> list3, boolean z, boolean z2, PunchVoidReasonType punchVoidReasonType) {
        return new TimecardPunch(j, str, str2, l, l2, l != null ? Double.valueOf(l.longValue() / 3600.0d) : null, punchType, null, null, PunchSource.Mobile, payStatus, str3, str4, str5, list3, list, list2, LocalDateTime_ExtKt.toUtc(localDateTime).toString(), 0, LocalDateTime_ExtKt.toUtc(localDateTime).toString(), 0, z, z2, punchVoidReasonType);
    }

    static /* synthetic */ TimecardResponse timecard$default(LocalDateTime localDateTime, PunchStatus punchStatus, List list, String str, String str2, Double d, Double d2, Double d3, Double d4, WagePayType wagePayType, List list2, int i, Object obj) {
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            d = null;
        }
        if ((i & 64) != 0) {
            d2 = null;
        }
        if ((i & 128) != 0) {
            d3 = null;
        }
        if ((i & 256) != 0) {
            d4 = null;
        }
        if ((i & 512) != 0) {
            wagePayType = WagePayType.Hourly;
        }
        if ((i & 1024) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return timecard(localDateTime, punchStatus, list, str, str2, d, d2, d3, d4, wagePayType, list2);
    }

    private static final TimecardResponse timecard(LocalDateTime localDateTime, PunchStatus punchStatus, List<TimecardPunch> list, String str, String str2, Double d, Double d2, Double d3, Double d4, WagePayType wagePayType, List<? extends TimecardAlert> list2) {
        return new TimecardResponse(mockTimecardId, 501, mockWorkerName, wagePayType, 1, str, str2, d, d2, d3, d4, punchStatus, punchStatus == PunchStatus.ClockedOut ? PayStatus.Paid : PayStatus.Unpaid, LocalDateTime_ExtKt.toUtc(localDateTime).toString(), 0, LocalDateTime_ExtKt.toUtc(localDateTime).toString(), 0, false, list, list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimecardResponse clockedInWork(LocalDateTime localDateTime) {
        String strUtcMinus = utcMinus(localDateTime, 47);
        return timecard$default(localDateTime, PunchStatus.ClockedIn, CollectionsKt.listOf(punch$default(90201L, strUtcMinus, PunchType.Work, PayStatus.Paid, localDateTime, null, null, null, null, null, null, null, null, null, false, false, null, 131040, null)), strUtcMinus, null, null, null, null, null, null, null, 2032, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimecardResponse clockedInTeam(LocalDateTime localDateTime) {
        String strUtcMinus = utcMinus(localDateTime, 47);
        return timecard$default(localDateTime, PunchStatus.ClockedIn, CollectionsKt.listOf(punch$default(90202L, strUtcMinus, PunchType.Repair, PayStatus.Paid, localDateTime, null, null, null, null, CollectionsKt.listOf(new TimecardResponseTeam(1, "Body Team A")), null, null, null, null, false, false, null, 130528, null)), strUtcMinus, null, null, null, null, null, null, null, 2032, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimecardResponse clockedInRepairOrders(LocalDateTime localDateTime, int i, int i2) {
        String strUtcMinus = utcMinus(localDateTime, i2);
        return timecard$default(localDateTime, PunchStatus.ClockedIn, CollectionsKt.listOf(punch$default(90203L, strUtcMinus, PunchType.Repair, PayStatus.Paid, localDateTime, null, null, null, CollectionsKt.take(mockRepairOrders, i), null, null, null, null, null, false, false, null, 130784, null)), strUtcMinus, null, null, null, null, null, null, null, 2032, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimecardResponse onBreak(LocalDateTime localDateTime, boolean z, int i, int i2) {
        String strUtcMinus = utcMinus(localDateTime, i);
        String strUtcMinus2 = utcMinus(localDateTime, i + 60);
        PunchStatus punchStatus = PunchStatus.OnBreak;
        TimecardPunch[] timecardPunchArr = new TimecardPunch[2];
        timecardPunchArr[0] = punch$default(90204L, strUtcMinus2, PunchType.Work, PayStatus.Paid, localDateTime, strUtcMinus, 3600L, null, null, null, null, null, null, null, false, false, null, 130944, null);
        timecardPunchArr[1] = punch$default(90205L, strUtcMinus, PunchType.Break, z ? PayStatus.Paid : PayStatus.Unpaid, localDateTime, null, Long.valueOf(((long) i) * 60), Long.valueOf(((long) i2) * 60), null, null, null, null, null, null, false, false, null, 130848, null);
        return timecard$default(localDateTime, punchStatus, CollectionsKt.listOf((Object[]) timecardPunchArr), strUtcMinus2, null, null, null, null, null, null, null, 2032, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimecardResponse activeClockedOutSummary(LocalDateTime localDateTime) {
        String strUtcMinus = utcMinus(localDateTime, 445);
        String strUtcMinus2 = utcMinus(localDateTime, 10);
        return timecard$default(localDateTime, PunchStatus.ClockedOut, CollectionsKt.listOf(punch$default(90206L, strUtcMinus, PunchType.Work, PayStatus.Paid, localDateTime, strUtcMinus2, 26100L, null, null, null, null, null, null, null, false, false, null, 130944, null)), strUtcMinus, strUtcMinus2, Double.valueOf(7.25d), Double.valueOf(6.5d), Double.valueOf(0.25d), Double.valueOf(0.5d), null, null, AttachmentProcessorKt.MAX_2K_PHOTO_HEIGHT, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimecardResponse detailFullDay(LocalDateTime localDateTime) {
        String strUtcMinus = utcMinus(localDateTime, 660);
        String strUtcMinus2 = utcMinus(localDateTime, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
        String strUtcMinus3 = utcMinus(localDateTime, 465);
        String strUtcMinus4 = utcMinus(localDateTime, 450);
        String strUtcMinus5 = utcMinus(localDateTime, 60);
        String strUtcMinus6 = utcMinus(localDateTime, 15);
        return timecard$default(localDateTime, PunchStatus.ClockedOut, CollectionsKt.listOf((Object[]) new TimecardPunch[]{punch$default(90301L, strUtcMinus, PunchType.Work, PayStatus.Paid, localDateTime, strUtcMinus2, 10800L, null, null, null, "Opened the shop and reviewed assignments", null, null, null, false, false, null, 129920, null), punch$default(90302L, strUtcMinus2, PunchType.Break, PayStatus.Paid, localDateTime, strUtcMinus3, 900L, 900L, null, null, null, null, null, null, false, false, null, 130816, null), punch$default(90303L, strUtcMinus4, PunchType.Repair, PayStatus.Paid, localDateTime, strUtcMinus5, 23400L, null, CollectionsKt.take(mockRepairOrders, 2), CollectionsKt.listOf(new TimecardResponseTeam(2, "Paint Team B")), null, null, null, CollectionsKt.listOf(TimecardAlert.PunchOver6Hours), false, false, null, 121984, null), punch$default(90304L, strUtcMinus5, PunchType.Repair, PayStatus.Paid, localDateTime, strUtcMinus6, 2700L, null, null, CollectionsKt.listOf(new TimecardResponseTeam(1, "Body Team A")), null, null, "End-of-day cleanup", null, false, false, null, 126336, null)}), strUtcMinus, strUtcMinus6, Double.valueOf(10.25d), Double.valueOf(10.0d), Double.valueOf(0.25d), Double.valueOf(0.0d), null, null, AttachmentProcessorKt.MAX_2K_PHOTO_HEIGHT, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimecardResponse detailAlertsAndNotes(LocalDateTime localDateTime) {
        String strUtcMinus = utcMinus(localDateTime, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
        String strUtcMinus2 = utcMinus(localDateTime, 60);
        String strUtcMinus3 = utcMinus(localDateTime, 10);
        PunchStatus punchStatus = PunchStatus.ClockedOut;
        WagePayType wagePayType = WagePayType.Salary;
        EnumEntries<TimecardAlert> entries = TimecardAlert.getEntries();
        List listListOf = CollectionsKt.listOf((Object[]) new TimecardPunch[]{punch$default(90401L, strUtcMinus, PunchType.Work, PayStatus.Paid, localDateTime, strUtcMinus2, 25200L, null, null, null, "Technician note", "Punch-out note", "Manager reviewed this punch", CollectionsKt.listOf((Object[]) new TimecardAlert[]{TimecardAlert.PunchesOver6Hours, TimecardAlert.PunchOver6Hours}), true, false, null, 99200, null), punch$default(90402L, strUtcMinus2, PunchType.Work, PayStatus.Paid, localDateTime, strUtcMinus3, 3000L, null, null, null, null, null, "Deliberately voided fixture punch", CollectionsKt.listOf(TimecardAlert.MissedPunchOut), false, true, PunchVoidReasonType.PunchCorrection, 20352, null)});
        Double dValueOf = Double.valueOf(7.83d);
        return timecard$default(localDateTime, punchStatus, listListOf, strUtcMinus, strUtcMinus3, dValueOf, dValueOf, null, null, wagePayType, entries, 384, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimecardResponse detailInconsistent(LocalDateTime localDateTime) {
        String strUtcMinus = utcMinus(localDateTime, 300);
        return timecard$default(localDateTime, PunchStatus.ClockedOut, CollectionsKt.listOf((Object[]) new TimecardPunch[]{punch$default(90501L, strUtcMinus, PunchType.Work, PayStatus.Paid, localDateTime, null, null, null, null, null, "Missing punch-out is intentional", null, null, null, false, false, null, 130016, null), punch$default(90502L, utcMinus(localDateTime, Context.VERSION_1_8), PunchType.Break, PayStatus.Paid, localDateTime, utcMinus(localDateTime, 150), 1800L, 900L, null, null, null, null, null, null, false, false, null, 130816, null), punch$default(90503L, utcMinus(localDateTime, 120), PunchType.Work, PayStatus.Paid, localDateTime, null, null, null, null, null, null, null, null, CollectionsKt.listOf(TimecardAlert.MissedPunchOut), false, false, null, 122848, null)}), strUtcMinus, null, null, null, null, null, WagePayType.FlatRate, null, 1520, null);
    }

    public static final Map<Integer, TimecardScenario> getDEFAULT_MATRIX() {
        return DEFAULT_MATRIX;
    }
}
