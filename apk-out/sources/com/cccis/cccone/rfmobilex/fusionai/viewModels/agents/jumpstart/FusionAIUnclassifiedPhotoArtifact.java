package com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact$$serializer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: FusionAIJumpstartModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIUnclassifiedPhotoArtifact;", "", "predictionProbability", "", "artifact", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "<init>", "(FLcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IFLcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPredictionProbability", "()F", "getArtifact", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIUnclassifiedPhotoArtifact {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final FusionAIArtifact artifact;
    private final float predictionProbability;

    public static /* synthetic */ FusionAIUnclassifiedPhotoArtifact copy$default(FusionAIUnclassifiedPhotoArtifact fusionAIUnclassifiedPhotoArtifact, float f, FusionAIArtifact fusionAIArtifact, int i, Object obj) {
        if ((i & 1) != 0) {
            f = fusionAIUnclassifiedPhotoArtifact.predictionProbability;
        }
        if ((i & 2) != 0) {
            fusionAIArtifact = fusionAIUnclassifiedPhotoArtifact.artifact;
        }
        return fusionAIUnclassifiedPhotoArtifact.copy(f, fusionAIArtifact);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getPredictionProbability() {
        return this.predictionProbability;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FusionAIArtifact getArtifact() {
        return this.artifact;
    }

    public final FusionAIUnclassifiedPhotoArtifact copy(float predictionProbability, FusionAIArtifact artifact) {
        Intrinsics.checkNotNullParameter(artifact, "artifact");
        return new FusionAIUnclassifiedPhotoArtifact(predictionProbability, artifact);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIUnclassifiedPhotoArtifact)) {
            return false;
        }
        FusionAIUnclassifiedPhotoArtifact fusionAIUnclassifiedPhotoArtifact = (FusionAIUnclassifiedPhotoArtifact) other;
        return Float.compare(this.predictionProbability, fusionAIUnclassifiedPhotoArtifact.predictionProbability) == 0 && Intrinsics.areEqual(this.artifact, fusionAIUnclassifiedPhotoArtifact.artifact);
    }

    public int hashCode() {
        return (Float.hashCode(this.predictionProbability) * 31) + this.artifact.hashCode();
    }

    public String toString() {
        return "FusionAIUnclassifiedPhotoArtifact(predictionProbability=" + this.predictionProbability + ", artifact=" + this.artifact + ")";
    }

    /* JADX INFO: compiled from: FusionAIJumpstartModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIUnclassifiedPhotoArtifact$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIUnclassifiedPhotoArtifact;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIUnclassifiedPhotoArtifact> serializer() {
            return FusionAIUnclassifiedPhotoArtifact$$serializer.INSTANCE;
        }
    }

    public FusionAIUnclassifiedPhotoArtifact(float f, FusionAIArtifact artifact) {
        Intrinsics.checkNotNullParameter(artifact, "artifact");
        this.predictionProbability = f;
        this.artifact = artifact;
    }

    public /* synthetic */ FusionAIUnclassifiedPhotoArtifact(int i, float f, FusionAIArtifact fusionAIArtifact, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, FusionAIUnclassifiedPhotoArtifact$$serializer.INSTANCE.getDescriptor());
        }
        this.predictionProbability = f;
        this.artifact = fusionAIArtifact;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIUnclassifiedPhotoArtifact self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeFloatElement(serialDesc, 0, self.predictionProbability);
        output.encodeSerializableElement(serialDesc, 1, FusionAIArtifact$$serializer.INSTANCE, self.artifact);
    }

    public final float getPredictionProbability() {
        return this.predictionProbability;
    }

    public final FusionAIArtifact getArtifact() {
        return this.artifact;
    }
}
