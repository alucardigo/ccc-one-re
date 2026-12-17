package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import com.cccis.cccone.p002domainobjects.WorkerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WorkerTaskDto.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0001\u001a\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¨\u0006\b"}, d2 = {"toDto", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkerTaskDto;", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "toDomainObject", "tasksDiffer", "", "new", "original", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkerTaskDtoKt {
    public static final WorkerTaskDto toDto(WorkerTask workerTask) {
        Intrinsics.checkNotNullParameter(workerTask, "<this>");
        return new WorkerTaskDto(workerTask.getId(), workerTask.getRepairFacilityID(), workerTask.getAssignedToWorkerID(), workerTask.getAssignedToWorkerName(), workerTask.getStatus(), workerTask.getCreatedDateTime(), workerTask.getCreatedByUserID(), workerTask.getClosedDateTime(), workerTask.getOriginalDueDateTime(), workerTask.getFinalDueDateTime(), workerTask.getDurationMinutes(), workerTask.getComments(), workerTask.getType(), workerTask.getSource(), workerTask.getRepairOrderID(), workerTask.getRepairOrderNumber(), workerTask.getJobNumber(), workerTask.getVehicleYear(), workerTask.getVehicleMake(), workerTask.getVehicleModel());
    }

    public static final WorkerTask toDomainObject(WorkerTaskDto workerTaskDto) {
        Intrinsics.checkNotNullParameter(workerTaskDto, "<this>");
        return new WorkerTask(workerTaskDto.getId(), workerTaskDto.getRepairFacilityID(), workerTaskDto.getAssignedToWorkerID(), workerTaskDto.getAssignedToWorkerName(), workerTaskDto.getStatus(), workerTaskDto.getCreatedDateTime(), workerTaskDto.getCreatedByUserID(), workerTaskDto.getClosedDateTime(), workerTaskDto.getOriginalDueDateTime(), workerTaskDto.getFinalDueDateTime(), workerTaskDto.getDurationMinutes(), workerTaskDto.getComments(), workerTaskDto.getType(), workerTaskDto.getSource(), workerTaskDto.getRepairOrderID(), workerTaskDto.getRepairOrderNumber(), workerTaskDto.getJobNumber(), workerTaskDto.getVehicleYear(), workerTaskDto.getVehicleMake(), workerTaskDto.getVehicleModel());
    }

    public static final boolean tasksDiffer(WorkerTask workerTask, WorkerTask original) {
        Intrinsics.checkNotNullParameter(workerTask, "new");
        Intrinsics.checkNotNullParameter(original, "original");
        if (!Intrinsics.areEqual(workerTask.getType(), original.getType()) || !Intrinsics.areEqual(workerTask.getAssignedToWorkerID(), original.getAssignedToWorkerID()) || !Intrinsics.areEqual(workerTask.getAssignedToWorkerName(), original.getAssignedToWorkerName()) || workerTask.getStatus() != original.getStatus() || !Intrinsics.areEqual(workerTask.getClosedDateTime(), original.getClosedDateTime()) || !Intrinsics.areEqual(workerTask.getFinalDueDateTime(), original.getFinalDueDateTime()) || !Intrinsics.areEqual(workerTask.getCreatedByUserID(), original.getCreatedByUserID())) {
            return true;
        }
        String comments = workerTask.getComments();
        if (comments == null) {
            comments = "";
        }
        String string = StringsKt.trim((CharSequence) comments).toString();
        String comments2 = original.getComments();
        return !Intrinsics.areEqual(string, StringsKt.trim((CharSequence) (comments2 != null ? comments2 : "")).toString());
    }
}
