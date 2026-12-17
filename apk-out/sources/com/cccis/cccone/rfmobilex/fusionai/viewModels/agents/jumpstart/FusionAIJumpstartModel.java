package com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart;

import androidx.core.app.FrameMetricsAggregator;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact$$serializer;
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
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: FusionAIJumpstartModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002@AB\u0081\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014B\u008b\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0013\u0010\u0019J\u0006\u0010)\u001a\u00020\u0005J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0083\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u00104\u001a\u00020\u00032\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u00020\u0016HÖ\u0081\u0004J\n\u00107\u001a\u00020\u0005HÖ\u0081\u0004J%\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0001¢\u0006\u0002\b?R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006B"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartModel;", "", "captureVideo", "", "fusionSessionId", "", "artifacts", "", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "classifiedArtifacts", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;", "workflowSteps", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartWorkflowStep;", "workflowOutputs", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkflowutputItem;", "workfileInfo", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkfileInfo;", "selectedArtifact", "selectedClassifiedArtifact", "<init>", "(ZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkfileInfo;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkfileInfo;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCaptureVideo", "()Z", "getFusionSessionId", "()Ljava/lang/String;", "getArtifacts", "()Ljava/util/List;", "getClassifiedArtifacts", "getWorkflowSteps", "getWorkflowOutputs", "getWorkfileInfo", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkfileInfo;", "getSelectedArtifact", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "getSelectedClassifiedArtifact", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "Companion", "$serializer", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIJumpstartModel {
    private final List<FusionAIArtifact> artifacts;
    private final boolean captureVideo;
    private final List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts;
    private final String fusionSessionId;
    private final FusionAIArtifact selectedArtifact;
    private final FusionAIClassifiedPhotoArtifact selectedClassifiedArtifact;
    private final FusionAIWorkfileInfo workfileInfo;
    private final List<FusionAIWorkflowutputItem> workflowOutputs;
    private final List<FusionAIJumpstartWorkflowStep> workflowSteps;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIJumpstartModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIJumpstartModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIJumpstartModel._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIJumpstartModel._childSerializers$_anonymous_$2();
        }
    }), null, null, null};

    public FusionAIJumpstartModel() {
        this(false, (String) null, (List) null, (List) null, (List) null, (List) null, (FusionAIWorkfileInfo) null, (FusionAIArtifact) null, (FusionAIClassifiedPhotoArtifact) null, FrameMetricsAggregator.EVERY_DURATION, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(FusionAIArtifact$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(FusionAIClassifiedPhotoArtifact$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(FusionAIJumpstartWorkflowStep$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(FusionAIWorkflowutputItem$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FusionAIJumpstartModel copy$default(FusionAIJumpstartModel fusionAIJumpstartModel, boolean z, String str, List list, List list2, List list3, List list4, FusionAIWorkfileInfo fusionAIWorkfileInfo, FusionAIArtifact fusionAIArtifact, FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact, int i, Object obj) {
        if ((i & 1) != 0) {
            z = fusionAIJumpstartModel.captureVideo;
        }
        if ((i & 2) != 0) {
            str = fusionAIJumpstartModel.fusionSessionId;
        }
        if ((i & 4) != 0) {
            list = fusionAIJumpstartModel.artifacts;
        }
        if ((i & 8) != 0) {
            list2 = fusionAIJumpstartModel.classifiedArtifacts;
        }
        if ((i & 16) != 0) {
            list3 = fusionAIJumpstartModel.workflowSteps;
        }
        if ((i & 32) != 0) {
            list4 = fusionAIJumpstartModel.workflowOutputs;
        }
        if ((i & 64) != 0) {
            fusionAIWorkfileInfo = fusionAIJumpstartModel.workfileInfo;
        }
        if ((i & 128) != 0) {
            fusionAIArtifact = fusionAIJumpstartModel.selectedArtifact;
        }
        if ((i & 256) != 0) {
            fusionAIClassifiedPhotoArtifact = fusionAIJumpstartModel.selectedClassifiedArtifact;
        }
        FusionAIArtifact fusionAIArtifact2 = fusionAIArtifact;
        FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact2 = fusionAIClassifiedPhotoArtifact;
        List list5 = list4;
        FusionAIWorkfileInfo fusionAIWorkfileInfo2 = fusionAIWorkfileInfo;
        List list6 = list3;
        List list7 = list;
        return fusionAIJumpstartModel.copy(z, str, list7, list2, list6, list5, fusionAIWorkfileInfo2, fusionAIArtifact2, fusionAIClassifiedPhotoArtifact2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCaptureVideo() {
        return this.captureVideo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFusionSessionId() {
        return this.fusionSessionId;
    }

    public final List<FusionAIArtifact> component3() {
        return this.artifacts;
    }

    public final List<FusionAIClassifiedPhotoArtifact> component4() {
        return this.classifiedArtifacts;
    }

    public final List<FusionAIJumpstartWorkflowStep> component5() {
        return this.workflowSteps;
    }

    public final List<FusionAIWorkflowutputItem> component6() {
        return this.workflowOutputs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FusionAIWorkfileInfo getWorkfileInfo() {
        return this.workfileInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FusionAIArtifact getSelectedArtifact() {
        return this.selectedArtifact;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final FusionAIClassifiedPhotoArtifact getSelectedClassifiedArtifact() {
        return this.selectedClassifiedArtifact;
    }

    public final FusionAIJumpstartModel copy(boolean captureVideo, String fusionSessionId, List<FusionAIArtifact> artifacts, List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts, List<FusionAIJumpstartWorkflowStep> workflowSteps, List<FusionAIWorkflowutputItem> workflowOutputs, FusionAIWorkfileInfo workfileInfo, FusionAIArtifact selectedArtifact, FusionAIClassifiedPhotoArtifact selectedClassifiedArtifact) {
        Intrinsics.checkNotNullParameter(artifacts, "artifacts");
        Intrinsics.checkNotNullParameter(classifiedArtifacts, "classifiedArtifacts");
        Intrinsics.checkNotNullParameter(workflowSteps, "workflowSteps");
        Intrinsics.checkNotNullParameter(workflowOutputs, "workflowOutputs");
        return new FusionAIJumpstartModel(captureVideo, fusionSessionId, artifacts, classifiedArtifacts, workflowSteps, workflowOutputs, workfileInfo, selectedArtifact, selectedClassifiedArtifact);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIJumpstartModel)) {
            return false;
        }
        FusionAIJumpstartModel fusionAIJumpstartModel = (FusionAIJumpstartModel) other;
        return this.captureVideo == fusionAIJumpstartModel.captureVideo && Intrinsics.areEqual(this.fusionSessionId, fusionAIJumpstartModel.fusionSessionId) && Intrinsics.areEqual(this.artifacts, fusionAIJumpstartModel.artifacts) && Intrinsics.areEqual(this.classifiedArtifacts, fusionAIJumpstartModel.classifiedArtifacts) && Intrinsics.areEqual(this.workflowSteps, fusionAIJumpstartModel.workflowSteps) && Intrinsics.areEqual(this.workflowOutputs, fusionAIJumpstartModel.workflowOutputs) && Intrinsics.areEqual(this.workfileInfo, fusionAIJumpstartModel.workfileInfo) && Intrinsics.areEqual(this.selectedArtifact, fusionAIJumpstartModel.selectedArtifact) && Intrinsics.areEqual(this.selectedClassifiedArtifact, fusionAIJumpstartModel.selectedClassifiedArtifact);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.captureVideo) * 31;
        String str = this.fusionSessionId;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.artifacts.hashCode()) * 31) + this.classifiedArtifacts.hashCode()) * 31) + this.workflowSteps.hashCode()) * 31) + this.workflowOutputs.hashCode()) * 31;
        FusionAIWorkfileInfo fusionAIWorkfileInfo = this.workfileInfo;
        int iHashCode3 = (iHashCode2 + (fusionAIWorkfileInfo == null ? 0 : fusionAIWorkfileInfo.hashCode())) * 31;
        FusionAIArtifact fusionAIArtifact = this.selectedArtifact;
        int iHashCode4 = (iHashCode3 + (fusionAIArtifact == null ? 0 : fusionAIArtifact.hashCode())) * 31;
        FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact = this.selectedClassifiedArtifact;
        return iHashCode4 + (fusionAIClassifiedPhotoArtifact != null ? fusionAIClassifiedPhotoArtifact.hashCode() : 0);
    }

    public String toString() {
        return "FusionAIJumpstartModel(captureVideo=" + this.captureVideo + ", fusionSessionId=" + this.fusionSessionId + ", artifacts=" + this.artifacts + ", classifiedArtifacts=" + this.classifiedArtifacts + ", workflowSteps=" + this.workflowSteps + ", workflowOutputs=" + this.workflowOutputs + ", workfileInfo=" + this.workfileInfo + ", selectedArtifact=" + this.selectedArtifact + ", selectedClassifiedArtifact=" + this.selectedClassifiedArtifact + ")";
    }

    public /* synthetic */ FusionAIJumpstartModel(int i, boolean z, String str, List list, List list2, List list3, List list4, FusionAIWorkfileInfo fusionAIWorkfileInfo, FusionAIArtifact fusionAIArtifact, FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact, SerializationConstructorMarker serializationConstructorMarker) {
        this.captureVideo = (i & 1) == 0 ? true : z;
        if ((i & 2) == 0) {
            this.fusionSessionId = null;
        } else {
            this.fusionSessionId = str;
        }
        if ((i & 4) == 0) {
            this.artifacts = CollectionsKt.emptyList();
        } else {
            this.artifacts = list;
        }
        if ((i & 8) == 0) {
            this.classifiedArtifacts = CollectionsKt.emptyList();
        } else {
            this.classifiedArtifacts = list2;
        }
        if ((i & 16) == 0) {
            this.workflowSteps = CollectionsKt.emptyList();
        } else {
            this.workflowSteps = list3;
        }
        if ((i & 32) == 0) {
            this.workflowOutputs = CollectionsKt.emptyList();
        } else {
            this.workflowOutputs = list4;
        }
        if ((i & 64) == 0) {
            this.workfileInfo = null;
        } else {
            this.workfileInfo = fusionAIWorkfileInfo;
        }
        if ((i & 128) == 0) {
            this.selectedArtifact = null;
        } else {
            this.selectedArtifact = fusionAIArtifact;
        }
        if ((i & 256) == 0) {
            this.selectedClassifiedArtifact = null;
        } else {
            this.selectedClassifiedArtifact = fusionAIClassifiedPhotoArtifact;
        }
    }

    public FusionAIJumpstartModel(boolean z, String str, List<FusionAIArtifact> artifacts, List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts, List<FusionAIJumpstartWorkflowStep> workflowSteps, List<FusionAIWorkflowutputItem> workflowOutputs, FusionAIWorkfileInfo fusionAIWorkfileInfo, FusionAIArtifact fusionAIArtifact, FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact) {
        Intrinsics.checkNotNullParameter(artifacts, "artifacts");
        Intrinsics.checkNotNullParameter(classifiedArtifacts, "classifiedArtifacts");
        Intrinsics.checkNotNullParameter(workflowSteps, "workflowSteps");
        Intrinsics.checkNotNullParameter(workflowOutputs, "workflowOutputs");
        this.captureVideo = z;
        this.fusionSessionId = str;
        this.artifacts = artifacts;
        this.classifiedArtifacts = classifiedArtifacts;
        this.workflowSteps = workflowSteps;
        this.workflowOutputs = workflowOutputs;
        this.workfileInfo = fusionAIWorkfileInfo;
        this.selectedArtifact = fusionAIArtifact;
        this.selectedClassifiedArtifact = fusionAIClassifiedPhotoArtifact;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIJumpstartModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !self.captureVideo) {
            output.encodeBooleanElement(serialDesc, 0, self.captureVideo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.fusionSessionId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.fusionSessionId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.artifacts, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.artifacts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.classifiedArtifacts, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.classifiedArtifacts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.workflowSteps, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.workflowSteps);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.workflowOutputs, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.workflowOutputs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.workfileInfo != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, FusionAIWorkfileInfo$$serializer.INSTANCE, self.workfileInfo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.selectedArtifact != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, FusionAIArtifact$$serializer.INSTANCE, self.selectedArtifact);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.selectedClassifiedArtifact == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, FusionAIClassifiedPhotoArtifact$$serializer.INSTANCE, self.selectedClassifiedArtifact);
    }

    public final boolean getCaptureVideo() {
        return this.captureVideo;
    }

    public final String getFusionSessionId() {
        return this.fusionSessionId;
    }

    public /* synthetic */ FusionAIJumpstartModel(boolean z, String str, List list, List list2, List list3, List list4, FusionAIWorkfileInfo fusionAIWorkfileInfo, FusionAIArtifact fusionAIArtifact, FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2, (i & 16) != 0 ? CollectionsKt.emptyList() : list3, (i & 32) != 0 ? CollectionsKt.emptyList() : list4, (i & 64) != 0 ? null : fusionAIWorkfileInfo, (i & 128) != 0 ? null : fusionAIArtifact, (i & 256) != 0 ? null : fusionAIClassifiedPhotoArtifact);
    }

    public final List<FusionAIArtifact> getArtifacts() {
        return this.artifacts;
    }

    public final List<FusionAIClassifiedPhotoArtifact> getClassifiedArtifacts() {
        return this.classifiedArtifacts;
    }

    public final List<FusionAIJumpstartWorkflowStep> getWorkflowSteps() {
        return this.workflowSteps;
    }

    public final List<FusionAIWorkflowutputItem> getWorkflowOutputs() {
        return this.workflowOutputs;
    }

    public final FusionAIWorkfileInfo getWorkfileInfo() {
        return this.workfileInfo;
    }

    public final FusionAIArtifact getSelectedArtifact() {
        return this.selectedArtifact;
    }

    public final FusionAIClassifiedPhotoArtifact getSelectedClassifiedArtifact() {
        return this.selectedClassifiedArtifact;
    }

    public final String toJson() {
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        return companion.encodeToString(INSTANCE.serializer(), this);
    }

    /* JADX INFO: compiled from: FusionAIJumpstartModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartModel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartModel;", "json", "", "serializer", "Lkotlinx/serialization/KSerializer;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIJumpstartModel> serializer() {
            return FusionAIJumpstartModel$$serializer.INSTANCE;
        }

        public final FusionAIJumpstartModel fromJson(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            return (FusionAIJumpstartModel) companion.decodeFromString(FusionAIJumpstartModel.INSTANCE.serializer(), json);
        }
    }
}
