package com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart;

import androidx.core.app.NotificationCompat;
import io.ktor.http.LinkHeader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FusionAIJumpstartModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006)"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartWorkflowStep;", "", "id", "", LinkHeader.Parameters.Title, NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkflowStepStatus;", "parentWorkfileStepId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkflowStepStatus;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkflowStepStatus;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getTitle", "getStatus", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkflowStepStatus;", "getParentWorkfileStepId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIJumpstartWorkflowStep {
    private final String id;
    private final String parentWorkfileStepId;
    private final FusionAIWorkflowStepStatus status;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartWorkflowStep$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIJumpstartWorkflowStep._childSerializers$_anonymous_();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return FusionAIWorkflowStepStatus.INSTANCE.serializer();
    }

    public static /* synthetic */ FusionAIJumpstartWorkflowStep copy$default(FusionAIJumpstartWorkflowStep fusionAIJumpstartWorkflowStep, String str, String str2, FusionAIWorkflowStepStatus fusionAIWorkflowStepStatus, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fusionAIJumpstartWorkflowStep.id;
        }
        if ((i & 2) != 0) {
            str2 = fusionAIJumpstartWorkflowStep.title;
        }
        if ((i & 4) != 0) {
            fusionAIWorkflowStepStatus = fusionAIJumpstartWorkflowStep.status;
        }
        if ((i & 8) != 0) {
            str3 = fusionAIJumpstartWorkflowStep.parentWorkfileStepId;
        }
        return fusionAIJumpstartWorkflowStep.copy(str, str2, fusionAIWorkflowStepStatus, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FusionAIWorkflowStepStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParentWorkfileStepId() {
        return this.parentWorkfileStepId;
    }

    public final FusionAIJumpstartWorkflowStep copy(String id, String title, FusionAIWorkflowStepStatus status, String parentWorkfileStepId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(status, "status");
        return new FusionAIJumpstartWorkflowStep(id, title, status, parentWorkfileStepId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIJumpstartWorkflowStep)) {
            return false;
        }
        FusionAIJumpstartWorkflowStep fusionAIJumpstartWorkflowStep = (FusionAIJumpstartWorkflowStep) other;
        return Intrinsics.areEqual(this.id, fusionAIJumpstartWorkflowStep.id) && Intrinsics.areEqual(this.title, fusionAIJumpstartWorkflowStep.title) && this.status == fusionAIJumpstartWorkflowStep.status && Intrinsics.areEqual(this.parentWorkfileStepId, fusionAIJumpstartWorkflowStep.parentWorkfileStepId);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.status.hashCode()) * 31;
        String str = this.parentWorkfileStepId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FusionAIJumpstartWorkflowStep(id=" + this.id + ", title=" + this.title + ", status=" + this.status + ", parentWorkfileStepId=" + this.parentWorkfileStepId + ")";
    }

    /* JADX INFO: compiled from: FusionAIJumpstartModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartWorkflowStep$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartWorkflowStep;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIJumpstartWorkflowStep> serializer() {
            return FusionAIJumpstartWorkflowStep$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FusionAIJumpstartWorkflowStep(int i, String str, String str2, FusionAIWorkflowStepStatus fusionAIWorkflowStepStatus, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, FusionAIJumpstartWorkflowStep$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.title = str2;
        this.status = fusionAIWorkflowStepStatus;
        if ((i & 8) == 0) {
            this.parentWorkfileStepId = null;
        } else {
            this.parentWorkfileStepId = str3;
        }
    }

    public FusionAIJumpstartWorkflowStep(String id, String title, FusionAIWorkflowStepStatus status, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.title = title;
        this.status = status;
        this.parentWorkfileStepId = str;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIJumpstartWorkflowStep self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.title);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.status);
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.parentWorkfileStepId == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.parentWorkfileStepId);
    }

    public /* synthetic */ FusionAIJumpstartWorkflowStep(String str, String str2, FusionAIWorkflowStepStatus fusionAIWorkflowStepStatus, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, fusionAIWorkflowStepStatus, (i & 8) != 0 ? null : str3);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final FusionAIWorkflowStepStatus getStatus() {
        return this.status;
    }

    public final String getParentWorkfileStepId() {
        return this.parentWorkfileStepId;
    }
}
