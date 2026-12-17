package com.cccis.cccone.views.workFile.photoViewer.controller;

import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.Vehicle_ExtKt;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.xrfmobile.app.domainObject.WorkfileAttachment_ExtKt;
import com.cccis.framework.core.common.api.Tracer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileKMPSyncUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/controller/WorkfileKMPSyncUtil;", "", "sharedWorkfileViewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "<init>", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel;Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;)V", "syncKMPVehicleData", "", "syncKMPAttachments", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileKMPSyncUtil {
    public static final int $stable = 8;
    private final SharedWorkfileViewModel sharedWorkfileViewModel;
    private final IWorkfileBusinessLogic workfileBusinessLogic;

    public WorkfileKMPSyncUtil(SharedWorkfileViewModel sharedWorkfileViewModel, IWorkfileBusinessLogic workfileBusinessLogic) {
        Intrinsics.checkNotNullParameter(sharedWorkfileViewModel, "sharedWorkfileViewModel");
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        this.sharedWorkfileViewModel = sharedWorkfileViewModel;
        this.workfileBusinessLogic = workfileBusinessLogic;
    }

    public final void syncKMPVehicleData() {
        try {
            Vehicle vehicleFromSharedVehicle = Vehicle_ExtKt.fromSharedVehicle(new Vehicle(), this.sharedWorkfileViewModel.getModel().getValue().getVehicle());
            if (vehicleFromSharedVehicle != null) {
                this.workfileBusinessLogic.updateVehicleInfo(vehicleFromSharedVehicle, false);
            }
            Tracer.traceDebug("WorkfileKMPSyncUtil: Successfully synced vehicle data", new Object[0]);
        } catch (Exception e) {
            Tracer.traceError(e, "WorkfileKMPSyncUtil: Failed to sync KMP vehicle data to native workfile", new Object[0]);
        }
    }

    public final void syncKMPAttachments() {
        try {
            List<AttachmentHeader> attachments = this.sharedWorkfileViewModel.getModel().getValue().getAttachments();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(attachments, 10));
            Iterator<T> it = attachments.iterator();
            while (it.hasNext()) {
                arrayList.add(WorkfileAttachment_ExtKt.toWorkFileAttachment((AttachmentHeader) it.next()));
            }
            this.workfileBusinessLogic.updateAttachments(arrayList);
            Tracer.traceDebug("WorkfileKMPSyncUtil: Successfully synced attachment data", new Object[0]);
        } catch (Exception e) {
            Tracer.traceError(e, "WorkfileKMPSyncUtil: Failed to sync KMP attachments to native workfile", new Object[0]);
        }
    }
}
