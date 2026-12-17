package com.cccis.cccone.xrfmobile.common.repairOrder;

import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle$$serializer;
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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: RepairOrderDetails.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003JA\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\rHÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014¨\u0006."}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;", "", "roId", "", "roNumber", "", "primaryPhotoGuid", "vehicleInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "vin", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRoId", "()J", "getRoNumber", "()Ljava/lang/String;", "getPrimaryPhotoGuid", "getVehicleInfo", "()Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "getVin", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$common", "$serializer", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class RepairOrderDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String primaryPhotoGuid;
    private final long roId;
    private final String roNumber;
    private final Vehicle vehicleInfo;
    private final String vin;

    public static /* synthetic */ RepairOrderDetails copy$default(RepairOrderDetails repairOrderDetails, long j, String str, String str2, Vehicle vehicle, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = repairOrderDetails.roId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = repairOrderDetails.roNumber;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = repairOrderDetails.primaryPhotoGuid;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            vehicle = repairOrderDetails.vehicleInfo;
        }
        Vehicle vehicle2 = vehicle;
        if ((i & 16) != 0) {
            str3 = repairOrderDetails.vin;
        }
        return repairOrderDetails.copy(j2, str4, str5, vehicle2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRoId() {
        return this.roId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRoNumber() {
        return this.roNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Vehicle getVehicleInfo() {
        return this.vehicleInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    public final RepairOrderDetails copy(long roId, String roNumber, String primaryPhotoGuid, Vehicle vehicleInfo, String vin) {
        Intrinsics.checkNotNullParameter(roNumber, "roNumber");
        return new RepairOrderDetails(roId, roNumber, primaryPhotoGuid, vehicleInfo, vin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepairOrderDetails)) {
            return false;
        }
        RepairOrderDetails repairOrderDetails = (RepairOrderDetails) other;
        return this.roId == repairOrderDetails.roId && Intrinsics.areEqual(this.roNumber, repairOrderDetails.roNumber) && Intrinsics.areEqual(this.primaryPhotoGuid, repairOrderDetails.primaryPhotoGuid) && Intrinsics.areEqual(this.vehicleInfo, repairOrderDetails.vehicleInfo) && Intrinsics.areEqual(this.vin, repairOrderDetails.vin);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.roId) * 31) + this.roNumber.hashCode()) * 31;
        String str = this.primaryPhotoGuid;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Vehicle vehicle = this.vehicleInfo;
        int iHashCode3 = (iHashCode2 + (vehicle == null ? 0 : vehicle.hashCode())) * 31;
        String str2 = this.vin;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "RepairOrderDetails(roId=" + this.roId + ", roNumber=" + this.roNumber + ", primaryPhotoGuid=" + this.primaryPhotoGuid + ", vehicleInfo=" + this.vehicleInfo + ", vin=" + this.vin + ")";
    }

    /* JADX INFO: compiled from: RepairOrderDetails.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RepairOrderDetails> serializer() {
            return RepairOrderDetails$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RepairOrderDetails(int i, long j, String str, String str2, Vehicle vehicle, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, RepairOrderDetails$$serializer.INSTANCE.getDescriptor());
        }
        this.roId = j;
        this.roNumber = str;
        if ((i & 4) == 0) {
            this.primaryPhotoGuid = null;
        } else {
            this.primaryPhotoGuid = str2;
        }
        if ((i & 8) == 0) {
            this.vehicleInfo = null;
        } else {
            this.vehicleInfo = vehicle;
        }
        if ((i & 16) == 0) {
            this.vin = null;
        } else {
            this.vin = str3;
        }
    }

    public RepairOrderDetails(long j, String roNumber, String str, Vehicle vehicle, String str2) {
        Intrinsics.checkNotNullParameter(roNumber, "roNumber");
        this.roId = j;
        this.roNumber = roNumber;
        this.primaryPhotoGuid = str;
        this.vehicleInfo = vehicle;
        this.vin = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$common(RepairOrderDetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.roId);
        output.encodeStringElement(serialDesc, 1, self.roNumber);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.primaryPhotoGuid != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.primaryPhotoGuid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.vehicleInfo != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, Vehicle$$serializer.INSTANCE, self.vehicleInfo);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.vin == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.vin);
    }

    public /* synthetic */ RepairOrderDetails(long j, String str, String str2, Vehicle vehicle, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : vehicle, (i & 16) != 0 ? null : str3);
    }

    public final long getRoId() {
        return this.roId;
    }

    public final String getRoNumber() {
        return this.roNumber;
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final Vehicle getVehicleInfo() {
        return this.vehicleInfo;
    }

    public final String getVin() {
        return this.vin;
    }
}
