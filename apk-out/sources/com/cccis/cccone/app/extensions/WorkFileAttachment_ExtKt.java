package com.cccis.cccone.app.extensions;

import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkFileAttachment+Ext.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isVehiclePhoto", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkFileAttachment_ExtKt {
    public static final boolean isVehiclePhoto(WorkFileAttachment workFileAttachment) {
        Intrinsics.checkNotNullParameter(workFileAttachment, "<this>");
        return workFileAttachment.classification == AttachmentClassificationType.VinNumber || workFileAttachment.classification == AttachmentClassificationType.Odometer || workFileAttachment.classification == AttachmentClassificationType.LicensePlate || workFileAttachment.classification == AttachmentClassificationType.Exterior || workFileAttachment.classification == AttachmentClassificationType.Interior || workFileAttachment.classification == AttachmentClassificationType.OilChangeSticker || workFileAttachment.classification == AttachmentClassificationType.HeadRests || workFileAttachment.classification == AttachmentClassificationType.NamePlate || workFileAttachment.classification == AttachmentClassificationType.Fuel || workFileAttachment.classification == AttachmentClassificationType.DashPlate;
    }
}
