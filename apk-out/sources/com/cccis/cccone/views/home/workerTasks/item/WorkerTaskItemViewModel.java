package com.cccis.cccone.views.home.workerTasks.item;

import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import io.ktor.sse.ServerSentEventKt;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WorkerTaskItemViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0006\u0010&\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001a\u0010\"\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017¨\u0006'"}, d2 = {"Lcom/cccis/cccone/views/home/workerTasks/item/WorkerTaskItemViewModel;", "Lcom/cccis/cccone/views/home/workerTasks/item/IWorkerTaskItemViewModel;", "task", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "searchResultItem", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkerTask;Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;)V", "getTask", "()Lcom/cccis/cccone/domainobjects/WorkerTask;", "getSearchResultItem", "()Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "timeFormatter", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "getTimeFormatter", "()Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "setTimeFormatter", "(Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "displayText", "", "getDisplayText", "()Ljava/lang/String;", "setDisplayText", "(Ljava/lang/String;)V", "id", "", "getId", "()Ljava/lang/Long;", "dueDateTime", "displayName", "getDisplayName", "roJobNumber", "getRoJobNumber", "setRoJobNumber", "vehicleDetails", "getVehicleDetails", "setVehicleDetails", "composeVehicle", "convertDueDateTime", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkerTaskItemViewModel implements IWorkerTaskItemViewModel {
    public static final int $stable = 8;
    private final String displayName;
    private String displayText;
    private String dueDateTime;
    private String roJobNumber;
    private final WorkFileSearchItemViewModel searchResultItem;
    private final WorkerTask task;

    @Inject
    public ITimeFormatProvider timeFormatter;
    private String vehicleDetails;

    public WorkerTaskItemViewModel(WorkerTask task, WorkFileSearchItemViewModel workFileSearchItemViewModel) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.task = task;
        this.searchResultItem = workFileSearchItemViewModel;
        this.displayText = "";
        this.dueDateTime = "No Due Date";
        this.displayName = task.getType().getName();
        this.vehicleDetails = composeVehicle(task);
    }

    public final WorkerTask getTask() {
        return this.task;
    }

    public final WorkFileSearchItemViewModel getSearchResultItem() {
        return this.searchResultItem;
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

    @Override // com.cccis.cccone.views.home.workerTasks.item.IWorkerTaskItemViewModel
    public String getDisplayText() {
        return this.displayText;
    }

    public void setDisplayText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayText = str;
    }

    @Override // com.cccis.cccone.views.home.workerTasks.item.IWorkerTaskItemViewModel
    public Long getId() {
        return this.task.getId();
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getRoJobNumber() {
        return this.roJobNumber;
    }

    public final void setRoJobNumber(String str) {
        this.roJobNumber = str;
    }

    public final String getVehicleDetails() {
        return this.vehicleDetails;
    }

    public final void setVehicleDetails(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vehicleDetails = str;
    }

    private final String composeVehicle(WorkerTask task) {
        WorkFileSearchItemViewModel workFileSearchItemViewModel = this.searchResultItem;
        if (workFileSearchItemViewModel != null) {
            this.roJobNumber = workFileSearchItemViewModel.jobNumber;
            Object vehicleYear = task.getVehicleYear();
            if (vehicleYear == null) {
                vehicleYear = "0";
            }
            String vehicleMake = task.getVehicleMake();
            if (vehicleMake == null) {
                vehicleMake = "";
            }
            String vehicleModel = task.getVehicleModel();
            if (vehicleModel == null) {
                vehicleModel = "";
            }
            String str = vehicleYear + ServerSentEventKt.SPACE + vehicleMake + ServerSentEventKt.SPACE + vehicleModel;
            return !Intrinsics.areEqual(StringsKt.trim((CharSequence) str).toString(), "0") ? str : "";
        }
        return "No workfile";
    }

    public final String convertDueDateTime() {
        Date finalDueDateTime = this.task.getFinalDueDateTime();
        if (finalDueDateTime != null) {
            String strConvertToFriendlyDateTimeString = DateTimeUtil.convertToFriendlyDateTimeString(finalDueDateTime, "MM/dd/yyyy ", getTimeFormatter().getFormatString());
            Intrinsics.checkNotNullExpressionValue(strConvertToFriendlyDateTimeString, "convertToFriendlyDateTimeString(...)");
            this.dueDateTime = strConvertToFriendlyDateTimeString;
        }
        return this.dueDateTime;
    }
}
