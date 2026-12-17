package com.cccis.cccone.views.workFile.models;

import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0004¨\u0006\u0005"}, d2 = {"toWorkfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "copy", "Lcom/cccis/cccone/domainobjects/Vehicle;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileModelKt {
    public static final WorkFile toWorkfile(WorkFileModel workFileModel) {
        Intrinsics.checkNotNullParameter(workFileModel, "<this>");
        WorkFile workFile = new WorkFile();
        workFile.id = Long.valueOf(workFileModel.getId());
        workFile.repairFacilityID = workFileModel.getRepairFacilityID();
        workFile.createdDateTime = workFileModel.getCreatedDateTime();
        workFile.primaryPhotoGuid = workFileModel.getPrimaryPhotoGuid();
        workFile.jobNumber = workFileModel.getJobNumber();
        workFile.repairOrderNumber = workFileModel.getRepairOrderNumber();
        workFile.customerVisitID = workFileModel.getCustomerVisitID();
        workFile.isCommunicating = workFileModel.isCommunicating();
        workFile.isCarwiseEnabled = workFileModel.isCarwiseEnabled();
        workFile.hasQuickChatMessage = workFileModel.getHasQuickChatMessage();
        Vehicle vehicleInfo = workFileModel.getVehicleInfo();
        workFile.vehicleInfo = vehicleInfo != null ? copy(vehicleInfo) : null;
        workFile.originalVehicleJson = workFileModel.getOriginalVehicleJson();
        workFile.originalBuildSheetApplied = workFileModel.getOriginalBuildSheetApplied();
        workFile.attachments = CollectionsKt.toMutableList((Collection) workFileModel.getAttachments());
        workFile.notes = CollectionsKt.toMutableList((Collection) workFileModel.getNotes());
        workFile.repairPhases = CollectionsKt.toMutableList((Collection) workFileModel.getRepairPhases());
        workFile.sopPhases = CollectionsKt.toMutableList((Collection) workFileModel.getSopPhases());
        workFile.contacts = CollectionsKt.toMutableList((Collection) workFileModel.getContacts());
        workFile.documents = CollectionsKt.toMutableList((Collection) workFileModel.getDocuments());
        workFile.claimInfo = workFileModel.getClaimInfo();
        workFile.estimateInfo = workFileModel.getEstimateInfo();
        workFile.workerTasks = CollectionsKt.toMutableList((Collection) workFileModel.getWorkerTasks());
        workFile.status = workFileModel.getStatus();
        workFile.stage = workFileModel.getStage();
        workFile.initialStage = workFileModel.getInitialStage();
        workFile.vehicleScheduledOutDateTime = workFileModel.getVehicleScheduledOutDateTime();
        workFile.serviceWriterWorkerID = workFileModel.getServiceWriterWorkerID();
        workFile.serviceWriterDisplayName = workFileModel.getServiceWriterDisplayName();
        workFile.centralReviewStatus = workFileModel.getCentralReviewStatus();
        workFile.dashboardLightsAfter = workFileModel.getDashboardLightsAfter();
        workFile.dashboardLightsBefore = workFileModel.getDashboardLightsBefore();
        workFile.assignmentReceivedDate = workFileModel.getAssignmentReceivedDate();
        workFile.estimateSupplementNumber = workFileModel.getEstimateSupplementNumber();
        workFile.isNative = workFileModel.isNative();
        workFile.linesExist = workFileModel.getLinesExist();
        workFile.buildSheetApplied = workFileModel.getBuildSheetApplied();
        workFile.features = workFileModel.getFeatures();
        workFile.totalLossPredictionResult = workFileModel.getTotalLossPredictionResult();
        workFile.isEstimateLocked = workFileModel.isEstimateLocked();
        return workFile;
    }

    public static final Vehicle copy(Vehicle vehicle) {
        return (Vehicle) new JsonSerializer().deserialize(new JsonSerializer().serialize(vehicle), Vehicle.class);
    }
}
