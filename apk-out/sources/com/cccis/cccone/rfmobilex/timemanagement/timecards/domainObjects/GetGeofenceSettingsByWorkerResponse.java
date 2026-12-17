package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: GetGeofenceSettingsByWorkerResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014¨\u0006-"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;", "", "repairFacilityId", "", "geofenceSettings", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/LocationGeofenceSetting;", "productionHours", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ProductionHours;", "specialProductionHours", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SpecialProductionHours;", "<init>", "(ILjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ProductionHours;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ProductionHours;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairFacilityId", "()I", "getGeofenceSettings", "()Ljava/util/List;", "getProductionHours", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ProductionHours;", "getSpecialProductionHours", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetGeofenceSettingsByWorkerResponse {
    private final List<LocationGeofenceSetting> geofenceSettings;
    private final ProductionHours productionHours;
    private final int repairFacilityId;
    private final List<SpecialProductionHours> specialProductionHours;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetGeofenceSettingsByWorkerResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GetGeofenceSettingsByWorkerResponse._childSerializers$_anonymous_();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetGeofenceSettingsByWorkerResponse$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GetGeofenceSettingsByWorkerResponse._childSerializers$_anonymous_$0();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(LocationGeofenceSetting$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(SpecialProductionHours$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetGeofenceSettingsByWorkerResponse copy$default(GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse, int i, List list, ProductionHours productionHours, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = getGeofenceSettingsByWorkerResponse.repairFacilityId;
        }
        if ((i2 & 2) != 0) {
            list = getGeofenceSettingsByWorkerResponse.geofenceSettings;
        }
        if ((i2 & 4) != 0) {
            productionHours = getGeofenceSettingsByWorkerResponse.productionHours;
        }
        if ((i2 & 8) != 0) {
            list2 = getGeofenceSettingsByWorkerResponse.specialProductionHours;
        }
        return getGeofenceSettingsByWorkerResponse.copy(i, list, productionHours, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final List<LocationGeofenceSetting> component2() {
        return this.geofenceSettings;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProductionHours getProductionHours() {
        return this.productionHours;
    }

    public final List<SpecialProductionHours> component4() {
        return this.specialProductionHours;
    }

    public final GetGeofenceSettingsByWorkerResponse copy(int repairFacilityId, List<LocationGeofenceSetting> geofenceSettings, ProductionHours productionHours, List<SpecialProductionHours> specialProductionHours) {
        Intrinsics.checkNotNullParameter(geofenceSettings, "geofenceSettings");
        return new GetGeofenceSettingsByWorkerResponse(repairFacilityId, geofenceSettings, productionHours, specialProductionHours);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetGeofenceSettingsByWorkerResponse)) {
            return false;
        }
        GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse = (GetGeofenceSettingsByWorkerResponse) other;
        return this.repairFacilityId == getGeofenceSettingsByWorkerResponse.repairFacilityId && Intrinsics.areEqual(this.geofenceSettings, getGeofenceSettingsByWorkerResponse.geofenceSettings) && Intrinsics.areEqual(this.productionHours, getGeofenceSettingsByWorkerResponse.productionHours) && Intrinsics.areEqual(this.specialProductionHours, getGeofenceSettingsByWorkerResponse.specialProductionHours);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.repairFacilityId) * 31) + this.geofenceSettings.hashCode()) * 31;
        ProductionHours productionHours = this.productionHours;
        int iHashCode2 = (iHashCode + (productionHours == null ? 0 : productionHours.hashCode())) * 31;
        List<SpecialProductionHours> list = this.specialProductionHours;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GetGeofenceSettingsByWorkerResponse(repairFacilityId=" + this.repairFacilityId + ", geofenceSettings=" + this.geofenceSettings + ", productionHours=" + this.productionHours + ", specialProductionHours=" + this.specialProductionHours + ")";
    }

    /* JADX INFO: compiled from: GetGeofenceSettingsByWorkerResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GetGeofenceSettingsByWorkerResponse> serializer() {
            return GetGeofenceSettingsByWorkerResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetGeofenceSettingsByWorkerResponse(int i, int i2, List list, ProductionHours productionHours, List list2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, GetGeofenceSettingsByWorkerResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.repairFacilityId = i2;
        this.geofenceSettings = list;
        if ((i & 4) == 0) {
            this.productionHours = null;
        } else {
            this.productionHours = productionHours;
        }
        if ((i & 8) == 0) {
            this.specialProductionHours = null;
        } else {
            this.specialProductionHours = list2;
        }
    }

    public GetGeofenceSettingsByWorkerResponse(int i, List<LocationGeofenceSetting> geofenceSettings, ProductionHours productionHours, List<SpecialProductionHours> list) {
        Intrinsics.checkNotNullParameter(geofenceSettings, "geofenceSettings");
        this.repairFacilityId = i;
        this.geofenceSettings = geofenceSettings;
        this.productionHours = productionHours;
        this.specialProductionHours = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(GetGeofenceSettingsByWorkerResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeIntElement(serialDesc, 0, self.repairFacilityId);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.geofenceSettings);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.productionHours != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, ProductionHours$$serializer.INSTANCE, self.productionHours);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.specialProductionHours == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.specialProductionHours);
    }

    public /* synthetic */ GetGeofenceSettingsByWorkerResponse(int i, List list, ProductionHours productionHours, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, list, (i2 & 4) != 0 ? null : productionHours, (i2 & 8) != 0 ? null : list2);
    }

    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final List<LocationGeofenceSetting> getGeofenceSettings() {
        return this.geofenceSettings;
    }

    public final ProductionHours getProductionHours() {
        return this.productionHours;
    }

    public final List<SpecialProductionHours> getSpecialProductionHours() {
        return this.specialProductionHours;
    }
}
