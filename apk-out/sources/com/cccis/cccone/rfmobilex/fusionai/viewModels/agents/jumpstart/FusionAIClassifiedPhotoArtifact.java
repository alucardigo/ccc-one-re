package com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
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

/* JADX INFO: compiled from: FusionAIJumpstartModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bBA\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\u0006\u0010\u0019\u001a\u00020\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\rHÖ\u0081\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u00060"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;", "", "classification", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "predictionProbability", "", "artifact", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "framePrediction", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;FLcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;FLcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getClassification", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "getPredictionProbability", "()F", "getArtifact", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "getFramePrediction", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;", "toUnclassifiedPhotoArtifact", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIUnclassifiedPhotoArtifact;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIClassifiedPhotoArtifact {
    private final FusionAIArtifact artifact;
    private final PhotoPredictionClassification classification;
    private final OmniTagFramePrediction framePrediction;
    private final float predictionProbability;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIClassifiedPhotoArtifact$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIClassifiedPhotoArtifact._childSerializers$_anonymous_();
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PhotoPredictionClassification.INSTANCE.serializer();
    }

    public static /* synthetic */ FusionAIClassifiedPhotoArtifact copy$default(FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact, PhotoPredictionClassification photoPredictionClassification, float f, FusionAIArtifact fusionAIArtifact, OmniTagFramePrediction omniTagFramePrediction, int i, Object obj) {
        if ((i & 1) != 0) {
            photoPredictionClassification = fusionAIClassifiedPhotoArtifact.classification;
        }
        if ((i & 2) != 0) {
            f = fusionAIClassifiedPhotoArtifact.predictionProbability;
        }
        if ((i & 4) != 0) {
            fusionAIArtifact = fusionAIClassifiedPhotoArtifact.artifact;
        }
        if ((i & 8) != 0) {
            omniTagFramePrediction = fusionAIClassifiedPhotoArtifact.framePrediction;
        }
        return fusionAIClassifiedPhotoArtifact.copy(photoPredictionClassification, f, fusionAIArtifact, omniTagFramePrediction);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhotoPredictionClassification getClassification() {
        return this.classification;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getPredictionProbability() {
        return this.predictionProbability;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FusionAIArtifact getArtifact() {
        return this.artifact;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OmniTagFramePrediction getFramePrediction() {
        return this.framePrediction;
    }

    public final FusionAIClassifiedPhotoArtifact copy(PhotoPredictionClassification classification, float predictionProbability, FusionAIArtifact artifact, OmniTagFramePrediction framePrediction) {
        Intrinsics.checkNotNullParameter(classification, "classification");
        Intrinsics.checkNotNullParameter(artifact, "artifact");
        return new FusionAIClassifiedPhotoArtifact(classification, predictionProbability, artifact, framePrediction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIClassifiedPhotoArtifact)) {
            return false;
        }
        FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact = (FusionAIClassifiedPhotoArtifact) other;
        return this.classification == fusionAIClassifiedPhotoArtifact.classification && Float.compare(this.predictionProbability, fusionAIClassifiedPhotoArtifact.predictionProbability) == 0 && Intrinsics.areEqual(this.artifact, fusionAIClassifiedPhotoArtifact.artifact) && Intrinsics.areEqual(this.framePrediction, fusionAIClassifiedPhotoArtifact.framePrediction);
    }

    public int hashCode() {
        int iHashCode = ((((this.classification.hashCode() * 31) + Float.hashCode(this.predictionProbability)) * 31) + this.artifact.hashCode()) * 31;
        OmniTagFramePrediction omniTagFramePrediction = this.framePrediction;
        return iHashCode + (omniTagFramePrediction == null ? 0 : omniTagFramePrediction.hashCode());
    }

    public String toString() {
        return "FusionAIClassifiedPhotoArtifact(classification=" + this.classification + ", predictionProbability=" + this.predictionProbability + ", artifact=" + this.artifact + ", framePrediction=" + this.framePrediction + ")";
    }

    /* JADX INFO: compiled from: FusionAIJumpstartModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIClassifiedPhotoArtifact> serializer() {
            return FusionAIClassifiedPhotoArtifact$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FusionAIClassifiedPhotoArtifact(int i, PhotoPredictionClassification photoPredictionClassification, float f, FusionAIArtifact fusionAIArtifact, OmniTagFramePrediction omniTagFramePrediction, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, FusionAIClassifiedPhotoArtifact$$serializer.INSTANCE.getDescriptor());
        }
        this.classification = photoPredictionClassification;
        this.predictionProbability = f;
        this.artifact = fusionAIArtifact;
        if ((i & 8) == 0) {
            this.framePrediction = null;
        } else {
            this.framePrediction = omniTagFramePrediction;
        }
    }

    public FusionAIClassifiedPhotoArtifact(PhotoPredictionClassification classification, float f, FusionAIArtifact artifact, OmniTagFramePrediction omniTagFramePrediction) {
        Intrinsics.checkNotNullParameter(classification, "classification");
        Intrinsics.checkNotNullParameter(artifact, "artifact");
        this.classification = classification;
        this.predictionProbability = f;
        this.artifact = artifact;
        this.framePrediction = omniTagFramePrediction;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIClassifiedPhotoArtifact self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.classification);
        output.encodeFloatElement(serialDesc, 1, self.predictionProbability);
        output.encodeSerializableElement(serialDesc, 2, FusionAIArtifact$$serializer.INSTANCE, self.artifact);
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.framePrediction == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, OmniTagFramePrediction$$serializer.INSTANCE, self.framePrediction);
    }

    public /* synthetic */ FusionAIClassifiedPhotoArtifact(PhotoPredictionClassification photoPredictionClassification, float f, FusionAIArtifact fusionAIArtifact, OmniTagFramePrediction omniTagFramePrediction, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(photoPredictionClassification, f, fusionAIArtifact, (i & 8) != 0 ? null : omniTagFramePrediction);
    }

    public final PhotoPredictionClassification getClassification() {
        return this.classification;
    }

    public final float getPredictionProbability() {
        return this.predictionProbability;
    }

    public final FusionAIArtifact getArtifact() {
        return this.artifact;
    }

    public final OmniTagFramePrediction getFramePrediction() {
        return this.framePrediction;
    }

    public final FusionAIUnclassifiedPhotoArtifact toUnclassifiedPhotoArtifact() {
        return new FusionAIUnclassifiedPhotoArtifact(this.predictionProbability, this.artifact);
    }
}
