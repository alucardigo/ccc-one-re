package com.cccis.cccone.rfmobilex.workfilecommon.camera;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIClassifiedPhotoArtifact;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIClassifiedPhotoArtifact$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIUnclassifiedPhotoArtifact;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIUnclassifiedPhotoArtifact$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraMode;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel$$serializer;
import io.ktor.http.LinkHeader;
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
import kotlin.time.Instant;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.InstantSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: WorkfileFusionAICameraModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 `2\u00020\u0001:\u0002_`B÷\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000f\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000f\u0012\b\b\u0002\u0010\u001e\u001a\u00020\b\u0012\b\b\u0002\u0010\u001f\u001a\u00020\b\u0012\b\b\u0002\u0010 \u001a\u00020\b\u0012\b\b\u0002\u0010!\u001a\u00020\b¢\u0006\u0004\b\"\u0010#Bé\u0001\b\u0010\u0012\u0006\u0010$\u001a\u00020%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\b\u0012\u0006\u0010\u0014\u001a\u00020\b\u0012\u0006\u0010\u0015\u001a\u00020\b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u000f\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u000f\u0012\u0006\u0010\u001e\u001a\u00020\b\u0012\u0006\u0010\u001f\u001a\u00020\b\u0012\u0006\u0010 \u001a\u00020\b\u0012\u0006\u0010!\u001a\u00020\b\u0012\b\u0010&\u001a\u0004\u0018\u00010'¢\u0006\u0004\b\"\u0010(J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0006HÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\t\u0010A\u001a\u00020\bHÆ\u0003J\t\u0010B\u001a\u00020\bHÆ\u0003J\t\u0010C\u001a\u00020\bHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010G\u001a\u00020\bHÆ\u0003J\t\u0010H\u001a\u00020\bHÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\u0011\u0010K\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019HÆ\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000fHÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000fHÆ\u0003J\t\u0010N\u001a\u00020\bHÆ\u0003J\t\u0010O\u001a\u00020\bHÆ\u0003J\t\u0010P\u001a\u00020\bHÆ\u0003J\t\u0010Q\u001a\u00020\bHÆ\u0003Jù\u0001\u0010R\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\u0010\b\u0002\u0010\u0017\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000f2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000f2\b\b\u0002\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\bHÆ\u0001J\u0014\u0010S\u001a\u00020\b2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010U\u001a\u00020%HÖ\u0081\u0004J\n\u0010V\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020]H\u0001¢\u0006\u0002\b^R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010.R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010.R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010.R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010.R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0013\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010.R\u0011\u0010\u0014\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010.R\u0011\u0010\u0015\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010.R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010*R\u0019\u0010\u0017\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000f¢\u0006\b\n\u0000\u001a\u0004\b9\u00102R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000f¢\u0006\b\n\u0000\u001a\u0004\b:\u00102R\u0011\u0010\u001e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010.R\u0011\u0010\u001f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b;\u0010.R\u0011\u0010 \u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010.R\u0011\u0010!\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010.¨\u0006a"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraModel;", "", LinkHeader.Parameters.Title, "", "subTitle", "cameraMode", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;", "isRetakeMode", "", "isIntroScreenVisible", "isFusionAICameraShowing", "isPhotoViewerShowing", "photoViewerModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "selectedAttachmentType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "autoCapturePhoto", "isCapturingPhotos", "isCaptureResultVisible", "captureResultMessage", "startTime", "Lkotlin/time/Instant;", "Lkotlinx/datetime/Instant;", "classifiedArtifacts", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;", "unclassifiedArtifacts", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIUnclassifiedPhotoArtifact;", "isChecklistPhotoCapture", "allowMultiPhotoCapture", "didAIModelLoadFail", "isModeSwitchVisible", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;ZZZZLcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;Ljava/util/List;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;ZZZLjava/lang/String;Lkotlin/time/Instant;Ljava/util/List;Ljava/util/List;ZZZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;ZZZZLcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;Ljava/util/List;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;ZZZLjava/lang/String;Lkotlin/time/Instant;Ljava/util/List;Ljava/util/List;ZZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getCameraMode", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;", "()Z", "getPhotoViewerModel", "()Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;", "getAttachments", "()Ljava/util/List;", "getSelectedAttachmentType", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "getAutoCapturePhoto", "getCaptureResultMessage", "getStartTime", "()Lkotlin/time/Instant;", "getClassifiedArtifacts", "getUnclassifiedArtifacts", "getAllowMultiPhotoCapture", "getDidAIModelLoadFail", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$workfileCommon", "$serializer", "Companion", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class WorkfileFusionAICameraModel {
    private final boolean allowMultiPhotoCapture;
    private final List<AttachmentHeader> attachments;
    private final boolean autoCapturePhoto;
    private final FusionAICameraMode cameraMode;
    private final String captureResultMessage;
    private final List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts;
    private final boolean didAIModelLoadFail;
    private final boolean isCaptureResultVisible;
    private final boolean isCapturingPhotos;
    private final boolean isChecklistPhotoCapture;
    private final boolean isFusionAICameraShowing;
    private final boolean isIntroScreenVisible;
    private final boolean isModeSwitchVisible;
    private final boolean isPhotoViewerShowing;
    private final boolean isRetakeMode;
    private final SharedWorkfilePhotoViewerModel photoViewerModel;
    private final AttachmentClassificationType selectedAttachmentType;
    private final Instant startTime;
    private final String subTitle;
    private final String title;
    private final List<FusionAIUnclassifiedPhotoArtifact> unclassifiedArtifacts;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileFusionAICameraModel._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileFusionAICameraModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileFusionAICameraModel._childSerializers$_anonymous_$1();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileFusionAICameraModel._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileFusionAICameraModel._childSerializers$_anonymous_$3();
        }
    }), null, null, null, null};

    public WorkfileFusionAICameraModel() {
        this((String) null, (String) null, (FusionAICameraMode) null, false, false, false, false, (SharedWorkfilePhotoViewerModel) null, (List) null, (AttachmentClassificationType) null, false, false, false, (String) null, (Instant) null, (List) null, (List) null, false, false, false, false, 2097151, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return FusionAICameraMode.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(AttachmentHeader$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return AttachmentClassificationType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(FusionAIClassifiedPhotoArtifact$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(FusionAIUnclassifiedPhotoArtifact$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WorkfileFusionAICameraModel copy$default(WorkfileFusionAICameraModel workfileFusionAICameraModel, String str, String str2, FusionAICameraMode fusionAICameraMode, boolean z, boolean z2, boolean z3, boolean z4, SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel, List list, AttachmentClassificationType attachmentClassificationType, boolean z5, boolean z6, boolean z7, String str3, Instant instant, List list2, List list3, boolean z8, boolean z9, boolean z10, boolean z11, int i, Object obj) {
        boolean z12;
        boolean z13;
        String str4 = (i & 1) != 0 ? workfileFusionAICameraModel.title : str;
        String str5 = (i & 2) != 0 ? workfileFusionAICameraModel.subTitle : str2;
        FusionAICameraMode fusionAICameraMode2 = (i & 4) != 0 ? workfileFusionAICameraModel.cameraMode : fusionAICameraMode;
        boolean z14 = (i & 8) != 0 ? workfileFusionAICameraModel.isRetakeMode : z;
        boolean z15 = (i & 16) != 0 ? workfileFusionAICameraModel.isIntroScreenVisible : z2;
        boolean z16 = (i & 32) != 0 ? workfileFusionAICameraModel.isFusionAICameraShowing : z3;
        boolean z17 = (i & 64) != 0 ? workfileFusionAICameraModel.isPhotoViewerShowing : z4;
        SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel2 = (i & 128) != 0 ? workfileFusionAICameraModel.photoViewerModel : sharedWorkfilePhotoViewerModel;
        List list4 = (i & 256) != 0 ? workfileFusionAICameraModel.attachments : list;
        AttachmentClassificationType attachmentClassificationType2 = (i & 512) != 0 ? workfileFusionAICameraModel.selectedAttachmentType : attachmentClassificationType;
        boolean z18 = (i & 1024) != 0 ? workfileFusionAICameraModel.autoCapturePhoto : z5;
        boolean z19 = (i & 2048) != 0 ? workfileFusionAICameraModel.isCapturingPhotos : z6;
        boolean z20 = (i & 4096) != 0 ? workfileFusionAICameraModel.isCaptureResultVisible : z7;
        String str6 = (i & 8192) != 0 ? workfileFusionAICameraModel.captureResultMessage : str3;
        String str7 = str4;
        Instant instant2 = (i & 16384) != 0 ? workfileFusionAICameraModel.startTime : instant;
        List list5 = (i & 32768) != 0 ? workfileFusionAICameraModel.classifiedArtifacts : list2;
        List list6 = (i & 65536) != 0 ? workfileFusionAICameraModel.unclassifiedArtifacts : list3;
        boolean z21 = (i & 131072) != 0 ? workfileFusionAICameraModel.isChecklistPhotoCapture : z8;
        boolean z22 = (i & 262144) != 0 ? workfileFusionAICameraModel.allowMultiPhotoCapture : z9;
        boolean z23 = (i & 524288) != 0 ? workfileFusionAICameraModel.didAIModelLoadFail : z10;
        if ((i & 1048576) != 0) {
            z13 = z23;
            z12 = workfileFusionAICameraModel.isModeSwitchVisible;
        } else {
            z12 = z11;
            z13 = z23;
        }
        return workfileFusionAICameraModel.copy(str7, str5, fusionAICameraMode2, z14, z15, z16, z17, sharedWorkfilePhotoViewerModel2, list4, attachmentClassificationType2, z18, z19, z20, str6, instant2, list5, list6, z21, z22, z13, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AttachmentClassificationType getSelectedAttachmentType() {
        return this.selectedAttachmentType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getAutoCapturePhoto() {
        return this.autoCapturePhoto;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsCapturingPhotos() {
        return this.isCapturingPhotos;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsCaptureResultVisible() {
        return this.isCaptureResultVisible;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCaptureResultMessage() {
        return this.captureResultMessage;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Instant getStartTime() {
        return this.startTime;
    }

    public final List<FusionAIClassifiedPhotoArtifact> component16() {
        return this.classifiedArtifacts;
    }

    public final List<FusionAIUnclassifiedPhotoArtifact> component17() {
        return this.unclassifiedArtifacts;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsChecklistPhotoCapture() {
        return this.isChecklistPhotoCapture;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getAllowMultiPhotoCapture() {
        return this.allowMultiPhotoCapture;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getDidAIModelLoadFail() {
        return this.didAIModelLoadFail;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsModeSwitchVisible() {
        return this.isModeSwitchVisible;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FusionAICameraMode getCameraMode() {
        return this.cameraMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsRetakeMode() {
        return this.isRetakeMode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsIntroScreenVisible() {
        return this.isIntroScreenVisible;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsFusionAICameraShowing() {
        return this.isFusionAICameraShowing;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsPhotoViewerShowing() {
        return this.isPhotoViewerShowing;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SharedWorkfilePhotoViewerModel getPhotoViewerModel() {
        return this.photoViewerModel;
    }

    public final List<AttachmentHeader> component9() {
        return this.attachments;
    }

    public final WorkfileFusionAICameraModel copy(String title, String subTitle, FusionAICameraMode cameraMode, boolean isRetakeMode, boolean isIntroScreenVisible, boolean isFusionAICameraShowing, boolean isPhotoViewerShowing, SharedWorkfilePhotoViewerModel photoViewerModel, List<AttachmentHeader> attachments, AttachmentClassificationType selectedAttachmentType, boolean autoCapturePhoto, boolean isCapturingPhotos, boolean isCaptureResultVisible, String captureResultMessage, Instant startTime, List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts, List<FusionAIUnclassifiedPhotoArtifact> unclassifiedArtifacts, boolean isChecklistPhotoCapture, boolean allowMultiPhotoCapture, boolean didAIModelLoadFail, boolean isModeSwitchVisible) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(cameraMode, "cameraMode");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(captureResultMessage, "captureResultMessage");
        Intrinsics.checkNotNullParameter(classifiedArtifacts, "classifiedArtifacts");
        Intrinsics.checkNotNullParameter(unclassifiedArtifacts, "unclassifiedArtifacts");
        return new WorkfileFusionAICameraModel(title, subTitle, cameraMode, isRetakeMode, isIntroScreenVisible, isFusionAICameraShowing, isPhotoViewerShowing, photoViewerModel, attachments, selectedAttachmentType, autoCapturePhoto, isCapturingPhotos, isCaptureResultVisible, captureResultMessage, startTime, classifiedArtifacts, unclassifiedArtifacts, isChecklistPhotoCapture, allowMultiPhotoCapture, didAIModelLoadFail, isModeSwitchVisible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileFusionAICameraModel)) {
            return false;
        }
        WorkfileFusionAICameraModel workfileFusionAICameraModel = (WorkfileFusionAICameraModel) other;
        return Intrinsics.areEqual(this.title, workfileFusionAICameraModel.title) && Intrinsics.areEqual(this.subTitle, workfileFusionAICameraModel.subTitle) && this.cameraMode == workfileFusionAICameraModel.cameraMode && this.isRetakeMode == workfileFusionAICameraModel.isRetakeMode && this.isIntroScreenVisible == workfileFusionAICameraModel.isIntroScreenVisible && this.isFusionAICameraShowing == workfileFusionAICameraModel.isFusionAICameraShowing && this.isPhotoViewerShowing == workfileFusionAICameraModel.isPhotoViewerShowing && Intrinsics.areEqual(this.photoViewerModel, workfileFusionAICameraModel.photoViewerModel) && Intrinsics.areEqual(this.attachments, workfileFusionAICameraModel.attachments) && this.selectedAttachmentType == workfileFusionAICameraModel.selectedAttachmentType && this.autoCapturePhoto == workfileFusionAICameraModel.autoCapturePhoto && this.isCapturingPhotos == workfileFusionAICameraModel.isCapturingPhotos && this.isCaptureResultVisible == workfileFusionAICameraModel.isCaptureResultVisible && Intrinsics.areEqual(this.captureResultMessage, workfileFusionAICameraModel.captureResultMessage) && Intrinsics.areEqual(this.startTime, workfileFusionAICameraModel.startTime) && Intrinsics.areEqual(this.classifiedArtifacts, workfileFusionAICameraModel.classifiedArtifacts) && Intrinsics.areEqual(this.unclassifiedArtifacts, workfileFusionAICameraModel.unclassifiedArtifacts) && this.isChecklistPhotoCapture == workfileFusionAICameraModel.isChecklistPhotoCapture && this.allowMultiPhotoCapture == workfileFusionAICameraModel.allowMultiPhotoCapture && this.didAIModelLoadFail == workfileFusionAICameraModel.didAIModelLoadFail && this.isModeSwitchVisible == workfileFusionAICameraModel.isModeSwitchVisible;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.cameraMode.hashCode()) * 31) + Boolean.hashCode(this.isRetakeMode)) * 31) + Boolean.hashCode(this.isIntroScreenVisible)) * 31) + Boolean.hashCode(this.isFusionAICameraShowing)) * 31) + Boolean.hashCode(this.isPhotoViewerShowing)) * 31;
        SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel = this.photoViewerModel;
        int iHashCode2 = (((iHashCode + (sharedWorkfilePhotoViewerModel == null ? 0 : sharedWorkfilePhotoViewerModel.hashCode())) * 31) + this.attachments.hashCode()) * 31;
        AttachmentClassificationType attachmentClassificationType = this.selectedAttachmentType;
        int iHashCode3 = (((((((((iHashCode2 + (attachmentClassificationType == null ? 0 : attachmentClassificationType.hashCode())) * 31) + Boolean.hashCode(this.autoCapturePhoto)) * 31) + Boolean.hashCode(this.isCapturingPhotos)) * 31) + Boolean.hashCode(this.isCaptureResultVisible)) * 31) + this.captureResultMessage.hashCode()) * 31;
        Instant instant = this.startTime;
        return ((((((((((((iHashCode3 + (instant != null ? instant.hashCode() : 0)) * 31) + this.classifiedArtifacts.hashCode()) * 31) + this.unclassifiedArtifacts.hashCode()) * 31) + Boolean.hashCode(this.isChecklistPhotoCapture)) * 31) + Boolean.hashCode(this.allowMultiPhotoCapture)) * 31) + Boolean.hashCode(this.didAIModelLoadFail)) * 31) + Boolean.hashCode(this.isModeSwitchVisible);
    }

    public String toString() {
        return "WorkfileFusionAICameraModel(title=" + this.title + ", subTitle=" + this.subTitle + ", cameraMode=" + this.cameraMode + ", isRetakeMode=" + this.isRetakeMode + ", isIntroScreenVisible=" + this.isIntroScreenVisible + ", isFusionAICameraShowing=" + this.isFusionAICameraShowing + ", isPhotoViewerShowing=" + this.isPhotoViewerShowing + ", photoViewerModel=" + this.photoViewerModel + ", attachments=" + this.attachments + ", selectedAttachmentType=" + this.selectedAttachmentType + ", autoCapturePhoto=" + this.autoCapturePhoto + ", isCapturingPhotos=" + this.isCapturingPhotos + ", isCaptureResultVisible=" + this.isCaptureResultVisible + ", captureResultMessage=" + this.captureResultMessage + ", startTime=" + this.startTime + ", classifiedArtifacts=" + this.classifiedArtifacts + ", unclassifiedArtifacts=" + this.unclassifiedArtifacts + ", isChecklistPhotoCapture=" + this.isChecklistPhotoCapture + ", allowMultiPhotoCapture=" + this.allowMultiPhotoCapture + ", didAIModelLoadFail=" + this.didAIModelLoadFail + ", isModeSwitchVisible=" + this.isModeSwitchVisible + ")";
    }

    /* JADX INFO: compiled from: WorkfileFusionAICameraModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraModel;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WorkfileFusionAICameraModel> serializer() {
            return WorkfileFusionAICameraModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WorkfileFusionAICameraModel(int i, String str, String str2, FusionAICameraMode fusionAICameraMode, boolean z, boolean z2, boolean z3, boolean z4, SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel, List list, AttachmentClassificationType attachmentClassificationType, boolean z5, boolean z6, boolean z7, String str3, Instant instant, List list2, List list3, boolean z8, boolean z9, boolean z10, boolean z11, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.title = "";
        } else {
            this.title = str;
        }
        if ((i & 2) == 0) {
            this.subTitle = "";
        } else {
            this.subTitle = str2;
        }
        if ((i & 4) == 0) {
            this.cameraMode = FusionAICameraMode.MANUAL;
        } else {
            this.cameraMode = fusionAICameraMode;
        }
        if ((i & 8) == 0) {
            this.isRetakeMode = false;
        } else {
            this.isRetakeMode = z;
        }
        if ((i & 16) == 0) {
            this.isIntroScreenVisible = false;
        } else {
            this.isIntroScreenVisible = z2;
        }
        if ((i & 32) == 0) {
            this.isFusionAICameraShowing = true;
        } else {
            this.isFusionAICameraShowing = z3;
        }
        if ((i & 64) == 0) {
            this.isPhotoViewerShowing = false;
        } else {
            this.isPhotoViewerShowing = z4;
        }
        if ((i & 128) == 0) {
            this.photoViewerModel = null;
        } else {
            this.photoViewerModel = sharedWorkfilePhotoViewerModel;
        }
        if ((i & 256) == 0) {
            this.attachments = CollectionsKt.emptyList();
        } else {
            this.attachments = list;
        }
        if ((i & 512) == 0) {
            this.selectedAttachmentType = null;
        } else {
            this.selectedAttachmentType = attachmentClassificationType;
        }
        if ((i & 1024) == 0) {
            this.autoCapturePhoto = false;
        } else {
            this.autoCapturePhoto = z5;
        }
        if ((i & 2048) == 0) {
            this.isCapturingPhotos = false;
        } else {
            this.isCapturingPhotos = z6;
        }
        if ((i & 4096) == 0) {
            this.isCaptureResultVisible = false;
        } else {
            this.isCaptureResultVisible = z7;
        }
        if ((i & 8192) == 0) {
            this.captureResultMessage = "";
        } else {
            this.captureResultMessage = str3;
        }
        if ((i & 16384) == 0) {
            this.startTime = null;
        } else {
            this.startTime = instant;
        }
        this.classifiedArtifacts = (32768 & i) == 0 ? CollectionsKt.emptyList() : list2;
        this.unclassifiedArtifacts = (65536 & i) == 0 ? CollectionsKt.emptyList() : list3;
        if ((131072 & i) == 0) {
            this.isChecklistPhotoCapture = false;
        } else {
            this.isChecklistPhotoCapture = z8;
        }
        if ((262144 & i) == 0) {
            this.allowMultiPhotoCapture = true;
        } else {
            this.allowMultiPhotoCapture = z9;
        }
        if ((524288 & i) == 0) {
            this.didAIModelLoadFail = false;
        } else {
            this.didAIModelLoadFail = z10;
        }
        if ((i & 1048576) == 0) {
            this.isModeSwitchVisible = true;
        } else {
            this.isModeSwitchVisible = z11;
        }
    }

    public WorkfileFusionAICameraModel(String title, String subTitle, FusionAICameraMode cameraMode, boolean z, boolean z2, boolean z3, boolean z4, SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel, List<AttachmentHeader> attachments, AttachmentClassificationType attachmentClassificationType, boolean z5, boolean z6, boolean z7, String captureResultMessage, Instant instant, List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts, List<FusionAIUnclassifiedPhotoArtifact> unclassifiedArtifacts, boolean z8, boolean z9, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(cameraMode, "cameraMode");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(captureResultMessage, "captureResultMessage");
        Intrinsics.checkNotNullParameter(classifiedArtifacts, "classifiedArtifacts");
        Intrinsics.checkNotNullParameter(unclassifiedArtifacts, "unclassifiedArtifacts");
        this.title = title;
        this.subTitle = subTitle;
        this.cameraMode = cameraMode;
        this.isRetakeMode = z;
        this.isIntroScreenVisible = z2;
        this.isFusionAICameraShowing = z3;
        this.isPhotoViewerShowing = z4;
        this.photoViewerModel = sharedWorkfilePhotoViewerModel;
        this.attachments = attachments;
        this.selectedAttachmentType = attachmentClassificationType;
        this.autoCapturePhoto = z5;
        this.isCapturingPhotos = z6;
        this.isCaptureResultVisible = z7;
        this.captureResultMessage = captureResultMessage;
        this.startTime = instant;
        this.classifiedArtifacts = classifiedArtifacts;
        this.unclassifiedArtifacts = unclassifiedArtifacts;
        this.isChecklistPhotoCapture = z8;
        this.allowMultiPhotoCapture = z9;
        this.didAIModelLoadFail = z10;
        this.isModeSwitchVisible = z11;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$workfileCommon(WorkfileFusionAICameraModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.title, "")) {
            output.encodeStringElement(serialDesc, 0, self.title);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.subTitle, "")) {
            output.encodeStringElement(serialDesc, 1, self.subTitle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.cameraMode != FusionAICameraMode.MANUAL) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.cameraMode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.isRetakeMode) {
            output.encodeBooleanElement(serialDesc, 3, self.isRetakeMode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.isIntroScreenVisible) {
            output.encodeBooleanElement(serialDesc, 4, self.isIntroScreenVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !self.isFusionAICameraShowing) {
            output.encodeBooleanElement(serialDesc, 5, self.isFusionAICameraShowing);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.isPhotoViewerShowing) {
            output.encodeBooleanElement(serialDesc, 6, self.isPhotoViewerShowing);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.photoViewerModel != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, SharedWorkfilePhotoViewerModel$$serializer.INSTANCE, self.photoViewerModel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.attachments, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.attachments);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.selectedAttachmentType != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.selectedAttachmentType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.autoCapturePhoto) {
            output.encodeBooleanElement(serialDesc, 10, self.autoCapturePhoto);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.isCapturingPhotos) {
            output.encodeBooleanElement(serialDesc, 11, self.isCapturingPhotos);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.isCaptureResultVisible) {
            output.encodeBooleanElement(serialDesc, 12, self.isCaptureResultVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || !Intrinsics.areEqual(self.captureResultMessage, "")) {
            output.encodeStringElement(serialDesc, 13, self.captureResultMessage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.startTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, InstantSerializer.INSTANCE, self.startTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || !Intrinsics.areEqual(self.classifiedArtifacts, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 15, lazyArr[15].getValue(), self.classifiedArtifacts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || !Intrinsics.areEqual(self.unclassifiedArtifacts, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 16, lazyArr[16].getValue(), self.unclassifiedArtifacts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.isChecklistPhotoCapture) {
            output.encodeBooleanElement(serialDesc, 17, self.isChecklistPhotoCapture);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || !self.allowMultiPhotoCapture) {
            output.encodeBooleanElement(serialDesc, 18, self.allowMultiPhotoCapture);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.didAIModelLoadFail) {
            output.encodeBooleanElement(serialDesc, 19, self.didAIModelLoadFail);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 20) && self.isModeSwitchVisible) {
            return;
        }
        output.encodeBooleanElement(serialDesc, 20, self.isModeSwitchVisible);
    }

    public /* synthetic */ WorkfileFusionAICameraModel(String str, String str2, FusionAICameraMode fusionAICameraMode, boolean z, boolean z2, boolean z3, boolean z4, SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel, List list, AttachmentClassificationType attachmentClassificationType, boolean z5, boolean z6, boolean z7, String str3, Instant instant, List list2, List list3, boolean z8, boolean z9, boolean z10, boolean z11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? FusionAICameraMode.MANUAL : fusionAICameraMode, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? true : z3, (i & 64) != 0 ? false : z4, (i & 128) != 0 ? null : sharedWorkfilePhotoViewerModel, (i & 256) != 0 ? CollectionsKt.emptyList() : list, (i & 512) != 0 ? null : attachmentClassificationType, (i & 1024) != 0 ? false : z5, (i & 2048) != 0 ? false : z6, (i & 4096) != 0 ? false : z7, (i & 8192) == 0 ? str3 : "", (i & 16384) != 0 ? null : instant, (i & 32768) != 0 ? CollectionsKt.emptyList() : list2, (i & 65536) != 0 ? CollectionsKt.emptyList() : list3, (i & 131072) != 0 ? false : z8, (i & 262144) != 0 ? true : z9, (i & 524288) != 0 ? false : z10, (i & 1048576) != 0 ? true : z11);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final FusionAICameraMode getCameraMode() {
        return this.cameraMode;
    }

    public final boolean isRetakeMode() {
        return this.isRetakeMode;
    }

    public final boolean isIntroScreenVisible() {
        return this.isIntroScreenVisible;
    }

    public final boolean isFusionAICameraShowing() {
        return this.isFusionAICameraShowing;
    }

    public final boolean isPhotoViewerShowing() {
        return this.isPhotoViewerShowing;
    }

    public final SharedWorkfilePhotoViewerModel getPhotoViewerModel() {
        return this.photoViewerModel;
    }

    public final List<AttachmentHeader> getAttachments() {
        return this.attachments;
    }

    public final AttachmentClassificationType getSelectedAttachmentType() {
        return this.selectedAttachmentType;
    }

    public final boolean getAutoCapturePhoto() {
        return this.autoCapturePhoto;
    }

    public final boolean isCapturingPhotos() {
        return this.isCapturingPhotos;
    }

    public final boolean isCaptureResultVisible() {
        return this.isCaptureResultVisible;
    }

    public final String getCaptureResultMessage() {
        return this.captureResultMessage;
    }

    public final Instant getStartTime() {
        return this.startTime;
    }

    public final List<FusionAIClassifiedPhotoArtifact> getClassifiedArtifacts() {
        return this.classifiedArtifacts;
    }

    public final List<FusionAIUnclassifiedPhotoArtifact> getUnclassifiedArtifacts() {
        return this.unclassifiedArtifacts;
    }

    public final boolean isChecklistPhotoCapture() {
        return this.isChecklistPhotoCapture;
    }

    public final boolean getAllowMultiPhotoCapture() {
        return this.allowMultiPhotoCapture;
    }

    public final boolean getDidAIModelLoadFail() {
        return this.didAIModelLoadFail;
    }

    public final boolean isModeSwitchVisible() {
        return this.isModeSwitchVisible;
    }
}
