package com.cccis.cccone.rfmobilex.fusionai.domainObjects;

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

/* JADX INFO: compiled from: FusionAISessionCache.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JA\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0014\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\rHÖ\u0081\u0004J\n\u0010#\u001a\u00020\tHÖ\u0081\u0004J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0012¨\u0006."}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAISessionState;", "", "licensePlateNumberSet", "", "licensePlateStateSet", "odometerSet", "fuelSet", "predictedPhotoGuids", "", "", "<init>", "(ZZZZLjava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZZZZLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLicensePlateNumberSet", "()Z", "getLicensePlateStateSet", "getOdometerSet", "getFuelSet", "getPredictedPhotoGuids", "()Ljava/util/List;", "vehicleDetectedDataSet", "getVehicleDetectedDataSet", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAISessionState {
    private final boolean fuelSet;
    private final boolean licensePlateNumberSet;
    private final boolean licensePlateStateSet;
    private final boolean odometerSet;
    private final List<String> predictedPhotoGuids;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAISessionState$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAISessionState._childSerializers$_anonymous_();
        }
    })};

    public FusionAISessionState() {
        this(false, false, false, false, (List) null, 31, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FusionAISessionState copy$default(FusionAISessionState fusionAISessionState, boolean z, boolean z2, boolean z3, boolean z4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = fusionAISessionState.licensePlateNumberSet;
        }
        if ((i & 2) != 0) {
            z2 = fusionAISessionState.licensePlateStateSet;
        }
        if ((i & 4) != 0) {
            z3 = fusionAISessionState.odometerSet;
        }
        if ((i & 8) != 0) {
            z4 = fusionAISessionState.fuelSet;
        }
        if ((i & 16) != 0) {
            list = fusionAISessionState.predictedPhotoGuids;
        }
        List list2 = list;
        boolean z5 = z3;
        return fusionAISessionState.copy(z, z2, z5, z4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLicensePlateNumberSet() {
        return this.licensePlateNumberSet;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getLicensePlateStateSet() {
        return this.licensePlateStateSet;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getOdometerSet() {
        return this.odometerSet;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getFuelSet() {
        return this.fuelSet;
    }

    public final List<String> component5() {
        return this.predictedPhotoGuids;
    }

    public final FusionAISessionState copy(boolean licensePlateNumberSet, boolean licensePlateStateSet, boolean odometerSet, boolean fuelSet, List<String> predictedPhotoGuids) {
        Intrinsics.checkNotNullParameter(predictedPhotoGuids, "predictedPhotoGuids");
        return new FusionAISessionState(licensePlateNumberSet, licensePlateStateSet, odometerSet, fuelSet, predictedPhotoGuids);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAISessionState)) {
            return false;
        }
        FusionAISessionState fusionAISessionState = (FusionAISessionState) other;
        return this.licensePlateNumberSet == fusionAISessionState.licensePlateNumberSet && this.licensePlateStateSet == fusionAISessionState.licensePlateStateSet && this.odometerSet == fusionAISessionState.odometerSet && this.fuelSet == fusionAISessionState.fuelSet && Intrinsics.areEqual(this.predictedPhotoGuids, fusionAISessionState.predictedPhotoGuids);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.licensePlateNumberSet) * 31) + Boolean.hashCode(this.licensePlateStateSet)) * 31) + Boolean.hashCode(this.odometerSet)) * 31) + Boolean.hashCode(this.fuelSet)) * 31) + this.predictedPhotoGuids.hashCode();
    }

    public String toString() {
        return "FusionAISessionState(licensePlateNumberSet=" + this.licensePlateNumberSet + ", licensePlateStateSet=" + this.licensePlateStateSet + ", odometerSet=" + this.odometerSet + ", fuelSet=" + this.fuelSet + ", predictedPhotoGuids=" + this.predictedPhotoGuids + ")";
    }

    /* JADX INFO: compiled from: FusionAISessionCache.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAISessionState$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAISessionState;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAISessionState> serializer() {
            return FusionAISessionState$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FusionAISessionState(int i, boolean z, boolean z2, boolean z3, boolean z4, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.licensePlateNumberSet = false;
        } else {
            this.licensePlateNumberSet = z;
        }
        if ((i & 2) == 0) {
            this.licensePlateStateSet = false;
        } else {
            this.licensePlateStateSet = z2;
        }
        if ((i & 4) == 0) {
            this.odometerSet = false;
        } else {
            this.odometerSet = z3;
        }
        if ((i & 8) == 0) {
            this.fuelSet = false;
        } else {
            this.fuelSet = z4;
        }
        if ((i & 16) == 0) {
            this.predictedPhotoGuids = CollectionsKt.emptyList();
        } else {
            this.predictedPhotoGuids = list;
        }
    }

    public FusionAISessionState(boolean z, boolean z2, boolean z3, boolean z4, List<String> predictedPhotoGuids) {
        Intrinsics.checkNotNullParameter(predictedPhotoGuids, "predictedPhotoGuids");
        this.licensePlateNumberSet = z;
        this.licensePlateStateSet = z2;
        this.odometerSet = z3;
        this.fuelSet = z4;
        this.predictedPhotoGuids = predictedPhotoGuids;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAISessionState self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.licensePlateNumberSet) {
            output.encodeBooleanElement(serialDesc, 0, self.licensePlateNumberSet);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.licensePlateStateSet) {
            output.encodeBooleanElement(serialDesc, 1, self.licensePlateStateSet);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.odometerSet) {
            output.encodeBooleanElement(serialDesc, 2, self.odometerSet);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.fuelSet) {
            output.encodeBooleanElement(serialDesc, 3, self.fuelSet);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && Intrinsics.areEqual(self.predictedPhotoGuids, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.predictedPhotoGuids);
    }

    public final boolean getLicensePlateNumberSet() {
        return this.licensePlateNumberSet;
    }

    public final boolean getLicensePlateStateSet() {
        return this.licensePlateStateSet;
    }

    public final boolean getOdometerSet() {
        return this.odometerSet;
    }

    public final boolean getFuelSet() {
        return this.fuelSet;
    }

    public /* synthetic */ FusionAISessionState(boolean z, boolean z2, boolean z3, boolean z4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<String> getPredictedPhotoGuids() {
        return this.predictedPhotoGuids;
    }

    public final boolean getVehicleDetectedDataSet() {
        return this.licensePlateNumberSet || this.licensePlateStateSet || this.odometerSet || this.fuelSet;
    }
}
