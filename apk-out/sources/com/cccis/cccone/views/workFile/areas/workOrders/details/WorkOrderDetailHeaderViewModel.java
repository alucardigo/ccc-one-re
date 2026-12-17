package com.cccis.cccone.views.workFile.areas.workOrders.details;

import androidx.lifecycle.ViewModel;
import com.cccis.cccone.p002domainobjects.TeamType;
import com.cccis.cccone.p002domainobjects.WagePayType;
import com.cccis.cccone.p002domainobjects.WorkOrdersKt;
import com.cccis.cccone.p002domainobjects.WorkerType;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkOrderDetailItemViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailHeaderViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailItem;", "shouldShowAssignedHours", "", "showLaborAsUnits", "workerType", "", "teamType", "payType", "<init>", "(ZZILjava/lang/Integer;Ljava/lang/Integer;)V", "getShouldShowAssignedHours", "()Z", "getShowLaborAsUnits", "getWorkerType", "()I", "getTeamType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPayType", "hoursDisplayText", "", "getHoursDisplayText", "()Ljava/lang/String;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetailHeaderViewModel extends ViewModel implements WorkOrderDetailItem {
    private static final String HOURS_DISPLAY_TEXT = "HRS";
    private static final String UNITS_DISPLAY_TEXT = "UNITS";
    private final String hoursDisplayText;
    private final Integer payType;
    private final boolean shouldShowAssignedHours;
    private final boolean showLaborAsUnits;
    private final Integer teamType;
    private final int workerType;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkOrderDetailItemViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkerType.values().length];
            try {
                iArr[WorkerType.Worker.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerType.Team.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    public WorkOrderDetailHeaderViewModel(boolean z, boolean z2, int i, Integer num, Integer num2) {
        this.shouldShowAssignedHours = z;
        this.showLaborAsUnits = z2;
        this.workerType = i;
        this.teamType = num;
        this.payType = num2;
        String str = HOURS_DISPLAY_TEXT;
        if (z2) {
            WorkerType workerTypeAsWorkerType = WorkOrdersKt.asWorkerType(i);
            int i2 = workerTypeAsWorkerType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[workerTypeAsWorkerType.ordinal()];
            if (i2 == 1) {
                if ((num2 != null ? WorkOrdersKt.asWagePayType(num2.intValue()) : null) == WagePayType.FlatRateCommission) {
                    str = UNITS_DISPLAY_TEXT;
                }
            } else if (i2 == 2) {
                if ((num != null ? WorkOrdersKt.asTeamType(num.intValue()) : null) != TeamType.HourlyEmployees) {
                    str = UNITS_DISPLAY_TEXT;
                }
            }
        }
        this.hoursDisplayText = str;
    }

    public final boolean getShouldShowAssignedHours() {
        return this.shouldShowAssignedHours;
    }

    public final boolean getShowLaborAsUnits() {
        return this.showLaborAsUnits;
    }

    public final int getWorkerType() {
        return this.workerType;
    }

    public final Integer getTeamType() {
        return this.teamType;
    }

    public final Integer getPayType() {
        return this.payType;
    }

    public final String getHoursDisplayText() {
        return this.hoursDisplayText;
    }
}
