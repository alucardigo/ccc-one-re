package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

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

/* JADX INFO: compiled from: GetGeofenceSettingsByWorkerResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rBQ\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003JG\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\bHÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u00062"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/LocationGeofenceSetting;", "", "geofencePunchApplicability", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GeofencePunchApplicabilityType;", "name", "", "description", "fenceRadiusFt", "", "fenceLatitude", "", "fenceLongitude", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GeofencePunchApplicabilityType;Ljava/lang/String;Ljava/lang/String;IDD)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GeofencePunchApplicabilityType;Ljava/lang/String;Ljava/lang/String;IDDLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGeofencePunchApplicability", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GeofencePunchApplicabilityType;", "getName", "()Ljava/lang/String;", "getDescription", "getFenceRadiusFt", "()I", "getFenceLatitude", "()D", "getFenceLongitude", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class LocationGeofenceSetting {
    private final String description;
    private final double fenceLatitude;
    private final double fenceLongitude;
    private final int fenceRadiusFt;
    private final GeofencePunchApplicabilityType geofencePunchApplicability;
    private final String name;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.LocationGeofenceSetting$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LocationGeofenceSetting._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return GeofencePunchApplicabilityType.INSTANCE.serializer();
    }

    public static /* synthetic */ LocationGeofenceSetting copy$default(LocationGeofenceSetting locationGeofenceSetting, GeofencePunchApplicabilityType geofencePunchApplicabilityType, String str, String str2, int i, double d, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            geofencePunchApplicabilityType = locationGeofenceSetting.geofencePunchApplicability;
        }
        if ((i2 & 2) != 0) {
            str = locationGeofenceSetting.name;
        }
        if ((i2 & 4) != 0) {
            str2 = locationGeofenceSetting.description;
        }
        if ((i2 & 8) != 0) {
            i = locationGeofenceSetting.fenceRadiusFt;
        }
        if ((i2 & 16) != 0) {
            d = locationGeofenceSetting.fenceLatitude;
        }
        if ((i2 & 32) != 0) {
            d2 = locationGeofenceSetting.fenceLongitude;
        }
        double d3 = d2;
        double d4 = d;
        return locationGeofenceSetting.copy(geofencePunchApplicabilityType, str, str2, i, d4, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GeofencePunchApplicabilityType getGeofencePunchApplicability() {
        return this.geofencePunchApplicability;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFenceRadiusFt() {
        return this.fenceRadiusFt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getFenceLatitude() {
        return this.fenceLatitude;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getFenceLongitude() {
        return this.fenceLongitude;
    }

    public final LocationGeofenceSetting copy(GeofencePunchApplicabilityType geofencePunchApplicability, String name, String description, int fenceRadiusFt, double fenceLatitude, double fenceLongitude) {
        Intrinsics.checkNotNullParameter(geofencePunchApplicability, "geofencePunchApplicability");
        Intrinsics.checkNotNullParameter(name, "name");
        return new LocationGeofenceSetting(geofencePunchApplicability, name, description, fenceRadiusFt, fenceLatitude, fenceLongitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationGeofenceSetting)) {
            return false;
        }
        LocationGeofenceSetting locationGeofenceSetting = (LocationGeofenceSetting) other;
        return this.geofencePunchApplicability == locationGeofenceSetting.geofencePunchApplicability && Intrinsics.areEqual(this.name, locationGeofenceSetting.name) && Intrinsics.areEqual(this.description, locationGeofenceSetting.description) && this.fenceRadiusFt == locationGeofenceSetting.fenceRadiusFt && Double.compare(this.fenceLatitude, locationGeofenceSetting.fenceLatitude) == 0 && Double.compare(this.fenceLongitude, locationGeofenceSetting.fenceLongitude) == 0;
    }

    public int hashCode() {
        int iHashCode = ((this.geofencePunchApplicability.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.description;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.fenceRadiusFt)) * 31) + Double.hashCode(this.fenceLatitude)) * 31) + Double.hashCode(this.fenceLongitude);
    }

    public String toString() {
        return "LocationGeofenceSetting(geofencePunchApplicability=" + this.geofencePunchApplicability + ", name=" + this.name + ", description=" + this.description + ", fenceRadiusFt=" + this.fenceRadiusFt + ", fenceLatitude=" + this.fenceLatitude + ", fenceLongitude=" + this.fenceLongitude + ")";
    }

    /* JADX INFO: compiled from: GetGeofenceSettingsByWorkerResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/LocationGeofenceSetting$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/LocationGeofenceSetting;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<LocationGeofenceSetting> serializer() {
            return LocationGeofenceSetting$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ LocationGeofenceSetting(int i, GeofencePunchApplicabilityType geofencePunchApplicabilityType, String str, String str2, int i2, double d, double d2, SerializationConstructorMarker serializationConstructorMarker) {
        if (59 != (i & 59)) {
            PluginExceptionsKt.throwMissingFieldException(i, 59, LocationGeofenceSetting$$serializer.INSTANCE.getDescriptor());
        }
        this.geofencePunchApplicability = geofencePunchApplicabilityType;
        this.name = str;
        if ((i & 4) == 0) {
            this.description = null;
        } else {
            this.description = str2;
        }
        this.fenceRadiusFt = i2;
        this.fenceLatitude = d;
        this.fenceLongitude = d2;
    }

    public LocationGeofenceSetting(GeofencePunchApplicabilityType geofencePunchApplicability, String name, String str, int i, double d, double d2) {
        Intrinsics.checkNotNullParameter(geofencePunchApplicability, "geofencePunchApplicability");
        Intrinsics.checkNotNullParameter(name, "name");
        this.geofencePunchApplicability = geofencePunchApplicability;
        this.name = name;
        this.description = str;
        this.fenceRadiusFt = i;
        this.fenceLatitude = d;
        this.fenceLongitude = d2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(LocationGeofenceSetting self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.geofencePunchApplicability);
        output.encodeStringElement(serialDesc, 1, self.name);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.description != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.description);
        }
        output.encodeIntElement(serialDesc, 3, self.fenceRadiusFt);
        output.encodeDoubleElement(serialDesc, 4, self.fenceLatitude);
        output.encodeDoubleElement(serialDesc, 5, self.fenceLongitude);
    }

    public /* synthetic */ LocationGeofenceSetting(GeofencePunchApplicabilityType geofencePunchApplicabilityType, String str, String str2, int i, double d, double d2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(geofencePunchApplicabilityType, str, (i2 & 4) != 0 ? null : str2, i, d, d2);
    }

    public final GeofencePunchApplicabilityType getGeofencePunchApplicability() {
        return this.geofencePunchApplicability;
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getFenceRadiusFt() {
        return this.fenceRadiusFt;
    }

    public final double getFenceLatitude() {
        return this.fenceLatitude;
    }

    public final double getFenceLongitude() {
        return this.fenceLongitude;
    }
}
