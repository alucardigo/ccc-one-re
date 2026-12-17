package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationTypeKt;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.EmptyPlatformDataDetectionEngineRegistry;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.PlatformDataDetectionEngineRegistry;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import com.cccis.cccone.rfmobilex.fusionai.models.AIModelRegistry;
import com.cccis.cccone.rfmobilex.photos.util.PhotoCountMatcher;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.Tracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FusionAICameraModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012J*\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModelFactory;", "", "<init>", "()V", "photoCountMatcher", "Lcom/cccis/cccone/rfmobilex/photos/util/PhotoCountMatcher;", "createInstance", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel;", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "selectedAttachmentType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "mode", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;", "isRetakeMode", "", "platformDataDetectionEngineRegistry", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;", "buildPhotoList", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/ClassifiedPhotoCaptureState;", "types", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAICameraModelFactory {
    private final PhotoCountMatcher photoCountMatcher = new PhotoCountMatcher();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FusionAICameraModel createInstance$default(FusionAICameraModelFactory fusionAICameraModelFactory, List list, AttachmentClassificationType attachmentClassificationType, FusionAICameraMode fusionAICameraMode, boolean z, PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            attachmentClassificationType = null;
        }
        if ((i & 4) != 0) {
            fusionAICameraMode = FusionAICameraMode.AI;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            platformDataDetectionEngineRegistry = EmptyPlatformDataDetectionEngineRegistry.INSTANCE;
        }
        PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry2 = platformDataDetectionEngineRegistry;
        FusionAICameraMode fusionAICameraMode2 = fusionAICameraMode;
        return fusionAICameraModelFactory.createInstance(list, attachmentClassificationType, fusionAICameraMode2, z, platformDataDetectionEngineRegistry2);
    }

    public final FusionAICameraModel createInstance(List<AttachmentHeader> attachments, AttachmentClassificationType selectedAttachmentType, FusionAICameraMode mode, boolean isRetakeMode, PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry) {
        List listPlus;
        ClassifiedPhotoCaptureState classifiedPhotoCaptureState;
        AttachmentClassificationType classificationType;
        Object next;
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(platformDataDetectionEngineRegistry, "platformDataDetectionEngineRegistry");
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Creating FusionAICameraModel using existing attachment count of " + attachments.size() + ", isRetakeMode = " + isRetakeMode, null, 2, null);
        ArrayList arrayList = new ArrayList();
        for (AttachmentHeader attachmentHeader : attachments) {
            AttachmentClassificationType classification = (attachmentHeader.getClassification() == null || attachmentHeader.getClassification() == AttachmentClassificationType.Undefined) ? null : attachmentHeader.getClassification();
            if (classification != null) {
                arrayList.add(classification);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!isRetakeMode || selectedAttachmentType == null) {
            int iCountUndefinedAttachments = this.photoCountMatcher.countUndefinedAttachments(attachments);
            listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) buildPhotoList(attachments, AttachmentClassificationTypeKt.getPoiAttachmentTypes()), (Iterable) buildPhotoList(attachments, AttachmentClassificationTypeKt.getDamageAttachmentTypes())), (Iterable) buildPhotoList(attachments, AttachmentClassificationTypeKt.getVehicleAttachmentTypes())), (Iterable) CollectionsKt.listOf(new ClassifiedPhotoCaptureState(AttachmentClassificationType.Undefined, iCountUndefinedAttachments > 0, iCountUndefinedAttachments)));
        } else {
            int iCountMatchingAttachments = this.photoCountMatcher.countMatchingAttachments(attachments, selectedAttachmentType, selectedAttachmentType.getDisplayLabel());
            listPlus = CollectionsKt.listOf(new ClassifiedPhotoCaptureState(selectedAttachmentType, iCountMatchingAttachments > 0, iCountMatchingAttachments));
        }
        List list = listPlus;
        boolean z = mode == FusionAICameraMode.AI;
        if (mode == FusionAICameraMode.MANUAL) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ClassifiedPhotoCaptureState) next).getClassificationType() != selectedAttachmentType);
            classifiedPhotoCaptureState = (ClassifiedPhotoCaptureState) next;
        } else {
            classifiedPhotoCaptureState = null;
        }
        FusionAICameraModel fusionAICameraModel = new FusionAICameraModel(mode, null, null, null, false, false, z, false, null, null, null, null, new FusionAICameraHUDModel(false, false, (PhotoPredictionClassification) null, (PhotoPredictionClassification) null, (PhotoPredictionClassification) null, (FusionAIDetectedData) null, classifiedPhotoCaptureState, (List) arrayList2, (FusionAIInfoModel) null, (FusionAIInfoModel) null, (DistancePosition) null, list, AIModelRegistry.INSTANCE.buildModelStatusInfo(), 1855, (DefaultConstructorMarker) null), null, null, null, null, isRetakeMode, null, false, false, false, null, 8253374, null);
        fusionAICameraModel.setPlatformDataDetectionEngineRegistry$fusionai(platformDataDetectionEngineRegistry);
        Tracer tracerX = TracerKt.getTracerX();
        ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem = fusionAICameraModel.getHudModel().getActiveClassifiedPhotoCaptureItem();
        ITracer.traceDebug$default(tracerX, "Initialized FusionAICameraModel.  activeClassifiedPhotoCaptureItem = " + ((activeClassifiedPhotoCaptureItem == null || (classificationType = activeClassifiedPhotoCaptureItem.getClassificationType()) == null) ? null : classificationType.getDisplayLabel()), null, 2, null);
        return fusionAICameraModel;
    }

    private final List<ClassifiedPhotoCaptureState> buildPhotoList(List<AttachmentHeader> attachments, List<? extends AttachmentClassificationType> types) {
        List<? extends AttachmentClassificationType> list = types;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AttachmentClassificationType attachmentClassificationType : list) {
            int iCountMatchingAttachments = this.photoCountMatcher.countMatchingAttachments(attachments, attachmentClassificationType, attachmentClassificationType.getDisplayLabel());
            arrayList.add(new ClassifiedPhotoCaptureState(attachmentClassificationType, iCountMatchingAttachments > 0, iCountMatchingAttachments));
        }
        return arrayList;
    }
}
