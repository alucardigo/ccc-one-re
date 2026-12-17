package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn;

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

/* JADX INFO: compiled from: TimeClockVinScannerModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006!"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/RODetails;", "", "roNumber", "", "vehicleDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRoNumber", "()Ljava/lang/String;", "getVehicleDetails", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class RODetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String roNumber;
    private final String vehicleDetails;

    public static /* synthetic */ RODetails copy$default(RODetails rODetails, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rODetails.roNumber;
        }
        if ((i & 2) != 0) {
            str2 = rODetails.vehicleDetails;
        }
        return rODetails.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRoNumber() {
        return this.roNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVehicleDetails() {
        return this.vehicleDetails;
    }

    public final RODetails copy(String roNumber, String vehicleDetails) {
        Intrinsics.checkNotNullParameter(roNumber, "roNumber");
        Intrinsics.checkNotNullParameter(vehicleDetails, "vehicleDetails");
        return new RODetails(roNumber, vehicleDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RODetails)) {
            return false;
        }
        RODetails rODetails = (RODetails) other;
        return Intrinsics.areEqual(this.roNumber, rODetails.roNumber) && Intrinsics.areEqual(this.vehicleDetails, rODetails.vehicleDetails);
    }

    public int hashCode() {
        return (this.roNumber.hashCode() * 31) + this.vehicleDetails.hashCode();
    }

    public String toString() {
        return "RODetails(roNumber=" + this.roNumber + ", vehicleDetails=" + this.vehicleDetails + ")";
    }

    /* JADX INFO: compiled from: TimeClockVinScannerModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/RODetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/RODetails;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RODetails> serializer() {
            return RODetails$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RODetails(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, RODetails$$serializer.INSTANCE.getDescriptor());
        }
        this.roNumber = str;
        this.vehicleDetails = str2;
    }

    public RODetails(String roNumber, String vehicleDetails) {
        Intrinsics.checkNotNullParameter(roNumber, "roNumber");
        Intrinsics.checkNotNullParameter(vehicleDetails, "vehicleDetails");
        this.roNumber = roNumber;
        this.vehicleDetails = vehicleDetails;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(RODetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.roNumber);
        output.encodeStringElement(serialDesc, 1, self.vehicleDetails);
    }

    public final String getRoNumber() {
        return this.roNumber;
    }

    public final String getVehicleDetails() {
        return this.vehicleDetails;
    }
}
