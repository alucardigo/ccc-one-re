package com.cccis.cccone.views.workFile.photoViewer.controller;

import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoViewerResultHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/controller/PhotoViewerResultHelper;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoViewerResultHelper {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: PhotoViewerResultHelper.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/controller/PhotoViewerResultHelper$Companion;", "", "<init>", "()V", "syncPhotoViewerStateToCurrent", "", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void syncPhotoViewerStateToCurrent(WorkFile workfile, IWorkfileBusinessLogic workfileBusinessLogic) {
            Intrinsics.checkNotNullParameter(workfile, "workfile");
            Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
            List<WorkFileAttachment> attachments = workfile.attachments;
            Intrinsics.checkNotNullExpressionValue(attachments, "attachments");
            workfileBusinessLogic.updateAttachments(attachments);
            Vehicle vehicleInfo = workfile.vehicleInfo;
            Intrinsics.checkNotNullExpressionValue(vehicleInfo, "vehicleInfo");
            IWorkfileBusinessLogic.updateVehicleInfo$default(workfileBusinessLogic, vehicleInfo, false, 2, null);
        }
    }
}
