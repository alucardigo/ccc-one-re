package com.cccis.cccone.rfmobilex.fastPhoto.viewModel;

import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FastPhotoAIViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toWorkfileFusionAICameraModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraModel;", "Lcom/cccis/cccone/rfmobilex/fastPhoto/viewModel/FastPhotoAIModel;", "photos"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoAIViewModelKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkfileFusionAICameraModel toWorkfileFusionAICameraModel(FastPhotoAIModel fastPhotoAIModel) {
        return new WorkfileFusionAICameraModel(fastPhotoAIModel.getTitle(), fastPhotoAIModel.getSubTitle(), fastPhotoAIModel.getCameraMode(), false, false, fastPhotoAIModel.isFusionAICameraShowing(), false, (SharedWorkfilePhotoViewerModel) null, (List) fastPhotoAIModel.getAttachments(), fastPhotoAIModel.getSelectedAttachmentType(), fastPhotoAIModel.getAutoCapturePhoto(), fastPhotoAIModel.isCapturingPhotos(), fastPhotoAIModel.isCaptureResultVisible(), fastPhotoAIModel.getCaptureResultMessage(), fastPhotoAIModel.getStartTime(), (List) fastPhotoAIModel.getClassifiedArtifacts(), (List) fastPhotoAIModel.getUnclassifiedArtifacts(), false, false, false, false, 1966296, (DefaultConstructorMarker) null);
    }
}
