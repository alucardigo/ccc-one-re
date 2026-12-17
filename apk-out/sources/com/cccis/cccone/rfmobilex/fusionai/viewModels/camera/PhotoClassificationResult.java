package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.StabilizerPipelineResult;
import io.ktor.http.ContentType;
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
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FusionAICameraModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002-.B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bB=\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÆ\u0003J9\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\rHÖ\u0081\u0004J\n\u0010$\u001a\u00020\bHÖ\u0081\u0004J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006/"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;", "", "classification", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "prediction", "", "visiblePanels", "", "", ContentType.Image.TYPE, "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;FLjava/util/List;Ljava/lang/Object;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;FLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getClassification", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "getPrediction", "()F", "getVisiblePanels", "()Ljava/util/List;", "getImage$annotations", "()V", "getImage", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "Companion", "$serializer", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PhotoClassificationResult {
    private final PhotoPredictionClassification classification;
    private final Object image;
    private final float prediction;
    private final List<String> visiblePanels;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoClassificationResult._childSerializers$_anonymous_();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoClassificationResult._childSerializers$_anonymous_$0();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PhotoPredictionClassification.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoClassificationResult copy$default(PhotoClassificationResult photoClassificationResult, PhotoPredictionClassification photoPredictionClassification, float f, List list, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            photoPredictionClassification = photoClassificationResult.classification;
        }
        if ((i & 2) != 0) {
            f = photoClassificationResult.prediction;
        }
        if ((i & 4) != 0) {
            list = photoClassificationResult.visiblePanels;
        }
        if ((i & 8) != 0) {
            obj = photoClassificationResult.image;
        }
        return photoClassificationResult.copy(photoPredictionClassification, f, list, obj);
    }

    @Transient
    public static /* synthetic */ void getImage$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PhotoPredictionClassification getClassification() {
        return this.classification;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getPrediction() {
        return this.prediction;
    }

    public final List<String> component3() {
        return this.visiblePanels;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getImage() {
        return this.image;
    }

    public final PhotoClassificationResult copy(PhotoPredictionClassification classification, float prediction, List<String> visiblePanels, Object image) {
        Intrinsics.checkNotNullParameter(classification, "classification");
        Intrinsics.checkNotNullParameter(visiblePanels, "visiblePanels");
        return new PhotoClassificationResult(classification, prediction, visiblePanels, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoClassificationResult)) {
            return false;
        }
        PhotoClassificationResult photoClassificationResult = (PhotoClassificationResult) other;
        return this.classification == photoClassificationResult.classification && Float.compare(this.prediction, photoClassificationResult.prediction) == 0 && Intrinsics.areEqual(this.visiblePanels, photoClassificationResult.visiblePanels) && Intrinsics.areEqual(this.image, photoClassificationResult.image);
    }

    public int hashCode() {
        int iHashCode = ((((this.classification.hashCode() * 31) + Float.hashCode(this.prediction)) * 31) + this.visiblePanels.hashCode()) * 31;
        Object obj = this.image;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "PhotoClassificationResult(classification=" + this.classification + ", prediction=" + this.prediction + ", visiblePanels=" + this.visiblePanels + ", image=" + this.image + ")";
    }

    public /* synthetic */ PhotoClassificationResult(int i, PhotoPredictionClassification photoPredictionClassification, float f, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, PhotoClassificationResult$$serializer.INSTANCE.getDescriptor());
        }
        this.classification = photoPredictionClassification;
        this.prediction = f;
        if ((i & 4) == 0) {
            this.visiblePanels = CollectionsKt.emptyList();
        } else {
            this.visiblePanels = list;
        }
        this.image = null;
    }

    public PhotoClassificationResult(PhotoPredictionClassification classification, float f, List<String> visiblePanels, Object obj) {
        Intrinsics.checkNotNullParameter(classification, "classification");
        Intrinsics.checkNotNullParameter(visiblePanels, "visiblePanels");
        this.classification = classification;
        this.prediction = f;
        this.visiblePanels = visiblePanels;
        this.image = obj;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(PhotoClassificationResult self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.classification);
        output.encodeFloatElement(serialDesc, 1, self.prediction);
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && Intrinsics.areEqual(self.visiblePanels, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.visiblePanels);
    }

    public final PhotoPredictionClassification getClassification() {
        return this.classification;
    }

    public final float getPrediction() {
        return this.prediction;
    }

    public /* synthetic */ PhotoClassificationResult(PhotoPredictionClassification photoPredictionClassification, float f, List list, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(photoPredictionClassification, f, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : obj);
    }

    public final List<String> getVisiblePanels() {
        return this.visiblePanels;
    }

    public final Object getImage() {
        return this.image;
    }

    /* JADX INFO: compiled from: FusionAICameraModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult$Companion;", "", "<init>", "()V", "fromStabilizedPipelineResult", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;", "result", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult$Stabilized;", "fromStabilizedPipelineResult$fusionai", "serializer", "Lkotlinx/serialization/KSerializer;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PhotoClassificationResult> serializer() {
            return PhotoClassificationResult$$serializer.INSTANCE;
        }

        public final PhotoClassificationResult fromStabilizedPipelineResult$fusionai(StabilizerPipelineResult.Stabilized result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new PhotoClassificationResult(result.getClassification(), result.getConfidence(), result.getVisiblePanels(), null);
        }
    }
}
