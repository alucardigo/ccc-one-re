package com.cccis.cccone.views.workFile.areas.workOrders;

import com.cccis.cccone.p002domainobjects.LaborHours;
import com.cccis.cccone.p002domainobjects.LaborType;
import com.cccis.cccone.p002domainobjects.WagePayType;
import com.cccis.cccone.p002domainobjects.WorkOrder;
import com.cccis.cccone.p002domainobjects.WorkOrdersKt;
import com.cccis.cccone.p002domainobjects.WorkerType;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010+\u001a\u00020\u001a2\b\u0010,\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0002\u0010-J\u000e\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001fR\u0012\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\"R\u000e\u0010#\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u0004\u0018\u00010\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010%R\u0012\u0010&\u001a\u0004\u0018\u00010\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010%R\u0016\u0010'\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0016\u0010)\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001c¨\u00063"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrderViewModel;", "", "workOrder", "Lcom/cccis/cccone/domainobjects/WorkOrder;", "showAssignedHours", "", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkOrder;Z)V", "typesDisplayString", "", "getTypesDisplayString", "()Ljava/lang/String;", "setTypesDisplayString", "(Ljava/lang/String;)V", "hoursDisplayString", "getHoursDisplayString", "setHoursDisplayString", "workerName", "getWorkerName", "setWorkerName", "laborAssignmentId", "", "progressVisible", "getProgressVisible", "()Z", "progress", "", "getProgress", "()I", "isLastInList", "setLastInList", "(Z)V", "percentageClocked", "", "Ljava/lang/Double;", "workerType", "teamType", "Ljava/lang/Integer;", "payType", "progressTintRes", "getProgressTintRes", "hoursTextColor", "getHoursTextColor", "getPercentProgress", "percent", "(Ljava/lang/Double;)I", "loadWorkOrderDetails", "", "commandHandler", "Lcom/cccis/cccone/views/workFile/areas/workOrders/IWorkOrdersCommandHandler;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderViewModel {
    private String hoursDisplayString;
    private final int hoursTextColor;
    private boolean isLastInList;
    private final long laborAssignmentId;
    private final Integer payType;
    private Double percentageClocked;
    private final int progress;
    private final int progressTintRes;
    private final boolean progressVisible;
    private final boolean showAssignedHours;
    private final Integer teamType;
    private String typesDisplayString;
    private String workerName;
    private final int workerType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public WorkOrderViewModel(WorkOrder workOrder, boolean z) {
        boolean zIsHourly;
        Double clockedHoursTotal;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(workOrder, "workOrder");
        this.showAssignedHours = z;
        String str = "";
        this.typesDisplayString = "";
        this.hoursDisplayString = "";
        this.workerName = workOrder.getWorkerName();
        this.laborAssignmentId = workOrder.getLaborAssignmentId();
        this.workerType = workOrder.getWorkerType();
        this.teamType = workOrder.getTeamType();
        this.payType = workOrder.getPayType();
        Companion companion = INSTANCE;
        this.typesDisplayString = companion.getLaborTypesDisplayString(workOrder.getHoursBreakdown());
        try {
            zIsHourly = companion.isHourly(Integer.valueOf(workOrder.getWorkerType()), workOrder.getPayType());
        } catch (WorkOrderBusinessLogicException e) {
            Tracer.traceError(e, "WorkOrderViewModel isHourly error", new Object[0]);
            zIsHourly = false;
        }
        Double assignedHoursTotal = workOrder.getAssignedHoursTotal();
        String strValueOf = String.valueOf(assignedHoursTotal != null ? assignedHoursTotal.doubleValue() : 0.0d);
        Double clockedHoursTotal2 = workOrder.getClockedHoursTotal();
        String strValueOf2 = String.valueOf(clockedHoursTotal2 != null ? clockedHoursTotal2.doubleValue() : 0.0d);
        boolean z2 = this.showAssignedHours;
        if (zIsHourly) {
            if (z2) {
                sb = new StringBuilder("Clocked: ");
                sb.append(strValueOf2);
                sb.append(" / ");
                sb.append(strValueOf);
            } else {
                sb = new StringBuilder("Clocked: ");
                sb.append(strValueOf2);
            }
            this.hoursDisplayString = sb.toString();
            if (this.showAssignedHours) {
                this.percentageClocked = Double.valueOf(INSTANCE.getProgress(workOrder.getAssignedHoursTotal(), workOrder.getClockedHoursTotal()));
            }
        } else {
            if (z2) {
                str = "Assigned: " + strValueOf;
            }
            this.hoursDisplayString = str;
        }
        Double d = this.percentageClocked;
        boolean z3 = d != null && d.doubleValue() > 1.0d;
        Double assignedHoursTotal2 = workOrder.getAssignedHoursTotal();
        boolean z4 = assignedHoursTotal2 != null && assignedHoursTotal2.doubleValue() < 0.0d && (clockedHoursTotal = workOrder.getClockedHoursTotal()) != null && Double.compare(clockedHoursTotal.doubleValue(), 0.0d) == 1;
        this.hoursTextColor = (z3 || z4) ? WorkOrderViewModelKt.HOURS_COLOR_OVERCLOCKED : WorkOrderViewModelKt.HOURS_COLOR_NORMAL;
        this.progressTintRes = (z3 || z4) ? WorkOrderViewModelKt.PROGRESS_COLOR_OVERCLOCKED : WorkOrderViewModelKt.PROGRESS_COLOR_NORMAL;
        Double d2 = this.percentageClocked;
        this.progressVisible = d2 != null;
        this.progress = z4 ? 100 : getPercentProgress(d2);
    }

    public final String getTypesDisplayString() {
        return this.typesDisplayString;
    }

    public final void setTypesDisplayString(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.typesDisplayString = str;
    }

    public final String getHoursDisplayString() {
        return this.hoursDisplayString;
    }

    public final void setHoursDisplayString(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hoursDisplayString = str;
    }

    public final String getWorkerName() {
        return this.workerName;
    }

    public final void setWorkerName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.workerName = str;
    }

    public final boolean getProgressVisible() {
        return this.progressVisible;
    }

    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: isLastInList, reason: from getter */
    public final boolean getIsLastInList() {
        return this.isLastInList;
    }

    public final void setLastInList(boolean z) {
        this.isLastInList = z;
    }

    public final int getProgressTintRes() {
        return this.progressTintRes;
    }

    public final int getHoursTextColor() {
        return this.hoursTextColor;
    }

    private final int getPercentProgress(Double percent) {
        double dDoubleValue = 0.0d;
        if (percent != null) {
            double dDoubleValue2 = percent.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                dDoubleValue = percent.doubleValue();
            } else if (percent.doubleValue() < 0.0d || percent.doubleValue() > 1.0d) {
                dDoubleValue = 1.0d;
            }
        }
        return (int) (dDoubleValue * 100.0d);
    }

    public final void loadWorkOrderDetails(IWorkOrdersCommandHandler commandHandler) {
        Intrinsics.checkNotNullParameter(commandHandler, "commandHandler");
        commandHandler.loadWorkOrderDetails(this.laborAssignmentId, this.workerName, this.showAssignedHours, this.workerType, this.teamType, this.payType);
    }

    /* JADX INFO: compiled from: WorkOrderViewModel.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001f\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrderViewModel$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrderViewModel;", "workOrder", "Lcom/cccis/cccone/domainobjects/WorkOrder;", "showAssignedHours", "", "isHourly", "workerTypeRaw", "", "payTypeRaw", "(Ljava/lang/Integer;Ljava/lang/Integer;)Z", "getProgress", "", "assignedHours", "clockedHours", "(Ljava/lang/Double;Ljava/lang/Double;)D", "getLaborTypesDisplayString", "", "hours", "", "Lcom/cccis/cccone/domainobjects/LaborHours;", "NameAndHours", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: WorkOrderViewModel.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
                int[] iArr2 = new int[LaborType.values().length];
                try {
                    iArr2[LaborType.UserDefined.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[LaborType.UserDefined1.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[LaborType.UserDefined2.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[LaborType.UserDefined3.ordinal()] = 4;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[LaborType.UserDefined4.ordinal()] = 5;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WorkOrderViewModel create(WorkOrder workOrder, boolean showAssignedHours) {
            Intrinsics.checkNotNullParameter(workOrder, "workOrder");
            return new WorkOrderViewModel(workOrder, showAssignedHours);
        }

        public final boolean isHourly(Integer workerTypeRaw, Integer payTypeRaw) throws WorkOrderBusinessLogicException {
            WorkerType workerTypeAsWorkerType;
            WagePayType wagePayTypeAsWagePayType;
            if (workerTypeRaw != null && (workerTypeAsWorkerType = WorkOrdersKt.asWorkerType(workerTypeRaw.intValue())) != null) {
                int i = WhenMappings.$EnumSwitchMapping$0[workerTypeAsWorkerType.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        return false;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (payTypeRaw != null && (wagePayTypeAsWagePayType = WorkOrdersKt.asWagePayType(payTypeRaw.intValue())) != null) {
                    return wagePayTypeAsWagePayType == WagePayType.Hourly;
                }
                throw new WorkOrderBusinessLogicException("Unable to determine the pay type for a worker. Pay type raw value " + payTypeRaw);
            }
            throw new WorkOrderBusinessLogicException("Unable to determine if it is a worker or team based on the raw (workerType) value of " + workerTypeRaw);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0019  */
        /* JADX WARN: Code duplicated, block: B:18:0x0030  */
        public final double getProgress(Double assignedHours, Double clockedHours) {
            double dDoubleValue;
            double dDoubleValue2;
            if (clockedHours == null) {
                dDoubleValue = 0.0d;
            } else {
                if (clockedHours.doubleValue() <= 0.0d) {
                    clockedHours = null;
                }
                if (clockedHours != null) {
                    dDoubleValue = clockedHours.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
            }
            if (assignedHours == null) {
                dDoubleValue2 = 1.1d;
            } else {
                if (assignedHours.doubleValue() <= 0.0d) {
                    assignedHours = null;
                }
                if (assignedHours != null) {
                    dDoubleValue2 = assignedHours.doubleValue();
                } else {
                    dDoubleValue2 = 1.1d;
                }
            }
            return dDoubleValue / dDoubleValue2;
        }

        /* JADX INFO: compiled from: WorkOrderViewModel.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrderViewModel$Companion$NameAndHours;", "", "name", "", "hours", "", "<init>", "(Ljava/lang/String;D)V", "getName", "()Ljava/lang/String;", "getHours", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class NameAndHours {
            public static final int $stable = 0;
            private final double hours;
            private final String name;

            public static /* synthetic */ NameAndHours copy$default(NameAndHours nameAndHours, String str, double d, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = nameAndHours.name;
                }
                if ((i & 2) != 0) {
                    d = nameAndHours.hours;
                }
                return nameAndHours.copy(str, d);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final double getHours() {
                return this.hours;
            }

            public final NameAndHours copy(String name, double hours) {
                Intrinsics.checkNotNullParameter(name, "name");
                return new NameAndHours(name, hours);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NameAndHours)) {
                    return false;
                }
                NameAndHours nameAndHours = (NameAndHours) other;
                return Intrinsics.areEqual(this.name, nameAndHours.name) && Double.compare(this.hours, nameAndHours.hours) == 0;
            }

            public int hashCode() {
                return (this.name.hashCode() * 31) + Double.hashCode(this.hours);
            }

            public String toString() {
                return "NameAndHours(name=" + this.name + ", hours=" + this.hours + ")";
            }

            public NameAndHours(String name, double d) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.name = name;
                this.hours = d;
            }

            public final double getHours() {
                return this.hours;
            }

            public final String getName() {
                return this.name;
            }
        }

        public final String getLaborTypesDisplayString(List<LaborHours> hours) {
            Intrinsics.checkNotNullParameter(hours, "hours");
            List listMapMutable = CollectionExtensionsKt.mapMutable(hours, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrderViewModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WorkOrderViewModel.Companion.getLaborTypesDisplayString$lambda$0((LaborHours) obj);
                }
            });
            CollectionsKt.sortWith(listMapMutable, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrderViewModel$Companion$$ExternalSyntheticLambda1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return WorkOrderViewModel.Companion.getLaborTypesDisplayString$lambda$1$0((WorkOrderViewModel.Companion.NameAndHours) obj, (WorkOrderViewModel.Companion.NameAndHours) obj2);
                }
            });
            if (listMapMutable.size() <= 1) {
                return listMapMutable.size() == 1 ? ((NameAndHours) listMapMutable.get(0)).getName() : "";
            }
            List listSubList = listMapMutable.subList(0, 2);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSubList, 10));
            Iterator it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList.add(((NameAndHours) it.next()).getName());
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrderViewModel$Companion$getLaborTypesDisplayString$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    String lowerCase = ((String) t).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String lowerCase2 = ((String) t2).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                }
            }), ", ", null, null, 0, null, null, 62, null);
            if (listMapMutable.size() <= 2) {
                return strJoinToString$default;
            }
            return strJoinToString$default + "...";
        }

        static final NameAndHours getLaborTypesDisplayString$lambda$0(LaborHours laborHours) {
            String accountName;
            int i;
            Intrinsics.checkNotNullParameter(laborHours, "laborHours");
            Integer laborType = laborHours.getLaborType();
            LaborType laborTypeAsLaborType = laborType != null ? WorkOrdersKt.asLaborType(laborType.intValue()) : null;
            if (laborTypeAsLaborType == null || (i = WhenMappings.$EnumSwitchMapping$1[laborTypeAsLaborType.ordinal()]) == 1 || i == 2 || i == 3 || i == 4 || i == 5) {
                accountName = laborHours.getAccountName();
            } else {
                accountName = laborTypeAsLaborType.getDescription();
            }
            Double assignedHours = laborHours.getAssignedHours();
            return new NameAndHours(accountName, assignedHours != null ? assignedHours.doubleValue() : 0.0d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int getLaborTypesDisplayString$lambda$1$0(NameAndHours nameAndHours, NameAndHours nameAndHours2) {
            if (nameAndHours.getHours() == nameAndHours2.getHours()) {
                String lowerCase = nameAndHours.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = nameAndHours2.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return lowerCase.compareTo(lowerCase2);
            }
            return Double.compare(nameAndHours2.getHours(), nameAndHours.getHours());
        }
    }
}
