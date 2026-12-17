package com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GeofencePunchApplicabilityType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetGeofenceSettingsByWorkerResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetTimeCardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.LocationGeofenceSetting;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ProductionHours;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchCategoryType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchLaborAccount;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResult;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.RepairEligibilityResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunchCategory;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunchCategoryResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.PastTimeCardWithinWindowException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: TimecardFixtures.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u001cR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/TimecardFixtures;", "", "<init>", "()V", "timecard", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetTimeCardResponse;", "scenario", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/mock/TimecardScenario;", "now", "Lkotlinx/datetime/LocalDateTime;", "workCategories", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategory;", "breakCategories", "punchCategories", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategoryResponse;", "type", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchCategoryType;", "repairEligibility", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/RepairEligibilityResponse;", "roSearch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchResponse;", "geofenceSettings", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;", "repairFacilityId", "", "insideGeofence", "punchInResponse", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInResponse;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimecardFixtures {
    public static final TimecardFixtures INSTANCE = new TimecardFixtures();
    private static final List<TimecardPunchCategory> workCategories = CollectionsKt.listOf((Object[]) new TimecardPunchCategory[]{new TimecardPunchCategory(1, "General Work", true, null), new TimecardPunchCategory(4, "Training", true, null), new TimecardPunchCategory(5, "Unpaid Meeting", false, null)});
    private static final List<TimecardPunchCategory> breakCategories = CollectionsKt.listOf((Object[]) new TimecardPunchCategory[]{new TimecardPunchCategory(2, "Paid Break", true, 900L), new TimecardPunchCategory(3, "Unpaid Break", false, 1800L), new TimecardPunchCategory(6, "Flexible Break", false, null)});

    /* JADX INFO: compiled from: TimecardFixtures.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TimecardScenario.values().length];
            try {
                iArr[TimecardScenario.CLOCKED_OUT_ZERO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimecardScenario.CLOCKED_IN_WORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimecardScenario.CLOCKED_IN_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimecardScenario.CLOCKED_IN_SINGLE_RO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TimecardScenario.CLOCKED_IN_MULTI_RO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TimecardScenario.CLOCKED_IN_MULTI_RO_OVER_12H.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TimecardScenario.ON_BREAK_PAID.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TimecardScenario.ON_BREAK_UNPAID.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[TimecardScenario.ON_BREAK_APPROACHING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[TimecardScenario.ON_BREAK_AT_LIMIT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[TimecardScenario.ON_BREAK_OVER_LIMIT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[TimecardScenario.ACTIVE_CLOCKED_OUT_SUMMARY.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[TimecardScenario.DETAIL_FULL_DAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[TimecardScenario.DETAIL_ALERTS_AND_NOTES.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[TimecardScenario.DETAIL_INCONSISTENT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[TimecardScenario.ERROR.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[TimecardScenario.PAST_TIMECARD_FORGOT_CLOCKOUT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[TimecardScenario.PAST_TIMECARD_WITHIN_8H.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PunchCategoryType.values().length];
            try {
                iArr2[PunchCategoryType.WorkTime.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[PunchCategoryType.BreakTime.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private TimecardFixtures() {
    }

    public final GetTimeCardResponse timecard(TimecardScenario scenario, LocalDateTime now) throws Exception {
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Intrinsics.checkNotNullParameter(now, "now");
        switch (WhenMappings.$EnumSwitchMapping$0[scenario.ordinal()]) {
            case 1:
                return new GetTimeCardResponse((TimecardResponse) null, false, 2, (DefaultConstructorMarker) null);
            case 2:
                return new GetTimeCardResponse(TimecardFixturesKt.clockedInWork(now), false, 2, (DefaultConstructorMarker) null);
            case 3:
                return new GetTimeCardResponse(TimecardFixturesKt.clockedInTeam(now), false, 2, (DefaultConstructorMarker) null);
            case 4:
                return new GetTimeCardResponse(TimecardFixturesKt.clockedInRepairOrders(now, 1, 47), false, 2, (DefaultConstructorMarker) null);
            case 5:
                return new GetTimeCardResponse(TimecardFixturesKt.clockedInRepairOrders(now, 3, 47), false, 2, (DefaultConstructorMarker) null);
            case 6:
                return new GetTimeCardResponse(TimecardFixturesKt.clockedInRepairOrders(now, 3, 780), false, 2, (DefaultConstructorMarker) null);
            case 7:
                return new GetTimeCardResponse(TimecardFixturesKt.onBreak(now, true, 5, 15), false, 2, (DefaultConstructorMarker) null);
            case 8:
                return new GetTimeCardResponse(TimecardFixturesKt.onBreak(now, false, 10, 30), false, 2, (DefaultConstructorMarker) null);
            case 9:
                return new GetTimeCardResponse(TimecardFixturesKt.onBreak(now, true, 13, 15), false, 2, (DefaultConstructorMarker) null);
            case 10:
                return new GetTimeCardResponse(TimecardFixturesKt.onBreak(now, true, 15, 15), false, 2, (DefaultConstructorMarker) null);
            case 11:
                return new GetTimeCardResponse(TimecardFixturesKt.onBreak(now, true, 25, 15), false, 2, (DefaultConstructorMarker) null);
            case 12:
                return new GetTimeCardResponse(TimecardFixturesKt.activeClockedOutSummary(now), false, 2, (DefaultConstructorMarker) null);
            case 13:
                return new GetTimeCardResponse(TimecardFixturesKt.detailFullDay(now), false, 2, (DefaultConstructorMarker) null);
            case 14:
                return new GetTimeCardResponse(TimecardFixturesKt.detailAlertsAndNotes(now), false, 2, (DefaultConstructorMarker) null);
            case 15:
                return new GetTimeCardResponse(TimecardFixturesKt.detailInconsistent(now), false, 2, (DefaultConstructorMarker) null);
            case 16:
                throw new Exception("Mock timecard error (TimecardScenario.ERROR)");
            case 17:
                return new GetTimeCardResponse(null, true);
            case 18:
                throw new PastTimeCardWithinWindowException("Mock: worker has an open timecard from the previous day but is still within 8 hours window", null, 2, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final TimecardPunchCategoryResponse punchCategories(PunchCategoryType type) {
        List<TimecardPunchCategory> list;
        Intrinsics.checkNotNullParameter(type, "type");
        int i = WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i == 1) {
            list = workCategories;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            list = breakCategories;
        }
        return new TimecardPunchCategoryResponse(list);
    }

    public final RepairEligibilityResponse repairEligibility() {
        ArrayList arrayList = new ArrayList(10);
        int i = 0;
        while (i < 10) {
            i++;
            arrayList.add(new EligibleTeam(i, "Mock Team " + i));
        }
        return new RepairEligibilityResponse(true, false, false, (List) arrayList, 6, (DefaultConstructorMarker) null);
    }

    public final ROSearchResponse roSearch() {
        List listListOf;
        ArrayList arrayList = new ArrayList(17);
        int i = 0;
        while (i < 17) {
            int i2 = i + 1;
            long j = ((long) i2) + 91000;
            String str = "RO-" + j;
            String str2 = "HAT-" + i2;
            String str3 = "Mock Owner " + i2;
            String str4 = "1MOCKVIN" + StringsKt.padStart(String.valueOf(i2), 8, '0');
            Integer numValueOf = Integer.valueOf((i % 6) + 2020);
            int i3 = i % 2;
            String str5 = i3 == 0 ? "Ford" : "Toyota";
            String str6 = i3 == 0 ? "F-150" : "Camry";
            String str7 = "MOCK" + i2;
            if (i == 0) {
                listListOf = CollectionsKt.listOf((Object[]) new ROSearchLaborAccount[]{new ROSearchLaborAccount(101, "Body Labor"), new ROSearchLaborAccount(102, "Frame Labor"), new ROSearchLaborAccount(103, "Structural Labor")});
            } else {
                listListOf = CollectionsKt.listOf(new ROSearchLaborAccount((i2 * 100) + 1, "Mock Labor " + i2));
            }
            arrayList.add(new ROSearchResult(j, str, (String) null, str2, (String) null, str3, str4, numValueOf, str5, str6, str7, (String) null, (String) null, (Double) null, "Alex Writer", listListOf, i3 == 0, 14352, (DefaultConstructorMarker) null));
            i = i2;
        }
        return new ROSearchResponse(arrayList);
    }

    public final GetGeofenceSettingsByWorkerResponse geofenceSettings(int repairFacilityId) {
        return new GetGeofenceSettingsByWorkerResponse(repairFacilityId, CollectionsKt.emptyList(), new ProductionHours(true, "00:00", "23:59", true, "00:00", "23:59", true, "00:00", "23:59", true, "00:00", "23:59", true, "00:00", "23:59", true, "00:00", "23:59", true, "00:00", "23:59"), (List) null, 8, (DefaultConstructorMarker) null);
    }

    public final GetGeofenceSettingsByWorkerResponse insideGeofence(int repairFacilityId) {
        return GetGeofenceSettingsByWorkerResponse.copy$default(geofenceSettings(repairFacilityId), 0, CollectionsKt.listOf(new LocationGeofenceSetting(GeofencePunchApplicabilityType.AllPunches, "Mock Repair Facility", "Deterministic mock fence", 500, 41.8781d, -87.6298d)), null, null, 13, null);
    }

    public final PunchInResponse punchInResponse() {
        return new PunchInResponse(90001L, 90000L);
    }
}
