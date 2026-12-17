package com.cccis.cccone.p002domainobjects;

import com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel;
import com.cccis.framework.core.common.objectmodel.Identifiable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkerTask.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u000eJ\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004J\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0004\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkerTaskStatus;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "enumVal", "<init>", "(Ljava/lang/String;II)V", "getEnumVal", "()I", "Unscheduled", WorkFileRepairPlanViewModel.SCHEDULED_TEXT, "Complete", "Cancelled", "getId", "()Ljava/lang/Integer;", "toString", "", "isClosed", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WorkerTaskStatus implements Identifiable<Integer> {
    Unscheduled(1),
    Scheduled(2),
    Complete(4),
    Cancelled(8);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int enumVal;

    /* JADX INFO: compiled from: WorkerTask.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkerTaskStatus.values().length];
            try {
                iArr[WorkerTaskStatus.Unscheduled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerTaskStatus.Scheduled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkerTaskStatus.Complete.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkerTaskStatus.Cancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<WorkerTaskStatus> getEntries() {
        return $ENTRIES;
    }

    WorkerTaskStatus(int i) {
        this.enumVal = i;
    }

    public final int getEnumVal() {
        return this.enumVal;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    /* JADX INFO: renamed from: getId */
    public Integer getValue() {
        return Integer.valueOf(this.enumVal);
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "Unscheduled";
        }
        if (i == 2) {
            return WorkFileRepairPlanViewModel.SCHEDULED_TEXT;
        }
        if (i == 3) {
            return "Complete";
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return "Cancelled";
    }

    public final boolean isClosed() {
        return this == Complete || this == Cancelled;
    }
}
