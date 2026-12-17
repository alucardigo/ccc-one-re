package com.cccis.cccone.rfmobilex.fusionai.domainObjects;

import com.cccis.cccone.rfmobilex.fusionai.viewModels.util.PhotoClassificationUtil;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: OmniTagFramePrediction.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002BCBc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t¢\u0006\u0004\b\u0012\u0010\u0013Bu\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\t\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0012\u0010\u0018J\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u0004\u0018\u00010\nJ\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00102\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00110\tHÆ\u0003Jp\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\tHÆ\u0001¢\u0006\u0002\u00105J\u0014\u00106\u001a\u00020*2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00108\u001a\u00020\u0015HÖ\u0081\u0004J\n\u00109\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0001¢\u0006\u0002\bAR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 ¨\u0006D"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;", "", "task", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;", "taskLabel", "", "probability", "", "probabilities", "", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagClassProbability;", "photoPredictionClassification", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "damageScore", "relevancy", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionRelevancy;", "vehiclePanels", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/VehiclePanel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;Ljava/lang/String;FLjava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;Ljava/lang/Float;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionRelevancy;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;Ljava/lang/String;FLjava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;Ljava/lang/Float;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionRelevancy;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTask", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;", "getTaskLabel", "()Ljava/lang/String;", "getProbability", "()F", "getProbabilities", "()Ljava/util/List;", "getPhotoPredictionClassification", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "getDamageScore", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getRelevancy", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionRelevancy;", "getVehiclePanels", "isConfidentNA", "", "resolvedTop", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;Ljava/lang/String;FLjava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;Ljava/lang/Float;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionRelevancy;Ljava/util/List;)Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "Companion", "$serializer", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class OmniTagFramePrediction {
    private final Float damageScore;
    private final PhotoPredictionClassification photoPredictionClassification;
    private final List<OmniTagClassProbability> probabilities;
    private final float probability;
    private final PredictionRelevancy relevancy;
    private final PredictionTask task;
    private final String taskLabel;
    private final List<VehiclePanel> vehiclePanels;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmniTagFramePrediction._childSerializers$_anonymous_();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmniTagFramePrediction._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmniTagFramePrediction._childSerializers$_anonymous_$1();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmniTagFramePrediction._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmniTagFramePrediction._childSerializers$_anonymous_$3();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PredictionTask.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(OmniTagClassProbability$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return PhotoPredictionClassification.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return PredictionRelevancy.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(VehiclePanel.INSTANCE.serializer());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OmniTagFramePrediction copy$default(OmniTagFramePrediction omniTagFramePrediction, PredictionTask predictionTask, String str, float f, List list, PhotoPredictionClassification photoPredictionClassification, Float f2, PredictionRelevancy predictionRelevancy, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            predictionTask = omniTagFramePrediction.task;
        }
        if ((i & 2) != 0) {
            str = omniTagFramePrediction.taskLabel;
        }
        if ((i & 4) != 0) {
            f = omniTagFramePrediction.probability;
        }
        if ((i & 8) != 0) {
            list = omniTagFramePrediction.probabilities;
        }
        if ((i & 16) != 0) {
            photoPredictionClassification = omniTagFramePrediction.photoPredictionClassification;
        }
        if ((i & 32) != 0) {
            f2 = omniTagFramePrediction.damageScore;
        }
        if ((i & 64) != 0) {
            predictionRelevancy = omniTagFramePrediction.relevancy;
        }
        if ((i & 128) != 0) {
            list2 = omniTagFramePrediction.vehiclePanels;
        }
        PredictionRelevancy predictionRelevancy2 = predictionRelevancy;
        List list3 = list2;
        PhotoPredictionClassification photoPredictionClassification2 = photoPredictionClassification;
        Float f3 = f2;
        return omniTagFramePrediction.copy(predictionTask, str, f, list, photoPredictionClassification2, f3, predictionRelevancy2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PredictionTask getTask() {
        return this.task;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaskLabel() {
        return this.taskLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getProbability() {
        return this.probability;
    }

    public final List<OmniTagClassProbability> component4() {
        return this.probabilities;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PhotoPredictionClassification getPhotoPredictionClassification() {
        return this.photoPredictionClassification;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getDamageScore() {
        return this.damageScore;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PredictionRelevancy getRelevancy() {
        return this.relevancy;
    }

    public final List<VehiclePanel> component8() {
        return this.vehiclePanels;
    }

    public final OmniTagFramePrediction copy(PredictionTask task, String taskLabel, float probability, List<OmniTagClassProbability> probabilities, PhotoPredictionClassification photoPredictionClassification, Float damageScore, PredictionRelevancy relevancy, List<? extends VehiclePanel> vehiclePanels) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(taskLabel, "taskLabel");
        Intrinsics.checkNotNullParameter(probabilities, "probabilities");
        Intrinsics.checkNotNullParameter(vehiclePanels, "vehiclePanels");
        return new OmniTagFramePrediction(task, taskLabel, probability, probabilities, photoPredictionClassification, damageScore, relevancy, vehiclePanels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmniTagFramePrediction)) {
            return false;
        }
        OmniTagFramePrediction omniTagFramePrediction = (OmniTagFramePrediction) other;
        return this.task == omniTagFramePrediction.task && Intrinsics.areEqual(this.taskLabel, omniTagFramePrediction.taskLabel) && Float.compare(this.probability, omniTagFramePrediction.probability) == 0 && Intrinsics.areEqual(this.probabilities, omniTagFramePrediction.probabilities) && this.photoPredictionClassification == omniTagFramePrediction.photoPredictionClassification && Intrinsics.areEqual((Object) this.damageScore, (Object) omniTagFramePrediction.damageScore) && this.relevancy == omniTagFramePrediction.relevancy && Intrinsics.areEqual(this.vehiclePanels, omniTagFramePrediction.vehiclePanels);
    }

    public int hashCode() {
        int iHashCode = ((((((this.task.hashCode() * 31) + this.taskLabel.hashCode()) * 31) + Float.hashCode(this.probability)) * 31) + this.probabilities.hashCode()) * 31;
        PhotoPredictionClassification photoPredictionClassification = this.photoPredictionClassification;
        int iHashCode2 = (iHashCode + (photoPredictionClassification == null ? 0 : photoPredictionClassification.hashCode())) * 31;
        Float f = this.damageScore;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        PredictionRelevancy predictionRelevancy = this.relevancy;
        return ((iHashCode3 + (predictionRelevancy != null ? predictionRelevancy.hashCode() : 0)) * 31) + this.vehiclePanels.hashCode();
    }

    public String toString() {
        return "OmniTagFramePrediction(task=" + this.task + ", taskLabel=" + this.taskLabel + ", probability=" + this.probability + ", probabilities=" + this.probabilities + ", photoPredictionClassification=" + this.photoPredictionClassification + ", damageScore=" + this.damageScore + ", relevancy=" + this.relevancy + ", vehiclePanels=" + this.vehiclePanels + ")";
    }

    public /* synthetic */ OmniTagFramePrediction(int i, PredictionTask predictionTask, String str, float f, List list, PhotoPredictionClassification photoPredictionClassification, Float f2, PredictionRelevancy predictionRelevancy, List list2, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, OmniTagFramePrediction$$serializer.INSTANCE.getDescriptor());
        }
        this.task = predictionTask;
        this.taskLabel = str;
        this.probability = f;
        if ((i & 8) == 0) {
            this.probabilities = CollectionsKt.emptyList();
        } else {
            this.probabilities = list;
        }
        if ((i & 16) == 0) {
            this.photoPredictionClassification = null;
        } else {
            this.photoPredictionClassification = photoPredictionClassification;
        }
        if ((i & 32) == 0) {
            this.damageScore = null;
        } else {
            this.damageScore = f2;
        }
        if ((i & 64) == 0) {
            this.relevancy = null;
        } else {
            this.relevancy = predictionRelevancy;
        }
        if ((i & 128) == 0) {
            this.vehiclePanels = CollectionsKt.emptyList();
        } else {
            this.vehiclePanels = list2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OmniTagFramePrediction(PredictionTask task, String taskLabel, float f, List<OmniTagClassProbability> probabilities, PhotoPredictionClassification photoPredictionClassification, Float f2, PredictionRelevancy predictionRelevancy, List<? extends VehiclePanel> vehiclePanels) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(taskLabel, "taskLabel");
        Intrinsics.checkNotNullParameter(probabilities, "probabilities");
        Intrinsics.checkNotNullParameter(vehiclePanels, "vehiclePanels");
        this.task = task;
        this.taskLabel = taskLabel;
        this.probability = f;
        this.probabilities = probabilities;
        this.photoPredictionClassification = photoPredictionClassification;
        this.damageScore = f2;
        this.relevancy = predictionRelevancy;
        this.vehiclePanels = vehiclePanels;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(OmniTagFramePrediction self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.task);
        output.encodeStringElement(serialDesc, 1, self.taskLabel);
        output.encodeFloatElement(serialDesc, 2, self.probability);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.probabilities, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.probabilities);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.photoPredictionClassification != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.photoPredictionClassification);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.damageScore != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, FloatSerializer.INSTANCE, self.damageScore);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.relevancy != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.relevancy);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && Intrinsics.areEqual(self.vehiclePanels, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.vehiclePanels);
    }

    public final PredictionTask getTask() {
        return this.task;
    }

    public final String getTaskLabel() {
        return this.taskLabel;
    }

    public final float getProbability() {
        return this.probability;
    }

    public /* synthetic */ OmniTagFramePrediction(PredictionTask predictionTask, String str, float f, List list, PhotoPredictionClassification photoPredictionClassification, Float f2, PredictionRelevancy predictionRelevancy, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(predictionTask, str, f, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? null : photoPredictionClassification, (i & 32) != 0 ? null : f2, (i & 64) != 0 ? null : predictionRelevancy, (i & 128) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final List<OmniTagClassProbability> getProbabilities() {
        return this.probabilities;
    }

    public final PhotoPredictionClassification getPhotoPredictionClassification() {
        return this.photoPredictionClassification;
    }

    public final Float getDamageScore() {
        return this.damageScore;
    }

    public final PredictionRelevancy getRelevancy() {
        return this.relevancy;
    }

    public final List<VehiclePanel> getVehiclePanels() {
        return this.vehiclePanels;
    }

    public final boolean isConfidentNA() {
        OmniTagClassProbability omniTagClassProbability = (OmniTagClassProbability) CollectionsKt.firstOrNull((List) this.probabilities);
        return omniTagClassProbability != null && PhotoClassificationUtil.INSTANCE.isNotAvailableLabel(omniTagClassProbability.getClassName()) && omniTagClassProbability.getProbability() >= 0.8f;
    }

    public final OmniTagClassProbability resolvedTop() {
        OmniTagClassProbability omniTagClassProbability = (OmniTagClassProbability) CollectionsKt.firstOrNull((List) this.probabilities);
        Object obj = null;
        if (omniTagClassProbability == null) {
            return null;
        }
        if (PhotoClassificationUtil.INSTANCE.isNotAvailableLabel(omniTagClassProbability.getClassName()) && omniTagClassProbability.getProbability() < 0.8f) {
            for (Object obj2 : this.probabilities) {
                if (!PhotoClassificationUtil.INSTANCE.isNotAvailableLabel(((OmniTagClassProbability) obj2).getClassName())) {
                    obj = obj2;
                    break;
                }
            }
            OmniTagClassProbability omniTagClassProbability2 = (OmniTagClassProbability) obj;
            if (omniTagClassProbability2 != null) {
                return omniTagClassProbability2;
            }
        }
        return omniTagClassProbability;
    }

    /* JADX INFO: compiled from: OmniTagFramePrediction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\fJ<\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\fJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;", "task", "", "taskLabel", "probability", "", "probabilities", "", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagClassProbability;", "damageScore", "relevancyLabel", "vehiclePanelLabels", "serializer", "Lkotlinx/serialization/KSerializer;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<OmniTagFramePrediction> serializer() {
            return OmniTagFramePrediction$$serializer.INSTANCE;
        }

        public final OmniTagFramePrediction create(String task, String taskLabel, float probability, List<OmniTagClassProbability> probabilities, float damageScore, String relevancyLabel, List<String> vehiclePanelLabels) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(taskLabel, "taskLabel");
            Intrinsics.checkNotNullParameter(probabilities, "probabilities");
            Intrinsics.checkNotNullParameter(relevancyLabel, "relevancyLabel");
            Intrinsics.checkNotNullParameter(vehiclePanelLabels, "vehiclePanelLabels");
            return OmniTagFramePrediction.copy$default(create(task, taskLabel, probability, damageScore, relevancyLabel, vehiclePanelLabels), null, null, 0.0f, probabilities, null, null, null, null, 247, null);
        }

        public final OmniTagFramePrediction create(String task, String taskLabel, float probability, float damageScore, String relevancyLabel, List<String> vehiclePanelLabels) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(taskLabel, "taskLabel");
            Intrinsics.checkNotNullParameter(relevancyLabel, "relevancyLabel");
            Intrinsics.checkNotNullParameter(vehiclePanelLabels, "vehiclePanelLabels");
            PredictionTask predictionTaskFromRawValue = PredictionTask.INSTANCE.fromRawValue(task);
            Float fValueOf = damageScore >= 0.0f ? Float.valueOf(damageScore) : null;
            String str = relevancyLabel;
            PredictionRelevancy predictionRelevancyFromRawLabel = PredictionRelevancy.INSTANCE.fromRawLabel(StringsKt.isBlank(str) ? null : str);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = vehiclePanelLabels.iterator();
            while (it.hasNext()) {
                VehiclePanel vehiclePanelFromRawLabel = VehiclePanel.INSTANCE.fromRawLabel((String) it.next());
                if (vehiclePanelFromRawLabel != null) {
                    arrayList.add(vehiclePanelFromRawLabel);
                }
            }
            return new OmniTagFramePrediction(predictionTaskFromRawValue, taskLabel, probability, (List) null, PhotoPredictionClassification.INSTANCE.fromTaskLabel(predictionTaskFromRawValue, taskLabel), fValueOf, predictionRelevancyFromRawLabel, arrayList, 8, (DefaultConstructorMarker) null);
        }
    }
}
