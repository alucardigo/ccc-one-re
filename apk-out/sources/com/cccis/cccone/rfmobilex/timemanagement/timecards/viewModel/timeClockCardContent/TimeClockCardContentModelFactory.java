package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchStatus;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ServerClock;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchTypeItemUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.uuid.Uuid;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: TimeClockCardContentModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockCardContentModelFactory;", "", "<init>", "()V", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockCardContentModelFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: TimeClockCardContentModelFactory.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u0011J\"\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00170\u0016¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockCardContentModelFactory$Companion;", "", "<init>", "()V", "buildContentModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "baseModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;", "nextPunchTypeItem", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "previousPunchTypeItem", "clockedOutDateTime", "", "errorType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentModelErrorType;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "buildViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentViewModelBase;", "contentModel", "onModelUpdated", "Lkotlin/Function1;", "", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: TimeClockCardContentModelFactory.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;
            public static final /* synthetic */ int[] $EnumSwitchMapping$2;

            static {
                int[] iArr = new int[TimeClockContentModelErrorType.values().length];
                try {
                    iArr[TimeClockContentModelErrorType.TimeCardError.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TimeClockContentModelErrorType.GeofenceError.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TimeClockContentModelErrorType.OutOfGeofenceArea.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TimeClockContentModelErrorType.OutsideProductionHours.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[TimeClockContentModelErrorType.NoProductionHoursAvailable.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[TimeClockContentModelErrorType.LocationError.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[PunchType.values().length];
                try {
                    iArr2[PunchType.Break.ordinal()] = 1;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$1 = iArr2;
                int[] iArr3 = new int[PunchStatus.values().length];
                try {
                    iArr3[PunchStatus.ClockedIn.ordinal()] = 1;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr3[PunchStatus.OnBreak.ordinal()] = 2;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr3[PunchStatus.ClockedOut.ordinal()] = 3;
                } catch (NoSuchFieldError unused10) {
                }
                $EnumSwitchMapping$2 = iArr3;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ ITimeClockContentBaseModel buildContentModel$default(Companion companion, TimeClockHomeCardModel timeClockHomeCardModel, PunchTypeItem punchTypeItem, PunchTypeItem punchTypeItem2, String str, TimeClockContentModelErrorType timeClockContentModelErrorType, Exception exc, int i, Object obj) {
            if ((i & 16) != 0) {
                timeClockContentModelErrorType = null;
            }
            if ((i & 32) != 0) {
                exc = null;
            }
            return companion.buildContentModel(timeClockHomeCardModel, punchTypeItem, punchTypeItem2, str, timeClockContentModelErrorType, exc);
        }

        public final ITimeClockContentBaseModel buildContentModel(TimeClockHomeCardModel baseModel, PunchTypeItem nextPunchTypeItem, PunchTypeItem previousPunchTypeItem, String clockedOutDateTime, TimeClockContentModelErrorType errorType, Exception exception) {
            PunchStatus punchStatus;
            if (errorType != null) {
                switch (WhenMappings.$EnumSwitchMapping$0[errorType.ordinal()]) {
                    case 1:
                    case 2:
                        return new TimeClockErrorContentModel(Uuid.INSTANCE.random().toString(), null, "Unable to load Time Clock", "Please try again.", "REFRESH", exception, 2, null);
                    case 3:
                        return new TimeClockGeofenceErrorContentModel(Uuid.INSTANCE.random().toString(), null, "OUTSIDE GEOFENCE", "Move into the approved work area to punch.", "REFRESH", TimeClockContentModelErrorType.OutOfGeofenceArea, null, 66, null);
                    case 4:
                        return new TimeClockGeofenceErrorContentModel(Uuid.INSTANCE.random().toString(), null, "OUTSIDE WORK HOURS", "Punching is unavailable at this time.", "REFRESH", TimeClockContentModelErrorType.OutsideProductionHours, null, 66, null);
                    case 5:
                        return new TimeClockGeofenceErrorContentModel(Uuid.INSTANCE.random().toString(), null, "NO WORK HOURS", "Work hours are not configured for this shop location.", "REFRESH", TimeClockContentModelErrorType.NoProductionHoursAvailable, null, 66, null);
                    case 6:
                        return new TimeClockGeofenceErrorContentModel(Uuid.INSTANCE.random().toString(), null, "LOCATION DISABLED", "Turn on Location Access in device settings to punch.", "SETUP LOCATION ACCESS", TimeClockContentModelErrorType.LocationError, exception, 2, null);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            if (baseModel == null) {
                return new TimeClockErrorContentModel(Uuid.INSTANCE.random().toString(), null, null, null, null, null, 62, null);
            }
            PunchType type = nextPunchTypeItem != null ? nextPunchTypeItem.getType() : null;
            int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
            if (i == -1) {
                punchStatus = PunchStatus.ClockedOut;
            } else if (i == 1) {
                punchStatus = PunchStatus.OnBreak;
            } else {
                punchStatus = PunchStatus.ClockedIn;
            }
            int i2 = WhenMappings.$EnumSwitchMapping$2[punchStatus.ordinal()];
            if (i2 == 1) {
                if (nextPunchTypeItem == null) {
                    return new ClockedOutContentModel(Uuid.INSTANCE.random().toString(), "ClockedOut", TimeClockUtil.INSTANCE.formattedTotalHours(baseModel.getTotalHoursInSeconds()), TimeClockUtil.Companion.clockedOutFormattedDateTime$default(TimeClockUtil.INSTANCE, null, 1, null));
                }
                LocalDateTime punchInDateTime = TimeClockUtil.INSTANCE.parsePunchInDateTime(nextPunchTypeItem.getPunchInDateTime());
                if (punchInDateTime == null) {
                    punchInDateTime = ServerClock.INSTANCE.nowUtc();
                }
                long jCoerceAtLeast = RangesKt.coerceAtLeast(TimeClockUtil.INSTANCE.getDifferenceInSeconds(punchInDateTime, ServerClock.INSTANCE.nowUtc()), 0L);
                String string = Uuid.INSTANCE.random().toString();
                Long timeCardId = baseModel.getTimeCardId();
                long jLongValue = timeCardId != null ? timeCardId.longValue() : 0L;
                String punchDescription$default = PunchTypeItemUtil.Companion.getPunchDescription$default(PunchTypeItemUtil.INSTANCE, nextPunchTypeItem, false, 2, null);
                String str = TimeClockUtil.INSTANCE.formattedTotalHours(Long.valueOf(jCoerceAtLeast));
                List<PunchTypeItem> punchItems = baseModel.getPunchItems();
                Long totalHoursInSeconds = baseModel.getTotalHoursInSeconds();
                long jLongValue2 = totalHoursInSeconds != null ? totalHoursInSeconds.longValue() : 0L;
                TimeClockRingModel.Companion companion = TimeClockRingModel.INSTANCE;
                List<PunchTypeItem> punchItems2 = baseModel.getPunchItems();
                Long totalHoursInSeconds2 = baseModel.getTotalHoursInSeconds();
                return new ClockedInContentModel(string, "ClockedIn", jLongValue, nextPunchTypeItem, punchDescription$default, str, jLongValue2, 0L, punchItems, companion.fromPunches(punchItems2, totalHoursInSeconds2 != null ? totalHoursInSeconds2.longValue() : 0L), 128, (DefaultConstructorMarker) null);
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ActiveClockedOutContentModel.Companion companion2 = ActiveClockedOutContentModel.INSTANCE;
                String str2 = TimeClockUtil.INSTANCE.formattedTotalHours(baseModel.getTotalHoursInSeconds());
                Long workedHoursInSeconds = baseModel.getWorkedHoursInSeconds();
                double dLongValue = (workedHoursInSeconds != null ? workedHoursInSeconds.longValue() : 0L) / 3600.0d;
                Long paidBreakHoursInSeconds = baseModel.getPaidBreakHoursInSeconds();
                double dLongValue2 = (paidBreakHoursInSeconds != null ? paidBreakHoursInSeconds.longValue() : 0L) / 3600.0d;
                Long unpaidBreakHoursInSeconds = baseModel.getUnpaidBreakHoursInSeconds();
                return companion2.create("ActiveClockedOut", str2, dLongValue, dLongValue2, (unpaidBreakHoursInSeconds != null ? unpaidBreakHoursInSeconds.longValue() : 0L) / 3600.0d, clockedOutDateTime);
            }
            if (nextPunchTypeItem == null) {
                return new ClockedOutContentModel(Uuid.INSTANCE.random().toString(), "ClockedOut", TimeClockUtil.INSTANCE.formattedTotalHours(baseModel.getTotalHoursInSeconds()), TimeClockUtil.Companion.clockedOutFormattedDateTime$default(TimeClockUtil.INSTANCE, null, 1, null));
            }
            Long breakDurationInSeconds = nextPunchTypeItem.getBreakDurationInSeconds();
            long jLongValue3 = breakDurationInSeconds != null ? breakDurationInSeconds.longValue() : 0L;
            String string2 = Uuid.INSTANCE.random().toString();
            Long timeCardId2 = baseModel.getTimeCardId();
            long jLongValue4 = timeCardId2 != null ? timeCardId2.longValue() : 0L;
            String str3 = TimeClockUtil.INSTANCE.formattedBreakTimerText(jLongValue3);
            String str4 = TimeClockUtil.INSTANCE.formattedBreakDurationText(jLongValue3);
            LocalDateTime punchInDateTime2 = TimeClockUtil.INSTANCE.parsePunchInDateTime(nextPunchTypeItem.getPunchInDateTime());
            if (punchInDateTime2 == null) {
                punchInDateTime2 = ServerClock.INSTANCE.nowUtc();
            }
            return new OnBreakContentModel(string2, "OnBreak", jLongValue4, nextPunchTypeItem, previousPunchTypeItem, str3, str4, false, jLongValue3, jLongValue3, 0L, 0L, 0.0d, punchInDateTime2, 7168, (DefaultConstructorMarker) null);
        }

        public final TimeClockContentViewModelBase buildViewModel(ITimeClockContentBaseModel contentModel, Function1<? super ITimeClockContentBaseModel, Unit> onModelUpdated) {
            Intrinsics.checkNotNullParameter(contentModel, "contentModel");
            Intrinsics.checkNotNullParameter(onModelUpdated, "onModelUpdated");
            if (contentModel instanceof ClockedInContentModel) {
                return new ClockedInContentViewModel((ClockedInContentModel) contentModel, onModelUpdated);
            }
            if (contentModel instanceof OnBreakContentModel) {
                return new OnBreakContentViewModel((OnBreakContentModel) contentModel, onModelUpdated);
            }
            if (contentModel instanceof ClockedOutContentModel) {
                return new ClockedOutContentViewModel((ClockedOutContentModel) contentModel, onModelUpdated);
            }
            if (contentModel instanceof ActiveClockedOutContentModel) {
                return new ActiveClockedOutContentViewModel((ActiveClockedOutContentModel) contentModel, onModelUpdated);
            }
            if (contentModel instanceof TimeClockErrorContentModel) {
                return new TimeClockErrorContentViewModel((TimeClockErrorContentModel) contentModel);
            }
            if (contentModel instanceof TimeClockGeofenceErrorContentModel) {
                return new TimeClockGeofenceErrorContentViewModel((TimeClockGeofenceErrorContentModel) contentModel);
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
