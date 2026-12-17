package com.cccis.cccone.server.infrastructure.domainObjects.workfile;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkfileBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 22\u00020\u0001:\u000212B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u009b\u0001\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0002\u0010\u0018J \u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0007R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001c¨\u00063\u0080å\b\u0006\u0080å\b\b\u0080å\b\n\u0080å\b\u000b\u0080å\b\f\u0080å\b\r\u0080å\b\u000e\u0080å\b\u000f\u0080å\b\u0010\u0080å\b\u0011\u0080å\b\u0013\u0080å\b\u0014\u0080å\b\u0015"}, d2 = {"Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileBase;", "", "<init>", "()V", "seen0", "", "itemID", "", "repairOrderNumber", "", "estimatorFirstName", "estimatorLastName", "estimatorDisplayName", "ownerFirstName", "ownerLastName", "ownerCompanyName", "vehicleModelName", "vehicleYear", "", "vehicleMakeCode", "vehicleMakeName", "vehicleVinNumber", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Short;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getItemID", "()J", "getRepairOrderNumber", "()Ljava/lang/String;", "getEstimatorFirstName", "getEstimatorLastName", "getEstimatorDisplayName", "getOwnerFirstName", "getOwnerLastName", "getOwnerCompanyName", "getVehicleModelName", "getVehicleYear", "()Ljava/lang/Short;", "Ljava/lang/Short;", "getVehicleMakeCode", "getVehicleMakeName", "getVehicleVinNumber", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public class WorkfileBase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String estimatorDisplayName;
    private final String estimatorFirstName;
    private final String estimatorLastName;
    private final long itemID;
    private final String ownerCompanyName;
    private final String ownerFirstName;
    private final String ownerLastName;
    private final String repairOrderNumber;
    private final String vehicleMakeCode;
    private final String vehicleMakeName;
    private final String vehicleModelName;
    private final String vehicleVinNumber;
    private final Short vehicleYear;

    /* JADX INFO: compiled from: WorkfileBase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileBase$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileBase;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WorkfileBase> serializer() {
            return WorkfileBase$$serializer.INSTANCE;
        }
    }

    public WorkfileBase() {
    }

    public /* synthetic */ WorkfileBase(int i, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Short sh, String str9, String str10, String str11, SerializationConstructorMarker serializationConstructorMarker) {
        this.itemID = (i & 1) == 0 ? 0L : j;
        if ((i & 2) == 0) {
            this.repairOrderNumber = null;
        } else {
            this.repairOrderNumber = str;
        }
        if ((i & 4) == 0) {
            this.estimatorFirstName = null;
        } else {
            this.estimatorFirstName = str2;
        }
        if ((i & 8) == 0) {
            this.estimatorLastName = null;
        } else {
            this.estimatorLastName = str3;
        }
        if ((i & 16) == 0) {
            this.estimatorDisplayName = null;
        } else {
            this.estimatorDisplayName = str4;
        }
        if ((i & 32) == 0) {
            this.ownerFirstName = null;
        } else {
            this.ownerFirstName = str5;
        }
        if ((i & 64) == 0) {
            this.ownerLastName = null;
        } else {
            this.ownerLastName = str6;
        }
        if ((i & 128) == 0) {
            this.ownerCompanyName = null;
        } else {
            this.ownerCompanyName = str7;
        }
        if ((i & 256) == 0) {
            this.vehicleModelName = null;
        } else {
            this.vehicleModelName = str8;
        }
        if ((i & 512) == 0) {
            this.vehicleYear = null;
        } else {
            this.vehicleYear = sh;
        }
        if ((i & 1024) == 0) {
            this.vehicleMakeCode = null;
        } else {
            this.vehicleMakeCode = str9;
        }
        if ((i & 2048) == 0) {
            this.vehicleMakeName = null;
        } else {
            this.vehicleMakeName = str10;
        }
        if ((i & 4096) == 0) {
            this.vehicleVinNumber = null;
        } else {
            this.vehicleVinNumber = str11;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(WorkfileBase self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.getItemID() != 0) {
            output.encodeLongElement(serialDesc, 0, self.getItemID());
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.repairOrderNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.repairOrderNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.estimatorFirstName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.estimatorFirstName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.estimatorLastName != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.estimatorLastName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.estimatorDisplayName != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.estimatorDisplayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.ownerFirstName != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.ownerFirstName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.ownerLastName != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.ownerLastName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.ownerCompanyName != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.ownerCompanyName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.vehicleModelName != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.vehicleModelName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.vehicleYear != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, ShortSerializer.INSTANCE, self.vehicleYear);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.vehicleMakeCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.vehicleMakeCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.vehicleMakeName != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.vehicleMakeName);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 12) && self.vehicleVinNumber == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.vehicleVinNumber);
    }

    public long getItemID() {
        return this.itemID;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final String getEstimatorFirstName() {
        return this.estimatorFirstName;
    }

    public final String getEstimatorLastName() {
        return this.estimatorLastName;
    }

    public final String getEstimatorDisplayName() {
        return this.estimatorDisplayName;
    }

    public final String getOwnerFirstName() {
        return this.ownerFirstName;
    }

    public final String getOwnerLastName() {
        return this.ownerLastName;
    }

    public final String getOwnerCompanyName() {
        return this.ownerCompanyName;
    }

    public final String getVehicleModelName() {
        return this.vehicleModelName;
    }

    public final Short getVehicleYear() {
        return this.vehicleYear;
    }

    public final String getVehicleMakeCode() {
        return this.vehicleMakeCode;
    }

    public final String getVehicleMakeName() {
        return this.vehicleMakeName;
    }

    public final String getVehicleVinNumber() {
        return this.vehicleVinNumber;
    }
}
