package com.cccis.cccone.rfmobilex.workfilecommon.camera;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraMode;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Instant;

/* JADX INFO: compiled from: WorkfileFusionAICameraModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraModelFactory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraModel;", "cameraMode", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "selectedAttachmentType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "isChecklistPhotoCapture", "", "isRetakeMode", "allowMultiPhotoCapture", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileFusionAICameraModelFactory {
    public static /* synthetic */ WorkfileFusionAICameraModel createInstance$default(WorkfileFusionAICameraModelFactory workfileFusionAICameraModelFactory, FusionAICameraMode fusionAICameraMode, List list, AttachmentClassificationType attachmentClassificationType, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 4) != 0) {
            attachmentClassificationType = null;
        }
        AttachmentClassificationType attachmentClassificationType2 = attachmentClassificationType;
        boolean z4 = (i & 8) != 0 ? false : z;
        boolean z5 = (i & 16) != 0 ? false : z2;
        if ((i & 32) != 0) {
            z3 = true;
        }
        return workfileFusionAICameraModelFactory.createInstance(fusionAICameraMode, list, attachmentClassificationType2, z4, z5, z3);
    }

    public final WorkfileFusionAICameraModel createInstance(FusionAICameraMode cameraMode, List<AttachmentHeader> attachments, AttachmentClassificationType selectedAttachmentType, boolean isChecklistPhotoCapture, boolean isRetakeMode, boolean allowMultiPhotoCapture) {
        Intrinsics.checkNotNullParameter(cameraMode, "cameraMode");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        return new WorkfileFusionAICameraModel((String) null, (String) null, cameraMode, isRetakeMode, false, true, false, (SharedWorkfilePhotoViewerModel) null, (List) attachments, selectedAttachmentType, false, false, false, (String) null, (Instant) null, (List) null, (List) null, isChecklistPhotoCapture, allowMultiPhotoCapture, false, false, 1703123, (DefaultConstructorMarker) null);
    }
}
