package com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModelKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FusionAIJumpstartModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartWorkflowStepId;", "", "id", "", "label", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "UploadArtifacts", "AnalyzeVideo", "ClassifyPhotos", "LabelPhotos", "DecodeVin", "LocateAssignment", "ApplyBuildsheet", "MergeAssignment", "CreateEstimate", "toWorkflowStep", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartWorkflowStep;", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkflowStepStatus;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum FusionAIJumpstartWorkflowStepId {
    UploadArtifacts("upload_artifacts", "Uploading artifacts..."),
    AnalyzeVideo("analyze_video", "Analyzing Video..."),
    ClassifyPhotos("classify_photos", "Classifying Photos..."),
    LabelPhotos("label_photos", "Labelling Photos..."),
    DecodeVin("decode_vin", BaseVinScanStepViewModelKt.decodeMsg),
    LocateAssignment("locate_assignment", "Locating Assignment..."),
    ApplyBuildsheet("apply_buildsheet", "Applying BuildSheets..."),
    MergeAssignment("merge_assignment", "Merging assignment..."),
    CreateEstimate("create_estimate", "Writing estimate...");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String id;
    private final String label;

    public static EnumEntries<FusionAIJumpstartWorkflowStepId> getEntries() {
        return $ENTRIES;
    }

    FusionAIJumpstartWorkflowStepId(String str, String str2) {
        this.id = str;
        this.label = str2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public static /* synthetic */ FusionAIJumpstartWorkflowStep toWorkflowStep$default(FusionAIJumpstartWorkflowStepId fusionAIJumpstartWorkflowStepId, FusionAIWorkflowStepStatus fusionAIWorkflowStepStatus, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toWorkflowStep");
        }
        if ((i & 1) != 0) {
            fusionAIWorkflowStepStatus = FusionAIWorkflowStepStatus.NotStarted;
        }
        return fusionAIJumpstartWorkflowStepId.toWorkflowStep(fusionAIWorkflowStepStatus);
    }

    public final FusionAIJumpstartWorkflowStep toWorkflowStep(FusionAIWorkflowStepStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new FusionAIJumpstartWorkflowStep(this.id, this.label, status, (String) null, 8, (DefaultConstructorMarker) null);
    }
}
