package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 N2\u00020\u0001:\u0002MNB£\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000e\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019B¥\u0001\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0018\u0010\u001eJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u0010<\u001a\u00020\u0014HÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\f0\u000eHÆ\u0003J\t\u0010>\u001a\u00020\u0017HÆ\u0003J¥\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0014\u0010@\u001a\u00020\u00032\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010B\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010C\u001a\u00020DHÖ\u0081\u0004J%\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00002\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0001¢\u0006\u0002\bLR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u001fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u0006O"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraHUDModel;", "", "isCameraGridVisible", "", "isDistanceIndicatorVisible", "activePredictionClassification", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "latestPredictionClassification", "detectorHintClassification", "detectedData", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIDetectedData;", "activeClassifiedPhotoCaptureItem", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/ClassifiedPhotoCaptureState;", "capturedClassifications", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "primaryDisplayInfo", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIInfoModel;", "secondaryDisplayInfo", "distancePosition", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/DistancePosition;", "photoCaptureList", "modelStatusInfo", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIModelStatusInfo;", "<init>", "(ZZLcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIDetectedData;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/ClassifiedPhotoCaptureState;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIInfoModel;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIInfoModel;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/DistancePosition;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIModelStatusInfo;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZZLcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIDetectedData;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/ClassifiedPhotoCaptureState;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIInfoModel;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIInfoModel;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/DistancePosition;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIModelStatusInfo;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "()Z", "getActivePredictionClassification", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "getLatestPredictionClassification", "getDetectorHintClassification", "getDetectedData", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIDetectedData;", "getActiveClassifiedPhotoCaptureItem", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/ClassifiedPhotoCaptureState;", "getCapturedClassifications", "()Ljava/util/List;", "getPrimaryDisplayInfo", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIInfoModel;", "getSecondaryDisplayInfo", "getDistancePosition", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/DistancePosition;", "getPhotoCaptureList", "getModelStatusInfo", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIModelStatusInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAICameraHUDModel {
    private final ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem;
    private final PhotoPredictionClassification activePredictionClassification;
    private final List<AttachmentClassificationType> capturedClassifications;
    private final FusionAIDetectedData detectedData;
    private final PhotoPredictionClassification detectorHintClassification;
    private final DistancePosition distancePosition;
    private final boolean isCameraGridVisible;
    private final boolean isDistanceIndicatorVisible;
    private final PhotoPredictionClassification latestPredictionClassification;
    private final FusionAIModelStatusInfo modelStatusInfo;
    private final List<ClassifiedPhotoCaptureState> photoCaptureList;
    private final FusionAIInfoModel primaryDisplayInfo;
    private final FusionAIInfoModel secondaryDisplayInfo;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraHUDModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAICameraHUDModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraHUDModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAICameraHUDModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraHUDModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAICameraHUDModel._childSerializers$_anonymous_$1();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraHUDModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAICameraHUDModel._childSerializers$_anonymous_$2();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraHUDModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAICameraHUDModel._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraHUDModel$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAICameraHUDModel._childSerializers$_anonymous_$4();
        }
    }), null};

    public FusionAICameraHUDModel() {
        this(false, false, (PhotoPredictionClassification) null, (PhotoPredictionClassification) null, (PhotoPredictionClassification) null, (FusionAIDetectedData) null, (ClassifiedPhotoCaptureState) null, (List) null, (FusionAIInfoModel) null, (FusionAIInfoModel) null, (DistancePosition) null, (List) null, (FusionAIModelStatusInfo) null, 8191, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PhotoPredictionClassification.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return PhotoPredictionClassification.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return PhotoPredictionClassification.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(AttachmentClassificationType.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return DistancePosition.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(ClassifiedPhotoCaptureState$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FusionAICameraHUDModel copy$default(FusionAICameraHUDModel fusionAICameraHUDModel, boolean z, boolean z2, PhotoPredictionClassification photoPredictionClassification, PhotoPredictionClassification photoPredictionClassification2, PhotoPredictionClassification photoPredictionClassification3, FusionAIDetectedData fusionAIDetectedData, ClassifiedPhotoCaptureState classifiedPhotoCaptureState, List list, FusionAIInfoModel fusionAIInfoModel, FusionAIInfoModel fusionAIInfoModel2, DistancePosition distancePosition, List list2, FusionAIModelStatusInfo fusionAIModelStatusInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            z = fusionAICameraHUDModel.isCameraGridVisible;
        }
        return fusionAICameraHUDModel.copy(z, (i & 2) != 0 ? fusionAICameraHUDModel.isDistanceIndicatorVisible : z2, (i & 4) != 0 ? fusionAICameraHUDModel.activePredictionClassification : photoPredictionClassification, (i & 8) != 0 ? fusionAICameraHUDModel.latestPredictionClassification : photoPredictionClassification2, (i & 16) != 0 ? fusionAICameraHUDModel.detectorHintClassification : photoPredictionClassification3, (i & 32) != 0 ? fusionAICameraHUDModel.detectedData : fusionAIDetectedData, (i & 64) != 0 ? fusionAICameraHUDModel.activeClassifiedPhotoCaptureItem : classifiedPhotoCaptureState, (i & 128) != 0 ? fusionAICameraHUDModel.capturedClassifications : list, (i & 256) != 0 ? fusionAICameraHUDModel.primaryDisplayInfo : fusionAIInfoModel, (i & 512) != 0 ? fusionAICameraHUDModel.secondaryDisplayInfo : fusionAIInfoModel2, (i & 1024) != 0 ? fusionAICameraHUDModel.distancePosition : distancePosition, (i & 2048) != 0 ? fusionAICameraHUDModel.photoCaptureList : list2, (i & 4096) != 0 ? fusionAICameraHUDModel.modelStatusInfo : fusionAIModelStatusInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsCameraGridVisible() {
        return this.isCameraGridVisible;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final FusionAIInfoModel getSecondaryDisplayInfo() {
        return this.secondaryDisplayInfo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final DistancePosition getDistancePosition() {
        return this.distancePosition;
    }

    public final List<ClassifiedPhotoCaptureState> component12() {
        return this.photoCaptureList;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final FusionAIModelStatusInfo getModelStatusInfo() {
        return this.modelStatusInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsDistanceIndicatorVisible() {
        return this.isDistanceIndicatorVisible;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PhotoPredictionClassification getActivePredictionClassification() {
        return this.activePredictionClassification;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PhotoPredictionClassification getLatestPredictionClassification() {
        return this.latestPredictionClassification;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PhotoPredictionClassification getDetectorHintClassification() {
        return this.detectorHintClassification;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FusionAIDetectedData getDetectedData() {
        return this.detectedData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ClassifiedPhotoCaptureState getActiveClassifiedPhotoCaptureItem() {
        return this.activeClassifiedPhotoCaptureItem;
    }

    public final List<AttachmentClassificationType> component8() {
        return this.capturedClassifications;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final FusionAIInfoModel getPrimaryDisplayInfo() {
        return this.primaryDisplayInfo;
    }

    public final FusionAICameraHUDModel copy(boolean isCameraGridVisible, boolean isDistanceIndicatorVisible, PhotoPredictionClassification activePredictionClassification, PhotoPredictionClassification latestPredictionClassification, PhotoPredictionClassification detectorHintClassification, FusionAIDetectedData detectedData, ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem, List<? extends AttachmentClassificationType> capturedClassifications, FusionAIInfoModel primaryDisplayInfo, FusionAIInfoModel secondaryDisplayInfo, DistancePosition distancePosition, List<ClassifiedPhotoCaptureState> photoCaptureList, FusionAIModelStatusInfo modelStatusInfo) {
        Intrinsics.checkNotNullParameter(capturedClassifications, "capturedClassifications");
        Intrinsics.checkNotNullParameter(distancePosition, "distancePosition");
        Intrinsics.checkNotNullParameter(photoCaptureList, "photoCaptureList");
        Intrinsics.checkNotNullParameter(modelStatusInfo, "modelStatusInfo");
        return new FusionAICameraHUDModel(isCameraGridVisible, isDistanceIndicatorVisible, activePredictionClassification, latestPredictionClassification, detectorHintClassification, detectedData, activeClassifiedPhotoCaptureItem, capturedClassifications, primaryDisplayInfo, secondaryDisplayInfo, distancePosition, photoCaptureList, modelStatusInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAICameraHUDModel)) {
            return false;
        }
        FusionAICameraHUDModel fusionAICameraHUDModel = (FusionAICameraHUDModel) other;
        return this.isCameraGridVisible == fusionAICameraHUDModel.isCameraGridVisible && this.isDistanceIndicatorVisible == fusionAICameraHUDModel.isDistanceIndicatorVisible && this.activePredictionClassification == fusionAICameraHUDModel.activePredictionClassification && this.latestPredictionClassification == fusionAICameraHUDModel.latestPredictionClassification && this.detectorHintClassification == fusionAICameraHUDModel.detectorHintClassification && Intrinsics.areEqual(this.detectedData, fusionAICameraHUDModel.detectedData) && Intrinsics.areEqual(this.activeClassifiedPhotoCaptureItem, fusionAICameraHUDModel.activeClassifiedPhotoCaptureItem) && Intrinsics.areEqual(this.capturedClassifications, fusionAICameraHUDModel.capturedClassifications) && Intrinsics.areEqual(this.primaryDisplayInfo, fusionAICameraHUDModel.primaryDisplayInfo) && Intrinsics.areEqual(this.secondaryDisplayInfo, fusionAICameraHUDModel.secondaryDisplayInfo) && this.distancePosition == fusionAICameraHUDModel.distancePosition && Intrinsics.areEqual(this.photoCaptureList, fusionAICameraHUDModel.photoCaptureList) && Intrinsics.areEqual(this.modelStatusInfo, fusionAICameraHUDModel.modelStatusInfo);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isCameraGridVisible) * 31) + Boolean.hashCode(this.isDistanceIndicatorVisible)) * 31;
        PhotoPredictionClassification photoPredictionClassification = this.activePredictionClassification;
        int iHashCode2 = (iHashCode + (photoPredictionClassification == null ? 0 : photoPredictionClassification.hashCode())) * 31;
        PhotoPredictionClassification photoPredictionClassification2 = this.latestPredictionClassification;
        int iHashCode3 = (iHashCode2 + (photoPredictionClassification2 == null ? 0 : photoPredictionClassification2.hashCode())) * 31;
        PhotoPredictionClassification photoPredictionClassification3 = this.detectorHintClassification;
        int iHashCode4 = (iHashCode3 + (photoPredictionClassification3 == null ? 0 : photoPredictionClassification3.hashCode())) * 31;
        FusionAIDetectedData fusionAIDetectedData = this.detectedData;
        int iHashCode5 = (iHashCode4 + (fusionAIDetectedData == null ? 0 : fusionAIDetectedData.hashCode())) * 31;
        ClassifiedPhotoCaptureState classifiedPhotoCaptureState = this.activeClassifiedPhotoCaptureItem;
        int iHashCode6 = (((iHashCode5 + (classifiedPhotoCaptureState == null ? 0 : classifiedPhotoCaptureState.hashCode())) * 31) + this.capturedClassifications.hashCode()) * 31;
        FusionAIInfoModel fusionAIInfoModel = this.primaryDisplayInfo;
        int iHashCode7 = (iHashCode6 + (fusionAIInfoModel == null ? 0 : fusionAIInfoModel.hashCode())) * 31;
        FusionAIInfoModel fusionAIInfoModel2 = this.secondaryDisplayInfo;
        return ((((((iHashCode7 + (fusionAIInfoModel2 != null ? fusionAIInfoModel2.hashCode() : 0)) * 31) + this.distancePosition.hashCode()) * 31) + this.photoCaptureList.hashCode()) * 31) + this.modelStatusInfo.hashCode();
    }

    public String toString() {
        return "FusionAICameraHUDModel(isCameraGridVisible=" + this.isCameraGridVisible + ", isDistanceIndicatorVisible=" + this.isDistanceIndicatorVisible + ", activePredictionClassification=" + this.activePredictionClassification + ", latestPredictionClassification=" + this.latestPredictionClassification + ", detectorHintClassification=" + this.detectorHintClassification + ", detectedData=" + this.detectedData + ", activeClassifiedPhotoCaptureItem=" + this.activeClassifiedPhotoCaptureItem + ", capturedClassifications=" + this.capturedClassifications + ", primaryDisplayInfo=" + this.primaryDisplayInfo + ", secondaryDisplayInfo=" + this.secondaryDisplayInfo + ", distancePosition=" + this.distancePosition + ", photoCaptureList=" + this.photoCaptureList + ", modelStatusInfo=" + this.modelStatusInfo + ")";
    }

    /* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraHUDModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraHUDModel;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAICameraHUDModel> serializer() {
            return FusionAICameraHUDModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FusionAICameraHUDModel(int i, boolean z, boolean z2, PhotoPredictionClassification photoPredictionClassification, PhotoPredictionClassification photoPredictionClassification2, PhotoPredictionClassification photoPredictionClassification3, FusionAIDetectedData fusionAIDetectedData, ClassifiedPhotoCaptureState classifiedPhotoCaptureState, List list, FusionAIInfoModel fusionAIInfoModel, FusionAIInfoModel fusionAIInfoModel2, DistancePosition distancePosition, List list2, FusionAIModelStatusInfo fusionAIModelStatusInfo, SerializationConstructorMarker serializationConstructorMarker) {
        this.isCameraGridVisible = (i & 1) == 0 ? true : z;
        if ((i & 2) == 0) {
            this.isDistanceIndicatorVisible = false;
        } else {
            this.isDistanceIndicatorVisible = z2;
        }
        if ((i & 4) == 0) {
            this.activePredictionClassification = null;
        } else {
            this.activePredictionClassification = photoPredictionClassification;
        }
        if ((i & 8) == 0) {
            this.latestPredictionClassification = null;
        } else {
            this.latestPredictionClassification = photoPredictionClassification2;
        }
        if ((i & 16) == 0) {
            this.detectorHintClassification = null;
        } else {
            this.detectorHintClassification = photoPredictionClassification3;
        }
        if ((i & 32) == 0) {
            this.detectedData = null;
        } else {
            this.detectedData = fusionAIDetectedData;
        }
        if ((i & 64) == 0) {
            this.activeClassifiedPhotoCaptureItem = null;
        } else {
            this.activeClassifiedPhotoCaptureItem = classifiedPhotoCaptureState;
        }
        if ((i & 128) == 0) {
            this.capturedClassifications = CollectionsKt.emptyList();
        } else {
            this.capturedClassifications = list;
        }
        if ((i & 256) == 0) {
            this.primaryDisplayInfo = null;
        } else {
            this.primaryDisplayInfo = fusionAIInfoModel;
        }
        if ((i & 512) == 0) {
            this.secondaryDisplayInfo = null;
        } else {
            this.secondaryDisplayInfo = fusionAIInfoModel2;
        }
        if ((i & 1024) == 0) {
            this.distancePosition = DistancePosition.Good;
        } else {
            this.distancePosition = distancePosition;
        }
        this.photoCaptureList = (i & 2048) == 0 ? CollectionsKt.emptyList() : list2;
        if ((i & 4096) == 0) {
            this.modelStatusInfo = new FusionAIModelStatusInfo(false, false, false, false, false, false, 63, (DefaultConstructorMarker) null);
        } else {
            this.modelStatusInfo = fusionAIModelStatusInfo;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FusionAICameraHUDModel(boolean z, boolean z2, PhotoPredictionClassification photoPredictionClassification, PhotoPredictionClassification photoPredictionClassification2, PhotoPredictionClassification photoPredictionClassification3, FusionAIDetectedData fusionAIDetectedData, ClassifiedPhotoCaptureState classifiedPhotoCaptureState, List<? extends AttachmentClassificationType> capturedClassifications, FusionAIInfoModel fusionAIInfoModel, FusionAIInfoModel fusionAIInfoModel2, DistancePosition distancePosition, List<ClassifiedPhotoCaptureState> photoCaptureList, FusionAIModelStatusInfo modelStatusInfo) {
        Intrinsics.checkNotNullParameter(capturedClassifications, "capturedClassifications");
        Intrinsics.checkNotNullParameter(distancePosition, "distancePosition");
        Intrinsics.checkNotNullParameter(photoCaptureList, "photoCaptureList");
        Intrinsics.checkNotNullParameter(modelStatusInfo, "modelStatusInfo");
        this.isCameraGridVisible = z;
        this.isDistanceIndicatorVisible = z2;
        this.activePredictionClassification = photoPredictionClassification;
        this.latestPredictionClassification = photoPredictionClassification2;
        this.detectorHintClassification = photoPredictionClassification3;
        this.detectedData = fusionAIDetectedData;
        this.activeClassifiedPhotoCaptureItem = classifiedPhotoCaptureState;
        this.capturedClassifications = capturedClassifications;
        this.primaryDisplayInfo = fusionAIInfoModel;
        this.secondaryDisplayInfo = fusionAIInfoModel2;
        this.distancePosition = distancePosition;
        this.photoCaptureList = photoCaptureList;
        this.modelStatusInfo = modelStatusInfo;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAICameraHUDModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !self.isCameraGridVisible) {
            output.encodeBooleanElement(serialDesc, 0, self.isCameraGridVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.isDistanceIndicatorVisible) {
            output.encodeBooleanElement(serialDesc, 1, self.isDistanceIndicatorVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.activePredictionClassification != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.activePredictionClassification);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.latestPredictionClassification != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.latestPredictionClassification);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.detectorHintClassification != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.detectorHintClassification);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.detectedData != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, FusionAIDetectedData$$serializer.INSTANCE, self.detectedData);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.activeClassifiedPhotoCaptureItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, ClassifiedPhotoCaptureState$$serializer.INSTANCE, self.activeClassifiedPhotoCaptureItem);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.capturedClassifications, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.capturedClassifications);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.primaryDisplayInfo != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, FusionAIInfoModel$$serializer.INSTANCE, self.primaryDisplayInfo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.secondaryDisplayInfo != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, FusionAIInfoModel$$serializer.INSTANCE, self.secondaryDisplayInfo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.distancePosition != DistancePosition.Good) {
            output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.distancePosition);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.photoCaptureList, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.photoCaptureList);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 12) && Intrinsics.areEqual(self.modelStatusInfo, new FusionAIModelStatusInfo(false, false, false, false, false, false, 63, (DefaultConstructorMarker) null))) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 12, FusionAIModelStatusInfo$$serializer.INSTANCE, self.modelStatusInfo);
    }

    public final boolean isCameraGridVisible() {
        return this.isCameraGridVisible;
    }

    public final boolean isDistanceIndicatorVisible() {
        return this.isDistanceIndicatorVisible;
    }

    public final PhotoPredictionClassification getActivePredictionClassification() {
        return this.activePredictionClassification;
    }

    public final PhotoPredictionClassification getLatestPredictionClassification() {
        return this.latestPredictionClassification;
    }

    public final PhotoPredictionClassification getDetectorHintClassification() {
        return this.detectorHintClassification;
    }

    public final FusionAIDetectedData getDetectedData() {
        return this.detectedData;
    }

    public final ClassifiedPhotoCaptureState getActiveClassifiedPhotoCaptureItem() {
        return this.activeClassifiedPhotoCaptureItem;
    }

    public /* synthetic */ FusionAICameraHUDModel(boolean z, boolean z2, PhotoPredictionClassification photoPredictionClassification, PhotoPredictionClassification photoPredictionClassification2, PhotoPredictionClassification photoPredictionClassification3, FusionAIDetectedData fusionAIDetectedData, ClassifiedPhotoCaptureState classifiedPhotoCaptureState, List list, FusionAIInfoModel fusionAIInfoModel, FusionAIInfoModel fusionAIInfoModel2, DistancePosition distancePosition, List list2, FusionAIModelStatusInfo fusionAIModelStatusInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : photoPredictionClassification, (i & 8) != 0 ? null : photoPredictionClassification2, (i & 16) != 0 ? null : photoPredictionClassification3, (i & 32) != 0 ? null : fusionAIDetectedData, (i & 64) != 0 ? null : classifiedPhotoCaptureState, (i & 128) != 0 ? CollectionsKt.emptyList() : list, (i & 256) != 0 ? null : fusionAIInfoModel, (i & 512) == 0 ? fusionAIInfoModel2 : null, (i & 1024) != 0 ? DistancePosition.Good : distancePosition, (i & 2048) != 0 ? CollectionsKt.emptyList() : list2, (i & 4096) != 0 ? new FusionAIModelStatusInfo(false, false, false, false, false, false, 63, (DefaultConstructorMarker) null) : fusionAIModelStatusInfo);
    }

    public final List<AttachmentClassificationType> getCapturedClassifications() {
        return this.capturedClassifications;
    }

    public final FusionAIInfoModel getPrimaryDisplayInfo() {
        return this.primaryDisplayInfo;
    }

    public final FusionAIInfoModel getSecondaryDisplayInfo() {
        return this.secondaryDisplayInfo;
    }

    public final DistancePosition getDistancePosition() {
        return this.distancePosition;
    }

    public final List<ClassifiedPhotoCaptureState> getPhotoCaptureList() {
        return this.photoCaptureList;
    }

    public final FusionAIModelStatusInfo getModelStatusInfo() {
        return this.modelStatusInfo;
    }
}
