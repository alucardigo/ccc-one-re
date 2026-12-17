package com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart;

import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle$$serializer;
import io.ktor.sse.ServerSentEventKt;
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

/* JADX INFO: compiled from: FusionAIJumpstartModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000212B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fBU\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003JG\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0013¨\u00063"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkfileInfo;", "", "message", "", "workfileId", "", "ownerName", "primaryPhoto", "vehicle", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "claimInfo", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMessage", "()Ljava/lang/String;", "getWorkfileId", "()J", "getOwnerName", "getPrimaryPhoto", "getVehicle", "()Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "getClaimInfo", "vehicleDetails", "getVehicleDetails", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIWorkfileInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String claimInfo;
    private final String message;
    private final String ownerName;
    private final String primaryPhoto;
    private final Vehicle vehicle;
    private final long workfileId;

    public static /* synthetic */ FusionAIWorkfileInfo copy$default(FusionAIWorkfileInfo fusionAIWorkfileInfo, String str, long j, String str2, String str3, Vehicle vehicle, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fusionAIWorkfileInfo.message;
        }
        if ((i & 2) != 0) {
            j = fusionAIWorkfileInfo.workfileId;
        }
        if ((i & 4) != 0) {
            str2 = fusionAIWorkfileInfo.ownerName;
        }
        if ((i & 8) != 0) {
            str3 = fusionAIWorkfileInfo.primaryPhoto;
        }
        if ((i & 16) != 0) {
            vehicle = fusionAIWorkfileInfo.vehicle;
        }
        if ((i & 32) != 0) {
            str4 = fusionAIWorkfileInfo.claimInfo;
        }
        return fusionAIWorkfileInfo.copy(str, j, str2, str3, vehicle, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getWorkfileId() {
        return this.workfileId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOwnerName() {
        return this.ownerName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryPhoto() {
        return this.primaryPhoto;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getClaimInfo() {
        return this.claimInfo;
    }

    public final FusionAIWorkfileInfo copy(String message, long workfileId, String ownerName, String primaryPhoto, Vehicle vehicle, String claimInfo) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(ownerName, "ownerName");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(claimInfo, "claimInfo");
        return new FusionAIWorkfileInfo(message, workfileId, ownerName, primaryPhoto, vehicle, claimInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIWorkfileInfo)) {
            return false;
        }
        FusionAIWorkfileInfo fusionAIWorkfileInfo = (FusionAIWorkfileInfo) other;
        return Intrinsics.areEqual(this.message, fusionAIWorkfileInfo.message) && this.workfileId == fusionAIWorkfileInfo.workfileId && Intrinsics.areEqual(this.ownerName, fusionAIWorkfileInfo.ownerName) && Intrinsics.areEqual(this.primaryPhoto, fusionAIWorkfileInfo.primaryPhoto) && Intrinsics.areEqual(this.vehicle, fusionAIWorkfileInfo.vehicle) && Intrinsics.areEqual(this.claimInfo, fusionAIWorkfileInfo.claimInfo);
    }

    public int hashCode() {
        int iHashCode = ((((this.message.hashCode() * 31) + Long.hashCode(this.workfileId)) * 31) + this.ownerName.hashCode()) * 31;
        String str = this.primaryPhoto;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.vehicle.hashCode()) * 31) + this.claimInfo.hashCode();
    }

    public String toString() {
        return "FusionAIWorkfileInfo(message=" + this.message + ", workfileId=" + this.workfileId + ", ownerName=" + this.ownerName + ", primaryPhoto=" + this.primaryPhoto + ", vehicle=" + this.vehicle + ", claimInfo=" + this.claimInfo + ")";
    }

    /* JADX INFO: compiled from: FusionAIJumpstartModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkfileInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkfileInfo;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIWorkfileInfo> serializer() {
            return FusionAIWorkfileInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FusionAIWorkfileInfo(int i, String str, long j, String str2, String str3, Vehicle vehicle, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (22 != (i & 22)) {
            PluginExceptionsKt.throwMissingFieldException(i, 22, FusionAIWorkfileInfo$$serializer.INSTANCE.getDescriptor());
        }
        this.message = (i & 1) == 0 ? "Here's your workfile.  The preliminary estimate total is $892.11" : str;
        this.workfileId = j;
        this.ownerName = str2;
        if ((i & 8) == 0) {
            this.primaryPhoto = null;
        } else {
            this.primaryPhoto = str3;
        }
        this.vehicle = vehicle;
        if ((i & 32) == 0) {
            this.claimInfo = "Claim# CA-90191-L";
        } else {
            this.claimInfo = str4;
        }
    }

    public FusionAIWorkfileInfo(String message, long j, String ownerName, String str, Vehicle vehicle, String claimInfo) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(ownerName, "ownerName");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(claimInfo, "claimInfo");
        this.message = message;
        this.workfileId = j;
        this.ownerName = ownerName;
        this.primaryPhoto = str;
        this.vehicle = vehicle;
        this.claimInfo = claimInfo;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIWorkfileInfo self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.message, "Here's your workfile.  The preliminary estimate total is $892.11")) {
            output.encodeStringElement(serialDesc, 0, self.message);
        }
        output.encodeLongElement(serialDesc, 1, self.workfileId);
        output.encodeStringElement(serialDesc, 2, self.ownerName);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.primaryPhoto != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.primaryPhoto);
        }
        output.encodeSerializableElement(serialDesc, 4, Vehicle$$serializer.INSTANCE, self.vehicle);
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && Intrinsics.areEqual(self.claimInfo, "Claim# CA-90191-L")) {
            return;
        }
        output.encodeStringElement(serialDesc, 5, self.claimInfo);
    }

    public /* synthetic */ FusionAIWorkfileInfo(String str, long j, String str2, String str3, Vehicle vehicle, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Here's your workfile.  The preliminary estimate total is $892.11" : str, j, str2, (i & 8) != 0 ? null : str3, vehicle, (i & 32) != 0 ? "Claim# CA-90191-L" : str4);
    }

    public final String getMessage() {
        return this.message;
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final String getOwnerName() {
        return this.ownerName;
    }

    public final String getPrimaryPhoto() {
        return this.primaryPhoto;
    }

    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    public final String getClaimInfo() {
        return this.claimInfo;
    }

    public final String getVehicleDetails() {
        return this.vehicle.getYear() + ServerSentEventKt.SPACE + this.vehicle.getMakeName() + ServerSentEventKt.SPACE + this.vehicle.getModelName();
    }
}
