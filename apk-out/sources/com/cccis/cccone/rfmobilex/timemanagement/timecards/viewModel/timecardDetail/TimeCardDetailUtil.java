package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail;

import com.cccis.cccone.domainObjects.rfcloud.repairFacility.RepairFacility;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardAlert;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchTypeItemUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TimeCardDetailUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailUtil;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeCardDetailUtil implements KoinComponent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: TimeCardDetailUtil.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ2\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005JA\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00052\u0006\u0010\u0015\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailUtil$Companion;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "buildCalendarItems", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailCalendarDateItem;", "initialDay", "Lkotlinx/datetime/LocalDateTime;", "buildDetailModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailModel;", "homeCardModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;", "buildPunchHistoryItems", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/IPunchHistoryItem;", "punchItems", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "clockOutDateTime", "", "timecardAlerts", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardAlert;", "locationName", "buildPunchHistoryItems$timemanagement", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements KoinComponent {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // org.koin.core.component.KoinComponent
        public /* bridge */ Koin getKoin() {
            return super.getKoin();
        }

        public static /* synthetic */ List buildCalendarItems$default(Companion companion, LocalDateTime localDateTime, int i, Object obj) {
            if ((i & 1) != 0) {
                localDateTime = null;
            }
            return companion.buildCalendarItems(localDateTime);
        }

        public final List<TimeCardDetailCalendarDateItem> buildCalendarItems(LocalDateTime initialDay) {
            if (initialDay == null) {
                initialDay = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
            }
            LocalDate date = initialDay.getDate();
            IntRange intRange = new IntRange(0, 6);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                LocalDate localDateMinus = LocalDateKt.minus(date, iNextInt, (DateTimeUnit.DateBased) DateTimeUnit.INSTANCE.getDAY());
                arrayList.add(new TimeCardDetailCalendarDateItem(localDateMinus.toString(), new LocalDateTime(localDateMinus.getYear(), localDateMinus.m13650getMonth(), localDateMinus.getDay(), 0, 0, 0, 0, 96, (DefaultConstructorMarker) null), TimeCardDetailCalendarDateItem.INSTANCE.dayAbbreviationFrom(localDateMinus.m13649getDayOfWeek()), String.valueOf(localDateMinus.getDay()), iNextInt == 0));
            }
            return CollectionsKt.reversed(arrayList);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x005f  */
        public final TimeCardDetailModel buildDetailModel(TimeClockHomeCardModel homeCardModel) {
            Object next;
            boolean zBooleanValue;
            List<IPunchHistoryItem> listEmptyList;
            Intrinsics.checkNotNullParameter(homeCardModel, "homeCardModel");
            List listBuildCalendarItems$default = buildCalendarItems$default(TimeCardDetailUtil.INSTANCE, null, 1, null);
            Iterator it = listBuildCalendarItems$default.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((TimeCardDetailCalendarDateItem) next).isSelected());
            TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem = (TimeCardDetailCalendarDateItem) next;
            String clockInDateTime = homeCardModel.getClockInDateTime();
            if (clockInDateTime == null) {
                zBooleanValue = false;
            } else {
                LocalDateTime punchInDateTime = TimeClockUtil.INSTANCE.parsePunchInDateTime(clockInDateTime);
                LocalDateTime localDateTimeFromUtc = punchInDateTime != null ? LocalDateTime_ExtKt.fromUtc(punchInDateTime) : null;
                Boolean boolValueOf = localDateTimeFromUtc != null ? Boolean.valueOf(Intrinsics.areEqual(localDateTimeFromUtc.getDate(), DateTime_ExtKt.now(LocalDateTime.INSTANCE).getDate())) : null;
                if (boolValueOf != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                } else {
                    zBooleanValue = false;
                }
            }
            if (zBooleanValue) {
                listEmptyList = TimeCardDetailUtil.INSTANCE.buildPunchHistoryItems(homeCardModel.getPunchItems(), homeCardModel.getClockOutDateTime(), homeCardModel.getTimecardAlerts());
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new TimeCardDetailModel(homeCardModel.getTimeCardId(), homeCardModel.getPunchItems(), homeCardModel.getClockInDateTime(), homeCardModel.getClockOutDateTime(), listBuildCalendarItems$default, timeCardDetailCalendarDateItem, listEmptyList, (List) null, (Throwable) null, 384, (DefaultConstructorMarker) null);
        }

        public final List<IPunchHistoryItem> buildPunchHistoryItems(List<PunchTypeItem> punchItems, String clockOutDateTime, List<? extends TimecardAlert> timecardAlerts) {
            Scope rootScope;
            String name;
            Intrinsics.checkNotNullParameter(punchItems, "punchItems");
            Intrinsics.checkNotNullParameter(timecardAlerts, "timecardAlerts");
            Companion companion = this;
            Object obj = null;
            if (companion instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) companion).getScope();
            } else {
                rootScope = companion.getKoin().getScopeRegistry().getRootScope();
            }
            SharedAppViewModel sharedAppViewModel = (SharedAppViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null);
            for (Object obj2 : sharedAppViewModel.getRepairFacilities()) {
                int id = ((RepairFacility) obj2).getId();
                Integer selectedRepairFacilityId = sharedAppViewModel.getSelectedRepairFacilityId();
                if (selectedRepairFacilityId != null && id == selectedRepairFacilityId.intValue()) {
                    obj = obj2;
                    break;
                }
            }
            RepairFacility repairFacility = (RepairFacility) obj;
            if (repairFacility == null || (name = repairFacility.getName()) == null) {
                name = "";
            }
            return buildPunchHistoryItems$timemanagement(punchItems, clockOutDateTime, timecardAlerts, name);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final List<IPunchHistoryItem> buildPunchHistoryItems$timemanagement(List<PunchTypeItem> punchItems, String clockOutDateTime, List<? extends TimecardAlert> timecardAlerts, String locationName) {
            int iNextIndex;
            List list;
            boolean z;
            Intrinsics.checkNotNullParameter(punchItems, "punchItems");
            Intrinsics.checkNotNullParameter(timecardAlerts, "timecardAlerts");
            String locationName2 = locationName;
            Intrinsics.checkNotNullParameter(locationName2, "locationName");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : punchItems) {
                if (!((PunchTypeItem) obj).isVoided()) {
                    arrayList2.add(obj);
                }
            }
            List<PunchTypeItem> listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailUtil$Companion$buildPunchHistoryItems$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((PunchTypeItem) t).getPunchInDateTime(), ((PunchTypeItem) t2).getPunchInDateTime());
                }
            });
            boolean zContains = timecardAlerts.contains(TimecardAlert.MissedPunchOut);
            ListIterator listIterator = listSortedWith.listIterator(listSortedWith.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (((PunchTypeItem) listIterator.previous()).getPunchOutDateTime() == null) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            int i = iNextIndex;
            boolean z2 = false;
            int i2 = 0;
            for (PunchTypeItem punchTypeItem : listSortedWith) {
                int i3 = i2 + 1;
                boolean z3 = (punchTypeItem.getAlerts().contains(TimecardAlert.MissedPunchOut) || (zContains && i2 == i)) ? true : z2;
                Duration durationM13409boximpl = null;
                PunchHistoryAlert punchHistoryAlert = z3 ? new PunchHistoryAlert("Employee forgot to clock out of this punch.", PunchHistoryAlertSeverity.High) : null;
                if (i2 == 0) {
                    arrayList.add(new PunchHistoryItemModel("clocked_in", "Clocked In - " + PunchTypeItemUtil.Companion.getPunchDescription$default(PunchTypeItemUtil.INSTANCE, punchTypeItem, z2, 2, null), punchTypeItem, TimeClockUtil.INSTANCE.formatPunchHistoryTime(punchTypeItem.getPunchInDateTime()), TimeClockUtil.INSTANCE.formatPunchHistoryDuration(punchTypeItem), locationName2, null, punchHistoryAlert, !punchTypeItem.getSelectedRepairOrders().isEmpty(), z3));
                    list = listSortedWith;
                    z = z2 ? 1 : 0;
                } else {
                    PunchTypeItem punchTypeItem2 = (PunchTypeItem) listSortedWith.get(i2 - 1);
                    LocalDateTime punchInDateTime = TimeClockUtil.INSTANCE.parsePunchInDateTime(punchTypeItem.getPunchInDateTime());
                    String punchOutDateTime = punchTypeItem2.getPunchOutDateTime();
                    if (punchOutDateTime == null) {
                        TracerKt.getTracerX().traceError("Previous punch, has no punch out date time. This should not happen as all \"older punches\" should have punch out date time", new Exception("Previous punch, has no punch out date time. This should not happen as all \"older punches\" should have punch out date time"));
                    }
                    LocalDateTime punchInDateTime2 = TimeClockUtil.INSTANCE.parsePunchInDateTime(punchOutDateTime);
                    if (punchInDateTime != null && punchInDateTime2 != null) {
                        durationM13409boximpl = Duration.m13409boximpl(TimeZoneKt__TimeZoneJvmKt.toInstant$default(punchInDateTime, TimeZone.INSTANCE.getUTC(), (OverloadMarker) null, 2, (Object) null).m13515minusUwyO8pc(TimeZoneKt__TimeZoneJvmKt.toInstant$default(punchInDateTime2, TimeZone.INSTANCE.getUTC(), (OverloadMarker) null, 2, (Object) null)));
                    }
                    if (durationM13409boximpl != null) {
                        long rawValue = durationM13409boximpl.getRawValue();
                        Duration.Companion companion = Duration.INSTANCE;
                        list = listSortedWith;
                        if (Duration.m13410compareToLRDsOJo(rawValue, DurationKt.toDuration(1, DurationUnit.MINUTES)) > 0) {
                            z = false;
                            arrayList.add(0, new TimeGapPunchHistoryItemModel("gap_" + i2, "No punches", TimeClockUtil.INSTANCE.formatPunchHistoryTime(punchOutDateTime), TimeClockUtil.INSTANCE.formatPunchHistoryTime(punchTypeItem.getPunchInDateTime())));
                        }
                        arrayList.add(z ? 1 : 0, PunchHistoryItemModel.INSTANCE.buildItemFromPunch(punchTypeItem, punchHistoryAlert, z3));
                    } else {
                        list = listSortedWith;
                    }
                    z = false;
                    arrayList.add(z ? 1 : 0, PunchHistoryItemModel.INSTANCE.buildItemFromPunch(punchTypeItem, punchHistoryAlert, z3));
                }
                zContains = zContains;
                listSortedWith = list;
                locationName2 = locationName;
                z2 = z;
                i2 = i3;
            }
            boolean z4 = z2;
            if (clockOutDateTime != null) {
                arrayList.add(z4 ? 1 : 0, new ClockOutPunchHistoryItemModel("clocked_out", "Clocked Out", TimeClockUtil.INSTANCE.formatPunchHistoryTime(clockOutDateTime)));
            }
            return arrayList;
        }
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }
}
