package com.cccis.cccone.rfmobilex.fusionai.domainObjects;

import com.cccis.cccone.rfmobilex.fusionai.viewModels.util.PhotoClassificationUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: OmniTagPredictionResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002BCBW\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eBe\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020!J\u001a\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\u001dJ\u0006\u0010$\u001a\u00020\u001dJ\u001e\u0010%\u001a\u00020\u001d2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0'2\u0006\u0010(\u001a\u00020\fH\u0002J\u0006\u0010)\u001a\u00020\u001dJ\u0006\u0010*\u001a\u00020\u001dJ\u0006\u0010+\u001a\u00020\u001dJ\u0016\u0010,\u001a\u00020\f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0'H\u0002J\b\u0010-\u001a\u00020\u001dH\u0002J\b\u0010.\u001a\u0004\u0018\u00010/J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u0017\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0003JY\u00105\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0001J\u0014\u00106\u001a\u00020\u001d2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00108\u001a\u00020\u0010HÖ\u0081\u0004J\n\u00109\u001a\u00020\u000bHÖ\u0081\u0004J%\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0001¢\u0006\u0002\bAR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001e¨\u0006D"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;", "", "heads", "", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;", "rawLocationTop1", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagClassProbability;", "rawVehicleInfoTop1", "rawVehicleInfoAll", "panelSegAreas", "", "", "", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagClassProbability;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagClassProbability;Ljava/util/List;Ljava/util/Map;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagClassProbability;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagClassProbability;Ljava/util/List;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getHeads", "()Ljava/util/List;", "getRawLocationTop1", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagClassProbability;", "getRawVehicleInfoTop1", "getRawVehicleInfoAll", "getPanelSegAreas", "()Ljava/util/Map;", "isVeryZoom", "", "()Z", "getPrediction", "taskType", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;", "getTopForTask", "includeNA", "predictsFuel", "predictsAny", "classes", "", "massThreshold", "predictsOdometer", "predictsLicensePlate", "predictsText", "massOf", "licensePlateDominatesDash", "detectorHintClassification", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "Companion", "$serializer", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class OmniTagPredictionResult {
    private static final Set<String> DASH_TRIGGER_CLASSES;
    private static final Set<String> FUEL_TRIGGER_CLASSES;
    private static final Set<String> LICENSE_PLATE_TRIGGER_CLASSES;
    private static final Set<String> ODOMETER_TRIGGER_CLASSES;
    private static final Set<String> TEXT_TRIGGER_CLASSES;
    private final List<OmniTagFramePrediction> heads;
    private final Map<String, Float> panelSegAreas;
    private final OmniTagClassProbability rawLocationTop1;
    private final List<OmniTagClassProbability> rawVehicleInfoAll;
    private final OmniTagClassProbability rawVehicleInfoTop1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmniTagPredictionResult._childSerializers$_anonymous_();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmniTagPredictionResult._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmniTagPredictionResult._childSerializers$_anonymous_$1();
        }
    })};

    public OmniTagPredictionResult() {
        this((List) null, (OmniTagClassProbability) null, (OmniTagClassProbability) null, (List) null, (Map) null, 31, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(OmniTagFramePrediction$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(OmniTagClassProbability$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, FloatSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OmniTagPredictionResult copy$default(OmniTagPredictionResult omniTagPredictionResult, List list, OmniTagClassProbability omniTagClassProbability, OmniTagClassProbability omniTagClassProbability2, List list2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            list = omniTagPredictionResult.heads;
        }
        if ((i & 2) != 0) {
            omniTagClassProbability = omniTagPredictionResult.rawLocationTop1;
        }
        if ((i & 4) != 0) {
            omniTagClassProbability2 = omniTagPredictionResult.rawVehicleInfoTop1;
        }
        if ((i & 8) != 0) {
            list2 = omniTagPredictionResult.rawVehicleInfoAll;
        }
        if ((i & 16) != 0) {
            map = omniTagPredictionResult.panelSegAreas;
        }
        Map map2 = map;
        OmniTagClassProbability omniTagClassProbability3 = omniTagClassProbability2;
        return omniTagPredictionResult.copy(list, omniTagClassProbability, omniTagClassProbability3, list2, map2);
    }

    public final List<OmniTagFramePrediction> component1() {
        return this.heads;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OmniTagClassProbability getRawLocationTop1() {
        return this.rawLocationTop1;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OmniTagClassProbability getRawVehicleInfoTop1() {
        return this.rawVehicleInfoTop1;
    }

    public final List<OmniTagClassProbability> component4() {
        return this.rawVehicleInfoAll;
    }

    public final Map<String, Float> component5() {
        return this.panelSegAreas;
    }

    public final OmniTagPredictionResult copy(List<OmniTagFramePrediction> heads, OmniTagClassProbability rawLocationTop1, OmniTagClassProbability rawVehicleInfoTop1, List<OmniTagClassProbability> rawVehicleInfoAll, Map<String, Float> panelSegAreas) {
        Intrinsics.checkNotNullParameter(heads, "heads");
        Intrinsics.checkNotNullParameter(rawVehicleInfoAll, "rawVehicleInfoAll");
        return new OmniTagPredictionResult(heads, rawLocationTop1, rawVehicleInfoTop1, rawVehicleInfoAll, panelSegAreas);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmniTagPredictionResult)) {
            return false;
        }
        OmniTagPredictionResult omniTagPredictionResult = (OmniTagPredictionResult) other;
        return Intrinsics.areEqual(this.heads, omniTagPredictionResult.heads) && Intrinsics.areEqual(this.rawLocationTop1, omniTagPredictionResult.rawLocationTop1) && Intrinsics.areEqual(this.rawVehicleInfoTop1, omniTagPredictionResult.rawVehicleInfoTop1) && Intrinsics.areEqual(this.rawVehicleInfoAll, omniTagPredictionResult.rawVehicleInfoAll) && Intrinsics.areEqual(this.panelSegAreas, omniTagPredictionResult.panelSegAreas);
    }

    public int hashCode() {
        int iHashCode = this.heads.hashCode() * 31;
        OmniTagClassProbability omniTagClassProbability = this.rawLocationTop1;
        int iHashCode2 = (iHashCode + (omniTagClassProbability == null ? 0 : omniTagClassProbability.hashCode())) * 31;
        OmniTagClassProbability omniTagClassProbability2 = this.rawVehicleInfoTop1;
        int iHashCode3 = (((iHashCode2 + (omniTagClassProbability2 == null ? 0 : omniTagClassProbability2.hashCode())) * 31) + this.rawVehicleInfoAll.hashCode()) * 31;
        Map<String, Float> map = this.panelSegAreas;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "OmniTagPredictionResult(heads=" + this.heads + ", rawLocationTop1=" + this.rawLocationTop1 + ", rawVehicleInfoTop1=" + this.rawVehicleInfoTop1 + ", rawVehicleInfoAll=" + this.rawVehicleInfoAll + ", panelSegAreas=" + this.panelSegAreas + ")";
    }

    public /* synthetic */ OmniTagPredictionResult(int i, List list, OmniTagClassProbability omniTagClassProbability, OmniTagClassProbability omniTagClassProbability2, List list2, Map map, SerializationConstructorMarker serializationConstructorMarker) {
        this.heads = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        if ((i & 2) == 0) {
            this.rawLocationTop1 = null;
        } else {
            this.rawLocationTop1 = omniTagClassProbability;
        }
        if ((i & 4) == 0) {
            this.rawVehicleInfoTop1 = null;
        } else {
            this.rawVehicleInfoTop1 = omniTagClassProbability2;
        }
        if ((i & 8) == 0) {
            this.rawVehicleInfoAll = CollectionsKt.emptyList();
        } else {
            this.rawVehicleInfoAll = list2;
        }
        if ((i & 16) == 0) {
            this.panelSegAreas = null;
        } else {
            this.panelSegAreas = map;
        }
    }

    public OmniTagPredictionResult(List<OmniTagFramePrediction> heads, OmniTagClassProbability omniTagClassProbability, OmniTagClassProbability omniTagClassProbability2, List<OmniTagClassProbability> rawVehicleInfoAll, Map<String, Float> map) {
        Intrinsics.checkNotNullParameter(heads, "heads");
        Intrinsics.checkNotNullParameter(rawVehicleInfoAll, "rawVehicleInfoAll");
        this.heads = heads;
        this.rawLocationTop1 = omniTagClassProbability;
        this.rawVehicleInfoTop1 = omniTagClassProbability2;
        this.rawVehicleInfoAll = rawVehicleInfoAll;
        this.panelSegAreas = map;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(OmniTagPredictionResult self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.heads, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.heads);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.rawLocationTop1 != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, OmniTagClassProbability$$serializer.INSTANCE, self.rawLocationTop1);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.rawVehicleInfoTop1 != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, OmniTagClassProbability$$serializer.INSTANCE, self.rawVehicleInfoTop1);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.rawVehicleInfoAll, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.rawVehicleInfoAll);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.panelSegAreas == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.panelSegAreas);
    }

    public /* synthetic */ OmniTagPredictionResult(List list, OmniTagClassProbability omniTagClassProbability, OmniTagClassProbability omniTagClassProbability2, List list2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : omniTagClassProbability, (i & 4) != 0 ? null : omniTagClassProbability2, (i & 8) != 0 ? CollectionsKt.emptyList() : list2, (i & 16) != 0 ? null : map);
    }

    public final List<OmniTagFramePrediction> getHeads() {
        return this.heads;
    }

    public final OmniTagClassProbability getRawLocationTop1() {
        return this.rawLocationTop1;
    }

    public final OmniTagClassProbability getRawVehicleInfoTop1() {
        return this.rawVehicleInfoTop1;
    }

    public final List<OmniTagClassProbability> getRawVehicleInfoAll() {
        return this.rawVehicleInfoAll;
    }

    public final Map<String, Float> getPanelSegAreas() {
        return this.panelSegAreas;
    }

    /* JADX INFO: compiled from: OmniTagPredictionResult.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult$Companion;", "", "<init>", "()V", "FUEL_TRIGGER_CLASSES", "", "", "getFUEL_TRIGGER_CLASSES", "()Ljava/util/Set;", "ODOMETER_TRIGGER_CLASSES", "getODOMETER_TRIGGER_CLASSES", "LICENSE_PLATE_TRIGGER_CLASSES", "getLICENSE_PLATE_TRIGGER_CLASSES", "DASH_TRIGGER_CLASSES", "TEXT_TRIGGER_CLASSES", "getTEXT_TRIGGER_CLASSES", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<OmniTagPredictionResult> serializer() {
            return OmniTagPredictionResult$$serializer.INSTANCE;
        }

        public final Set<String> getFUEL_TRIGGER_CLASSES() {
            return OmniTagPredictionResult.FUEL_TRIGGER_CLASSES;
        }

        public final Set<String> getODOMETER_TRIGGER_CLASSES() {
            return OmniTagPredictionResult.ODOMETER_TRIGGER_CLASSES;
        }

        public final Set<String> getLICENSE_PLATE_TRIGGER_CLASSES() {
            return OmniTagPredictionResult.LICENSE_PLATE_TRIGGER_CLASSES;
        }

        public final Set<String> getTEXT_TRIGGER_CLASSES() {
            return OmniTagPredictionResult.TEXT_TRIGGER_CLASSES;
        }
    }

    static {
        Set<String> of = SetsKt.setOf((Object[]) new String[]{"fuel_gauge", "fuel_guage", "odometer_and_fuel"});
        FUEL_TRIGGER_CLASSES = of;
        Set<String> of2 = SetsKt.setOf((Object[]) new String[]{"odometer", "odometer_and_fuel", "odometer_and_vin"});
        ODOMETER_TRIGGER_CLASSES = of2;
        Set<String> of3 = SetsKt.setOf("license_plate");
        LICENSE_PLATE_TRIGGER_CLASSES = of3;
        DASH_TRIGGER_CLASSES = SetsKt.plus((Set) of2, (Iterable) of);
        TEXT_TRIGGER_CLASSES = SetsKt.plus((Set<? extends String>) SetsKt.plus((Set) of2, (Iterable) of3), "vin");
    }

    public final boolean isVeryZoom() {
        OmniTagClassProbability topForTask$default = getTopForTask$default(this, PredictionTask.ZoomLevel, false, 2, null);
        return Intrinsics.areEqual(topForTask$default != null ? topForTask$default.getClassName() : null, "very_zoom");
    }

    public final OmniTagFramePrediction getPrediction(PredictionTask taskType) {
        Object next;
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Iterator<T> it = this.heads.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((OmniTagFramePrediction) next).getTask() == taskType) {
                return (OmniTagFramePrediction) next;
            }
        }
        next = null;
        return (OmniTagFramePrediction) next;
    }

    public static /* synthetic */ OmniTagClassProbability getTopForTask$default(OmniTagPredictionResult omniTagPredictionResult, PredictionTask predictionTask, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return omniTagPredictionResult.getTopForTask(predictionTask, z);
    }

    public final OmniTagClassProbability getTopForTask(PredictionTask taskType, boolean includeNA) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        OmniTagFramePrediction prediction = getPrediction(taskType);
        if (prediction == null) {
            return null;
        }
        if (includeNA || !PhotoClassificationUtil.INSTANCE.isNotAvailableLabel(prediction.getTaskLabel())) {
            return prediction.resolvedTop();
        }
        return null;
    }

    public final boolean predictsFuel() {
        Set<String> set = FUEL_TRIGGER_CLASSES;
        OmniTagClassProbability omniTagClassProbability = this.rawVehicleInfoTop1;
        if (CollectionsKt.contains(set, omniTagClassProbability != null ? omniTagClassProbability.getClassName() : null)) {
            return true;
        }
        List<OmniTagClassProbability> list = this.rawVehicleInfoAll;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (FUEL_TRIGGER_CLASSES.contains(((OmniTagClassProbability) obj).getClassName())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        float probability = 0.0f;
        while (it.hasNext()) {
            probability += ((OmniTagClassProbability) it.next()).getProbability();
        }
        return probability >= 0.2f;
    }

    private final boolean predictsAny(Set<String> classes, float massThreshold) {
        Set<String> set = classes;
        OmniTagClassProbability omniTagClassProbability = this.rawVehicleInfoTop1;
        if (CollectionsKt.contains(set, omniTagClassProbability != null ? omniTagClassProbability.getClassName() : null)) {
            return true;
        }
        List<OmniTagClassProbability> list = this.rawVehicleInfoAll;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (classes.contains(((OmniTagClassProbability) obj).getClassName())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        float probability = 0.0f;
        while (it.hasNext()) {
            probability += ((OmniTagClassProbability) it.next()).getProbability();
        }
        return probability >= massThreshold;
    }

    public final boolean predictsOdometer() {
        return predictsAny(ODOMETER_TRIGGER_CLASSES, 0.2f);
    }

    public final boolean predictsLicensePlate() {
        return predictsAny(LICENSE_PLATE_TRIGGER_CLASSES, 0.2f);
    }

    public final boolean predictsText() {
        return predictsAny(TEXT_TRIGGER_CLASSES, 0.2f);
    }

    private final float massOf(Set<String> classes) {
        List<OmniTagClassProbability> list = this.rawVehicleInfoAll;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (classes.contains(((OmniTagClassProbability) obj).getClassName())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        float probability = 0.0f;
        float probability2 = 0.0f;
        while (it.hasNext()) {
            probability2 += ((OmniTagClassProbability) it.next()).getProbability();
        }
        OmniTagClassProbability omniTagClassProbability = this.rawVehicleInfoTop1;
        if (omniTagClassProbability != null) {
            if (!classes.contains(omniTagClassProbability.getClassName())) {
                omniTagClassProbability = null;
            }
            if (omniTagClassProbability != null) {
                probability = omniTagClassProbability.getProbability();
            }
        }
        return Math.max(probability2, probability);
    }

    private final boolean licensePlateDominatesDash() {
        return massOf(LICENSE_PLATE_TRIGGER_CLASSES) > massOf(DASH_TRIGGER_CLASSES) * 1.5f;
    }

    public final PhotoPredictionClassification detectorHintClassification() {
        boolean zPredictsFuel = predictsFuel();
        boolean zPredictsOdometer = predictsOdometer();
        if ((zPredictsFuel || zPredictsOdometer) && predictsLicensePlate() && licensePlateDominatesDash()) {
            return PhotoPredictionClassification.LicensePlate;
        }
        if (zPredictsFuel && zPredictsOdometer) {
            return PhotoPredictionClassification.OdometerAndFuelGauge;
        }
        if (zPredictsFuel) {
            return PhotoPredictionClassification.FuelGauge;
        }
        if (zPredictsOdometer) {
            return PhotoPredictionClassification.Odometer;
        }
        if (predictsLicensePlate()) {
            return PhotoPredictionClassification.LicensePlate;
        }
        return null;
    }
}
