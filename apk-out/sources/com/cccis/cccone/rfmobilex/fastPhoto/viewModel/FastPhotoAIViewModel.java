package com.cccis.cccone.rfmobilex.fastPhoto.viewModel;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationTypeKt;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIClassifiedPhotoArtifact;
import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraModel;
import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoAIViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u0007H\u0016J\u0006\u0010\u000b\u001a\u00020\u0007J\u0016\u0010\f\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fastPhoto/viewModel/FastPhotoAIViewModel;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraViewModel;", "initialState", "Lcom/cccis/cccone/rfmobilex/fastPhoto/viewModel/FastPhotoAIModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fastPhoto/viewModel/FastPhotoAIModel;)V", "addPhoto", "", "attachment", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "onShowFusionAICamera", "onShowPhotoViewer", "updateClassifiedArtifacts", "classifiedArtifacts", "", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;", "photos"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoAIViewModel extends WorkfileFusionAICameraViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastPhotoAIViewModel(FastPhotoAIModel initialState) {
        super(FastPhotoAIViewModelKt.toWorkfileFusionAICameraModel(initialState), null, 2, null);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
    }

    public final void addPhoto(final AttachmentHeader attachment) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        updateModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fastPhoto.viewModel.FastPhotoAIViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FastPhotoAIViewModel.addPhoto$lambda$0(attachment, (WorkfileFusionAICameraModel) obj);
            }
        });
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Added Fast Photo [" + attachment.getClassification() + "]", null, 2, null);
    }

    static final WorkfileFusionAICameraModel addPhoto$lambda$0(AttachmentHeader attachmentHeader, WorkfileFusionAICameraModel current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return WorkfileFusionAICameraModel.copy$default(current, null, null, null, false, false, false, false, null, CollectionsKt.plus((Collection<? extends AttachmentHeader>) current.getAttachments(), attachmentHeader), null, false, false, false, null, null, null, null, false, false, false, false, 2096895, null);
    }

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel
    public void onShowFusionAICamera() {
        updateModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fastPhoto.viewModel.FastPhotoAIViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FastPhotoAIViewModel.onShowFusionAICamera$lambda$0((WorkfileFusionAICameraModel) obj);
            }
        });
    }

    static final WorkfileFusionAICameraModel onShowFusionAICamera$lambda$0(WorkfileFusionAICameraModel current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return WorkfileFusionAICameraModel.copy$default(current, null, null, null, false, false, true, false, null, null, null, false, false, false, null, null, null, null, false, false, false, false, 2097119, null);
    }

    public final void onShowPhotoViewer() {
        updateModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fastPhoto.viewModel.FastPhotoAIViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FastPhotoAIViewModel.onShowPhotoViewer$lambda$0((WorkfileFusionAICameraModel) obj);
            }
        });
    }

    static final WorkfileFusionAICameraModel onShowPhotoViewer$lambda$0(WorkfileFusionAICameraModel current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return WorkfileFusionAICameraModel.copy$default(current, null, null, null, false, false, false, true, null, null, null, false, false, false, null, null, null, null, false, false, false, false, 2097055, null);
    }

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel, com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    public void updateClassifiedArtifacts(List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts) {
        Intrinsics.checkNotNullParameter(classifiedArtifacts, "classifiedArtifacts");
        super.updateClassifiedArtifacts(classifiedArtifacts);
        if (getModel().getValue().isCapturingPhotos()) {
            List<FusionAIClassifiedPhotoArtifact> list = classifiedArtifacts;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FusionAIClassifiedPhotoArtifact) it.next()).getClassification().getAttachmentClassificationType());
            }
            if (arrayList.containsAll(AttachmentClassificationTypeKt.getPoiAttachmentTypes())) {
                getCameraViewModel().setIsPreviewing(false);
                getCameraViewModel().setIsRecording(false);
                getCameraViewModel().setRecordEnabled(false);
                getCameraViewModel().clearLastClassificationResult();
            }
        }
    }
}
