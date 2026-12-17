package com.cccis.cccone.rfmobilex.fastPhoto.viewModel;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIClassifiedPhotoArtifact;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIClassifiedPhotoArtifact$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIUnclassifiedPhotoArtifact;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIUnclassifiedPhotoArtifact$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraMode;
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

/* JADX INFO: compiled from: FastPhotoAIModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 N2\u00020\u0001:\u0002MNBµ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\n\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\n\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\n¢\u0006\u0004\b\u001a\u0010\u001bB·\u0001\b\u0010\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\n\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\n\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\n\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001a\u0010 J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0006HÆ\u0003J\t\u00105\u001a\u00020\bHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u0011\u0010<\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014HÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00160\nHÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00180\nHÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00160\nHÆ\u0003J·\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\n2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\nHÆ\u0001J\u0014\u0010A\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010C\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010D\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00002\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0001¢\u0006\u0002\bLR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010&R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010&R\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010&R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0019\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\n¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\n¢\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\n¢\u0006\b\n\u0000\u001a\u0004\b1\u0010(¨\u0006O"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fastPhoto/viewModel/FastPhotoAIModel;", "", LinkHeader.Parameters.Title, "", "subTitle", "cameraMode", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;", "isFusionAICameraShowing", "", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "selectedAttachmentType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "autoCapturePhoto", "isCapturingPhotos", "isCaptureResultVisible", "captureResultMessage", "startTime", "Lkotlin/time/Instant;", "Lkotlinx/datetime/Instant;", "classifiedArtifacts", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;", "unclassifiedArtifacts", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIUnclassifiedPhotoArtifact;", "ignoredClassifiedArtifacts", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;ZLjava/util/List;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;ZZZLjava/lang/String;Lkotlin/time/Instant;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;ZLjava/util/List;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;ZZZLjava/lang/String;Lkotlin/time/Instant;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getCameraMode", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;", "()Z", "getAttachments", "()Ljava/util/List;", "getSelectedAttachmentType", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "getAutoCapturePhoto", "getCaptureResultMessage", "getStartTime", "()Lkotlin/time/Instant;", "getClassifiedArtifacts", "getUnclassifiedArtifacts", "getIgnoredClassifiedArtifacts", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$photos", "$serializer", "Companion", "photos"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FastPhotoAIModel {
    private final List<AttachmentHeader> attachments;
    private final boolean autoCapturePhoto;
    private final FusionAICameraMode cameraMode;
    private final String captureResultMessage;
    private final List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts;
    private final List<FusionAIClassifiedPhotoArtifact> ignoredClassifiedArtifacts;
    private final boolean isCaptureResultVisible;
    private final boolean isCapturingPhotos;
    private final boolean isFusionAICameraShowing;
    private final AttachmentClassificationType selectedAttachmentType;
    private final Instant startTime;
    private final String subTitle;
    private final String title;
    private final List<FusionAIUnclassifiedPhotoArtifact> unclassifiedArtifacts;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fastPhoto.viewModel.FastPhotoAIModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FastPhotoAIModel._childSerializers$_anonymous_();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fastPhoto.viewModel.FastPhotoAIModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FastPhotoAIModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fastPhoto.viewModel.FastPhotoAIModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FastPhotoAIModel._childSerializers$_anonymous_$1();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fastPhoto.viewModel.FastPhotoAIModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FastPhotoAIModel._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fastPhoto.viewModel.FastPhotoAIModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FastPhotoAIModel._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fastPhoto.viewModel.FastPhotoAIModel$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FastPhotoAIModel._childSerializers$_anonymous_$4();
        }
    })};

    public FastPhotoAIModel() {
        this((String) null, (String) null, (FusionAICameraMode) null, false, (List) null, (AttachmentClassificationType) null, false, false, false, (String) null, (Instant) null, (List) null, (List) null, (List) null, 16383, (DefaultConstructorMarker) null);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(FusionAIClassifiedPhotoArtifact$$serializer.INSTANCE);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCaptureResultMessage() {
        return this.captureResultMessage;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Instant getStartTime() {
        return this.startTime;
    }

    public final List<FusionAIClassifiedPhotoArtifact> component12() {
        return this.classifiedArtifacts;
    }

    public final List<FusionAIUnclassifiedPhotoArtifact> component13() {
        return this.unclassifiedArtifacts;
    }

    public final List<FusionAIClassifiedPhotoArtifact> component14() {
        return this.ignoredClassifiedArtifacts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FusionAICameraMode getCameraMode() {
        return this.cameraMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsFusionAICameraShowing() {
        return this.isFusionAICameraShowing;
    }

    public final List<AttachmentHeader> component5() {
        return this.attachments;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AttachmentClassificationType getSelectedAttachmentType() {
        return this.selectedAttachmentType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAutoCapturePhoto() {
        return this.autoCapturePhoto;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsCapturingPhotos() {
        return this.isCapturingPhotos;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsCaptureResultVisible() {
        return this.isCaptureResultVisible;
    }

    public final FastPhotoAIModel copy(String title, String subTitle, FusionAICameraMode cameraMode, boolean isFusionAICameraShowing, List<AttachmentHeader> attachments, AttachmentClassificationType selectedAttachmentType, boolean autoCapturePhoto, boolean isCapturingPhotos, boolean isCaptureResultVisible, String captureResultMessage, Instant startTime, List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts, List<FusionAIUnclassifiedPhotoArtifact> unclassifiedArtifacts, List<FusionAIClassifiedPhotoArtifact> ignoredClassifiedArtifacts) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(cameraMode, "cameraMode");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(captureResultMessage, "captureResultMessage");
        Intrinsics.checkNotNullParameter(classifiedArtifacts, "classifiedArtifacts");
        Intrinsics.checkNotNullParameter(unclassifiedArtifacts, "unclassifiedArtifacts");
        Intrinsics.checkNotNullParameter(ignoredClassifiedArtifacts, "ignoredClassifiedArtifacts");
        return new FastPhotoAIModel(title, subTitle, cameraMode, isFusionAICameraShowing, attachments, selectedAttachmentType, autoCapturePhoto, isCapturingPhotos, isCaptureResultVisible, captureResultMessage, startTime, classifiedArtifacts, unclassifiedArtifacts, ignoredClassifiedArtifacts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPhotoAIModel)) {
            return false;
        }
        FastPhotoAIModel fastPhotoAIModel = (FastPhotoAIModel) other;
        return Intrinsics.areEqual(this.title, fastPhotoAIModel.title) && Intrinsics.areEqual(this.subTitle, fastPhotoAIModel.subTitle) && this.cameraMode == fastPhotoAIModel.cameraMode && this.isFusionAICameraShowing == fastPhotoAIModel.isFusionAICameraShowing && Intrinsics.areEqual(this.attachments, fastPhotoAIModel.attachments) && this.selectedAttachmentType == fastPhotoAIModel.selectedAttachmentType && this.autoCapturePhoto == fastPhotoAIModel.autoCapturePhoto && this.isCapturingPhotos == fastPhotoAIModel.isCapturingPhotos && this.isCaptureResultVisible == fastPhotoAIModel.isCaptureResultVisible && Intrinsics.areEqual(this.captureResultMessage, fastPhotoAIModel.captureResultMessage) && Intrinsics.areEqual(this.startTime, fastPhotoAIModel.startTime) && Intrinsics.areEqual(this.classifiedArtifacts, fastPhotoAIModel.classifiedArtifacts) && Intrinsics.areEqual(this.unclassifiedArtifacts, fastPhotoAIModel.unclassifiedArtifacts) && Intrinsics.areEqual(this.ignoredClassifiedArtifacts, fastPhotoAIModel.ignoredClassifiedArtifacts);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.cameraMode.hashCode()) * 31) + Boolean.hashCode(this.isFusionAICameraShowing)) * 31) + this.attachments.hashCode()) * 31;
        AttachmentClassificationType attachmentClassificationType = this.selectedAttachmentType;
        int iHashCode2 = (((((((((iHashCode + (attachmentClassificationType == null ? 0 : attachmentClassificationType.hashCode())) * 31) + Boolean.hashCode(this.autoCapturePhoto)) * 31) + Boolean.hashCode(this.isCapturingPhotos)) * 31) + Boolean.hashCode(this.isCaptureResultVisible)) * 31) + this.captureResultMessage.hashCode()) * 31;
        Instant instant = this.startTime;
        return ((((((iHashCode2 + (instant != null ? instant.hashCode() : 0)) * 31) + this.classifiedArtifacts.hashCode()) * 31) + this.unclassifiedArtifacts.hashCode()) * 31) + this.ignoredClassifiedArtifacts.hashCode();
    }

    public String toString() {
        return "FastPhotoAIModel(title=" + this.title + ", subTitle=" + this.subTitle + ", cameraMode=" + this.cameraMode + ", isFusionAICameraShowing=" + this.isFusionAICameraShowing + ", attachments=" + this.attachments + ", selectedAttachmentType=" + this.selectedAttachmentType + ", autoCapturePhoto=" + this.autoCapturePhoto + ", isCapturingPhotos=" + this.isCapturingPhotos + ", isCaptureResultVisible=" + this.isCaptureResultVisible + ", captureResultMessage=" + this.captureResultMessage + ", startTime=" + this.startTime + ", classifiedArtifacts=" + this.classifiedArtifacts + ", unclassifiedArtifacts=" + this.unclassifiedArtifacts + ", ignoredClassifiedArtifacts=" + this.ignoredClassifiedArtifacts + ")";
    }

    /* JADX INFO: compiled from: FastPhotoAIModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fastPhoto/viewModel/FastPhotoAIModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fastPhoto/viewModel/FastPhotoAIModel;", "photos"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FastPhotoAIModel> serializer() {
            return FastPhotoAIModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FastPhotoAIModel(int i, String str, String str2, FusionAICameraMode fusionAICameraMode, boolean z, List list, AttachmentClassificationType attachmentClassificationType, boolean z2, boolean z3, boolean z4, String str3, Instant instant, List list2, List list3, List list4, SerializationConstructorMarker serializationConstructorMarker) {
        this.title = (i & 1) == 0 ? "360° Fast Photo" : str;
        if ((i & 2) == 0) {
            this.subTitle = "Rapidly capture photos with automatic labeling";
        } else {
            this.subTitle = str2;
        }
        if ((i & 4) == 0) {
            this.cameraMode = FusionAICameraMode.AI;
        } else {
            this.cameraMode = fusionAICameraMode;
        }
        if ((i & 8) == 0) {
            this.isFusionAICameraShowing = true;
        } else {
            this.isFusionAICameraShowing = z;
        }
        if ((i & 16) == 0) {
            this.attachments = CollectionsKt.emptyList();
        } else {
            this.attachments = list;
        }
        if ((i & 32) == 0) {
            this.selectedAttachmentType = null;
        } else {
            this.selectedAttachmentType = attachmentClassificationType;
        }
        if ((i & 64) == 0) {
            this.autoCapturePhoto = false;
        } else {
            this.autoCapturePhoto = z2;
        }
        if ((i & 128) == 0) {
            this.isCapturingPhotos = false;
        } else {
            this.isCapturingPhotos = z3;
        }
        if ((i & 256) == 0) {
            this.isCaptureResultVisible = false;
        } else {
            this.isCaptureResultVisible = z4;
        }
        if ((i & 512) == 0) {
            this.captureResultMessage = "";
        } else {
            this.captureResultMessage = str3;
        }
        if ((i & 1024) == 0) {
            this.startTime = null;
        } else {
            this.startTime = instant;
        }
        if ((i & 2048) == 0) {
            this.classifiedArtifacts = CollectionsKt.emptyList();
        } else {
            this.classifiedArtifacts = list2;
        }
        if ((i & 4096) == 0) {
            this.unclassifiedArtifacts = CollectionsKt.emptyList();
        } else {
            this.unclassifiedArtifacts = list3;
        }
        this.ignoredClassifiedArtifacts = (i & 8192) == 0 ? CollectionsKt.emptyList() : list4;
    }

    public FastPhotoAIModel(String title, String subTitle, FusionAICameraMode cameraMode, boolean z, List<AttachmentHeader> attachments, AttachmentClassificationType attachmentClassificationType, boolean z2, boolean z3, boolean z4, String captureResultMessage, Instant instant, List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts, List<FusionAIUnclassifiedPhotoArtifact> unclassifiedArtifacts, List<FusionAIClassifiedPhotoArtifact> ignoredClassifiedArtifacts) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(cameraMode, "cameraMode");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(captureResultMessage, "captureResultMessage");
        Intrinsics.checkNotNullParameter(classifiedArtifacts, "classifiedArtifacts");
        Intrinsics.checkNotNullParameter(unclassifiedArtifacts, "unclassifiedArtifacts");
        Intrinsics.checkNotNullParameter(ignoredClassifiedArtifacts, "ignoredClassifiedArtifacts");
        this.title = title;
        this.subTitle = subTitle;
        this.cameraMode = cameraMode;
        this.isFusionAICameraShowing = z;
        this.attachments = attachments;
        this.selectedAttachmentType = attachmentClassificationType;
        this.autoCapturePhoto = z2;
        this.isCapturingPhotos = z3;
        this.isCaptureResultVisible = z4;
        this.captureResultMessage = captureResultMessage;
        this.startTime = instant;
        this.classifiedArtifacts = classifiedArtifacts;
        this.unclassifiedArtifacts = unclassifiedArtifacts;
        this.ignoredClassifiedArtifacts = ignoredClassifiedArtifacts;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$photos(FastPhotoAIModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.title, "360° Fast Photo")) {
            output.encodeStringElement(serialDesc, 0, self.title);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.subTitle, "Rapidly capture photos with automatic labeling")) {
            output.encodeStringElement(serialDesc, 1, self.subTitle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.cameraMode != FusionAICameraMode.AI) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.cameraMode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !self.isFusionAICameraShowing) {
            output.encodeBooleanElement(serialDesc, 3, self.isFusionAICameraShowing);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.attachments, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.attachments);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.selectedAttachmentType != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.selectedAttachmentType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.autoCapturePhoto) {
            output.encodeBooleanElement(serialDesc, 6, self.autoCapturePhoto);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.isCapturingPhotos) {
            output.encodeBooleanElement(serialDesc, 7, self.isCapturingPhotos);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.isCaptureResultVisible) {
            output.encodeBooleanElement(serialDesc, 8, self.isCaptureResultVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.captureResultMessage, "")) {
            output.encodeStringElement(serialDesc, 9, self.captureResultMessage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.startTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, InstantSerializer.INSTANCE, self.startTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.classifiedArtifacts, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.classifiedArtifacts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !Intrinsics.areEqual(self.unclassifiedArtifacts, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.unclassifiedArtifacts);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 13) && Intrinsics.areEqual(self.ignoredClassifiedArtifacts, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.ignoredClassifiedArtifacts);
    }

    public /* synthetic */ FastPhotoAIModel(String str, String str2, FusionAICameraMode fusionAICameraMode, boolean z, List list, AttachmentClassificationType attachmentClassificationType, boolean z2, boolean z3, boolean z4, String str3, Instant instant, List list2, List list3, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "360° Fast Photo" : str, (i & 2) != 0 ? "Rapidly capture photos with automatic labeling" : str2, (i & 4) != 0 ? FusionAICameraMode.AI : fusionAICameraMode, (i & 8) != 0 ? true : z, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? null : attachmentClassificationType, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? false : z3, (i & 256) == 0 ? z4 : false, (i & 512) != 0 ? "" : str3, (i & 1024) == 0 ? instant : null, (i & 2048) != 0 ? CollectionsKt.emptyList() : list2, (i & 4096) != 0 ? CollectionsKt.emptyList() : list3, (i & 8192) != 0 ? CollectionsKt.emptyList() : list4);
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

    public final boolean isFusionAICameraShowing() {
        return this.isFusionAICameraShowing;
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

    public final List<FusionAIClassifiedPhotoArtifact> getIgnoredClassifiedArtifacts() {
        return this.ignoredClassifiedArtifacts;
    }
}
