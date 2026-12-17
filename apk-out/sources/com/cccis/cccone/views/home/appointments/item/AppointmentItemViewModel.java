package com.cccis.cccone.views.home.appointments.item;

import com.cccis.cccone.p002domainobjects.CalendarEvent;
import com.cccis.cccone.p002domainobjects.CalendarRepairOrderInfo;
import com.cccis.cccone.p002domainobjects.CalendarWorkerTask;
import com.cccis.cccone.p002domainobjects.CustomerVisitStageType;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import io.ktor.sse.ServerSentEventKt;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppointmentItemViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u00103\u001a\u00020\tJ\u0006\u00104\u001a\u000205J\u0010\u00106\u001a\u00020$2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u00107\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u00108\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u00109\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000bR\u0011\u0010\u001a\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000bR\u0011\u0010\u001c\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000bR\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006;"}, d2 = {"Lcom/cccis/cccone/views/home/appointments/item/AppointmentItemViewModel;", "Lcom/cccis/cccone/views/home/appointments/item/IAppointmentItemViewModel;", "event", "Lcom/cccis/cccone/domainobjects/CalendarEvent;", "<init>", "(Lcom/cccis/cccone/domainobjects/CalendarEvent;)V", "getEvent", "()Lcom/cccis/cccone/domainobjects/CalendarEvent;", "displayText", "", "getDisplayText", "()Ljava/lang/String;", "setDisplayText", "(Ljava/lang/String;)V", "duration", "", "getDuration", "()I", "type", "Lcom/cccis/cccone/views/home/appointments/item/CalendarEventType;", "getType", "()Lcom/cccis/cccone/views/home/appointments/item/CalendarEventType;", "name", "getName", "insuranceCompanyName", "getInsuranceCompanyName", "vehicleInfo", "getVehicleInfo", "description", "getDescription", "roId", "", "getRoId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "canLaunchWorkfile", "", "getCanLaunchWorkfile", "()Z", "startTimeDateUTC", "Ljava/util/Date;", "startTimeDate", "endDate", "getEndDate", "()Ljava/util/Date;", "timeFormatter", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "getTimeFormatter", "()Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "setTimeFormatter", "(Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "startTimeString", "progress", "", "shouldCustomerVisitStage", "composeDescription", "composeVehicle", "composeName", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppointmentItemViewModel implements IAppointmentItemViewModel {
    private final boolean canLaunchWorkfile;
    private final String description;
    private String displayText;
    private final int duration;
    private final CalendarEvent event;
    private final String insuranceCompanyName;
    private final String name;
    private final Long roId;
    private final Date startTimeDate;
    private final Date startTimeDateUTC;

    @Inject
    public ITimeFormatProvider timeFormatter;
    private final CalendarEventType type;
    private final String vehicleInfo;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AppointmentItemViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CalendarEventType.values().length];
            try {
                iArr[CalendarEventType.WorkerTask.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AppointmentItemViewModel(CalendarEvent event) {
        CalendarRepairOrderInfo repairOrderInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
        this.displayText = "";
        this.duration = event.getDurationMinutes();
        this.type = CalendarEventType.INSTANCE.of(event.getEventType());
        this.name = composeName(event);
        CalendarWorkerTask workerTask = event.getWorkerTask();
        Long lValueOf = null;
        this.insuranceCompanyName = workerTask != null ? workerTask.getInsuranceCompanyName() : null;
        this.vehicleInfo = composeVehicle(event);
        this.description = composeDescription(event);
        CalendarWorkerTask workerTask2 = event.getWorkerTask();
        if (workerTask2 != null && (repairOrderInfo = workerTask2.getRepairOrderInfo()) != null) {
            lValueOf = Long.valueOf(repairOrderInfo.getRepairOrderID());
        }
        this.roId = lValueOf;
        this.canLaunchWorkfile = shouldCustomerVisitStage(event);
        Date startDateTime = event.getStartDateTime();
        if (startDateTime == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.startTimeDateUTC = startDateTime;
        this.startTimeDate = INSTANCE.convertToLocalDate(startDateTime);
    }

    public final CalendarEvent getEvent() {
        return this.event;
    }

    @Override // com.cccis.cccone.views.home.appointments.item.IAppointmentItemViewModel
    public String getDisplayText() {
        return this.displayText;
    }

    public void setDisplayText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayText = str;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final CalendarEventType getType() {
        return this.type;
    }

    public final String getName() {
        return this.name;
    }

    public final String getInsuranceCompanyName() {
        return this.insuranceCompanyName;
    }

    public final String getVehicleInfo() {
        return this.vehicleInfo;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Long getRoId() {
        return this.roId;
    }

    public final boolean getCanLaunchWorkfile() {
        return this.canLaunchWorkfile;
    }

    private final Date getEndDate() {
        return new Date(this.startTimeDate.getTime() + ((long) (this.duration * 60000)));
    }

    public final ITimeFormatProvider getTimeFormatter() {
        ITimeFormatProvider iTimeFormatProvider = this.timeFormatter;
        if (iTimeFormatProvider != null) {
            return iTimeFormatProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timeFormatter");
        return null;
    }

    public final void setTimeFormatter(ITimeFormatProvider iTimeFormatProvider) {
        Intrinsics.checkNotNullParameter(iTimeFormatProvider, "<set-?>");
        this.timeFormatter = iTimeFormatProvider;
    }

    public final String startTimeString() {
        String strConvertToString = DateTimeUtil.convertToString(this.startTimeDate, getTimeFormatter().getFormatString());
        return strConvertToString == null ? "" : strConvertToString;
    }

    public final double progress() {
        if (this.duration == 0) {
            return 0.0d;
        }
        Date date = new Date();
        if (date.compareTo(this.startTimeDate) <= 0) {
            return 0.0d;
        }
        if (date.compareTo(getEndDate()) >= 0) {
            return 1.0d;
        }
        return DateTimeUtil.millisBetween(date, this.startTimeDate) / ((double) (this.duration * 60000));
    }

    private final boolean shouldCustomerVisitStage(CalendarEvent event) {
        CalendarRepairOrderInfo repairOrderInfo;
        CalendarWorkerTask workerTask = event.getWorkerTask();
        int customerVisitStageID = (workerTask == null || (repairOrderInfo = workerTask.getRepairOrderInfo()) == null) ? 0 : repairOrderInfo.getCustomerVisitStageID();
        Integer value = CustomerVisitStageType.CUSTOMER_VISIT_STAGE_OPPORTUNITY.getValue();
        if (value != null && customerVisitStageID == value.intValue()) {
            return true;
        }
        Integer value2 = CustomerVisitStageType.CUSTOMER_VISIT_STAGE_REPAIR_ORDER.getValue();
        return value2 != null && customerVisitStageID == value2.intValue();
    }

    private final String composeDescription(CalendarEvent event) {
        int i;
        StringBuilder sb;
        CalendarWorkerTask workerTask;
        com.cccis.cccone.p002domainobjects.CalendarWorkerTaskType taskType;
        Integer workerTaskTypeDefinitionID;
        String strName = null;
        if (WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()] == 1 && (workerTask = event.getWorkerTask()) != null && (taskType = workerTask.getTaskType()) != null && (workerTaskTypeDefinitionID = taskType.getWorkerTaskTypeDefinitionID()) != null) {
            strName = CalendarWorkerTaskType.INSTANCE.of(workerTaskTypeDefinitionID.intValue()).name();
        }
        if (strName == null || !(!StringsKt.isBlank(strName))) {
            i = this.duration;
            sb = new StringBuilder();
        } else {
            i = this.duration;
            sb = new StringBuilder();
            sb.append(strName);
            sb.append(", ");
        }
        sb.append(i);
        sb.append(" mins");
        return sb.toString();
    }

    private final String composeVehicle(CalendarEvent event) {
        String makeCode;
        String model;
        CalendarRepairOrderInfo repairOrderInfo;
        CalendarRepairOrderInfo repairOrderInfo2;
        CalendarRepairOrderInfo repairOrderInfo3;
        CalendarWorkerTask workerTask = event.getWorkerTask();
        Object objValueOf = (workerTask == null || (repairOrderInfo3 = workerTask.getRepairOrderInfo()) == null) ? "0" : Integer.valueOf(repairOrderInfo3.getVehicleYear());
        CalendarWorkerTask workerTask2 = event.getWorkerTask();
        if (workerTask2 == null || (repairOrderInfo2 = workerTask2.getRepairOrderInfo()) == null || (makeCode = repairOrderInfo2.getMakeCode()) == null) {
            makeCode = "";
        }
        CalendarWorkerTask workerTask3 = event.getWorkerTask();
        if (workerTask3 == null || (repairOrderInfo = workerTask3.getRepairOrderInfo()) == null || (model = repairOrderInfo.getModel()) == null) {
            model = "";
        }
        String str = objValueOf + ServerSentEventKt.SPACE + makeCode + ServerSentEventKt.SPACE + model;
        return !Intrinsics.areEqual(StringsKt.trim((CharSequence) str).toString(), "0") ? str : "";
    }

    private final String composeName(CalendarEvent event) {
        String ownerCompanyName;
        String ownerFirstName;
        String str;
        String str2;
        CalendarRepairOrderInfo repairOrderInfo;
        String ownerLastName;
        CalendarRepairOrderInfo repairOrderInfo2;
        CalendarRepairOrderInfo repairOrderInfo3;
        CalendarWorkerTask workerTask = event.getWorkerTask();
        String str3 = "";
        if (workerTask == null || (repairOrderInfo3 = workerTask.getRepairOrderInfo()) == null || (ownerCompanyName = repairOrderInfo3.getOwnerCompanyName()) == null) {
            ownerCompanyName = "";
        }
        CalendarWorkerTask workerTask2 = event.getWorkerTask();
        if (workerTask2 == null || (repairOrderInfo2 = workerTask2.getRepairOrderInfo()) == null || (ownerFirstName = repairOrderInfo2.getOwnerFirstName()) == null) {
            ownerFirstName = "";
        }
        if (ownerFirstName.length() > 0) {
            str = ownerFirstName.charAt(0) + ".";
        } else {
            str = "";
        }
        CalendarWorkerTask workerTask3 = event.getWorkerTask();
        if (workerTask3 != null && (repairOrderInfo = workerTask3.getRepairOrderInfo()) != null && (ownerLastName = repairOrderInfo.getOwnerLastName()) != null) {
            str3 = ownerLastName;
        }
        if (ownerFirstName.length() + str3.length() > 28) {
            str2 = str + ServerSentEventKt.SPACE + str3;
        } else {
            str2 = ownerFirstName + ServerSentEventKt.SPACE + str3;
        }
        String string = StringsKt.trim((CharSequence) str2).toString();
        if (this.type == CalendarEventType.EstimatorTime) {
            return event.getEstimatorTimeType();
        }
        return !StringsKt.isBlank(ownerCompanyName) ? ownerCompanyName : string;
    }

    /* JADX INFO: compiled from: AppointmentItemViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/home/appointments/item/AppointmentItemViewModel$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/home/appointments/item/AppointmentItemViewModel;", "event", "Lcom/cccis/cccone/domainobjects/CalendarEvent;", "convertToLocalDate", "Ljava/util/Date;", "startTimeDateUTC", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AppointmentItemViewModel create(CalendarEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            return new AppointmentItemViewModel(event);
        }

        public final Date convertToLocalDate(Date startTimeDateUTC) {
            Intrinsics.checkNotNullParameter(startTimeDateUTC, "startTimeDateUTC");
            Calendar calendar = Calendar.getInstance();
            TimeZone timeZone = TimeZone.getDefault();
            calendar.setTimeInMillis(startTimeDateUTC.getTime());
            calendar.add(14, timeZone.getOffset(calendar.getTimeInMillis()));
            Date time = calendar.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
            return time;
        }
    }
}
