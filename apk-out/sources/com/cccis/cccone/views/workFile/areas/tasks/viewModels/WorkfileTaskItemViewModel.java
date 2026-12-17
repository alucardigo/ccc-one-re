package com.cccis.cccone.views.workFile.areas.tasks.viewModels;

import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkerTaskStatus;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import com.cccis.framework.core.common.ui.ViewModel;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WorkfileTaskItemViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0017\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0002J\u0006\u0010\u001b\u001a\u00020\u0002R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasks/viewModels/WorkfileTaskItemViewModel;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "workerTask", "timeFormatProvider", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkerTask;Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "id", "", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "taskTypeName", "", "getTaskTypeName", "()Ljava/lang/String;", "isComplete", "", "()Z", "isOverdue", "isUnassigned", "statusOrAssignmentInfo", "getStatusOrAssignmentInfo", "buildStatusOrAssignmentInfo", "name", "dateString", "requireWorkerTask", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkfileTaskItemViewModel extends ViewModel<WorkerTask> {
    public static final String dateFormatPrepend = "MM/dd/yyyy ";
    private final Long id;
    private final boolean isComplete;
    private final boolean isOverdue;
    private final boolean isUnassigned;
    private final String statusOrAssignmentInfo;
    private final String taskTypeName;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkfileTaskItemViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkerTaskStatus.values().length];
            try {
                iArr[WorkerTaskStatus.Cancelled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerTaskStatus.Complete.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WorkfileTaskItemViewModel(WorkerTask workerTask, ITimeFormatProvider iTimeFormatProvider) {
        String strConvertToFriendlyDateTimeString;
        String strBuildStatusOrAssignmentInfo;
        super(workerTask);
        String strConvertToFriendlyDateTimeString2 = "";
        if (workerTask != null && iTimeFormatProvider != null) {
            this.id = workerTask.getId();
            String name = workerTask.getType().getName();
            this.taskTypeName = name == null ? "" : name;
            this.isOverdue = workerTask.isOverdue();
            this.isComplete = workerTask.isClosed();
            boolean z = workerTask.getAssignedToWorkerID() == null;
            this.isUnassigned = z;
            String assignedToWorkerName = (z || (assignedToWorkerName = workerTask.getAssignedToWorkerName()) == null) ? "" : assignedToWorkerName;
            if (workerTask.getClosedDateTime() == null) {
                strConvertToFriendlyDateTimeString = "";
            } else {
                Date closedDateTime = workerTask.getClosedDateTime();
                Intrinsics.checkNotNull(closedDateTime);
                strConvertToFriendlyDateTimeString = DateTimeUtil.convertToFriendlyDateTimeString(closedDateTime, "MM/dd/yyyy ", iTimeFormatProvider.getFormatString());
                Intrinsics.checkNotNullExpressionValue(strConvertToFriendlyDateTimeString, "convertToFriendlyDateTimeString(...)");
            }
            if (workerTask.getFinalDueDateTime() != null) {
                Date finalDueDateTime = workerTask.getFinalDueDateTime();
                Intrinsics.checkNotNull(finalDueDateTime);
                strConvertToFriendlyDateTimeString2 = DateTimeUtil.convertToFriendlyDateTimeString(finalDueDateTime, "MM/dd/yyyy ", iTimeFormatProvider.getFormatString());
                Intrinsics.checkNotNullExpressionValue(strConvertToFriendlyDateTimeString2, "convertToFriendlyDateTimeString(...)");
            }
            int i = WhenMappings.$EnumSwitchMapping$0[workerTask.getStatus().ordinal()];
            if (i == 1) {
                strBuildStatusOrAssignmentInfo = "Cancelled";
            } else if (i == 2) {
                strBuildStatusOrAssignmentInfo = buildStatusOrAssignmentInfo(assignedToWorkerName, strConvertToFriendlyDateTimeString);
            } else {
                strBuildStatusOrAssignmentInfo = buildStatusOrAssignmentInfo(assignedToWorkerName, strConvertToFriendlyDateTimeString2);
            }
            this.statusOrAssignmentInfo = strBuildStatusOrAssignmentInfo;
            return;
        }
        this.id = null;
        this.taskTypeName = "";
        this.isComplete = false;
        this.isOverdue = false;
        this.statusOrAssignmentInfo = "";
        this.isUnassigned = false;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getTaskTypeName() {
        return this.taskTypeName;
    }

    /* JADX INFO: renamed from: isComplete, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    /* JADX INFO: renamed from: isOverdue, reason: from getter */
    public final boolean getIsOverdue() {
        return this.isOverdue;
    }

    /* JADX INFO: renamed from: isUnassigned, reason: from getter */
    public final boolean getIsUnassigned() {
        return this.isUnassigned;
    }

    public final String getStatusOrAssignmentInfo() {
        return this.statusOrAssignmentInfo;
    }

    private final String buildStatusOrAssignmentInfo(String name, String dateString) {
        String str = dateString;
        if (StringsKt.isBlank(str) || StringsKt.isBlank(name)) {
            if (str.length() != 0 || name.length() <= 0) {
                return (name.length() != 0 || str.length() <= 0) ? "" : dateString;
            }
            return name;
        }
        return name + ", " + dateString;
    }

    public final WorkerTask requireWorkerTask() {
        Object objRequireNotNull = ContractUtils.requireNotNull(this.domainObject);
        Intrinsics.checkNotNullExpressionValue(objRequireNotNull, "requireNotNull(...)");
        return (WorkerTask) objRequireNotNull;
    }
}
