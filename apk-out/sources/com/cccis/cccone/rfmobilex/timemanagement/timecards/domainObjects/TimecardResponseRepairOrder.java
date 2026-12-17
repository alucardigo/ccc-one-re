package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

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

/* JADX INFO: compiled from: TimecardResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006*"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponseRepairOrder;", "", "repairOrderId", "", "repairOrderNumber", "", "laborAccountId", "", "laborAccountName", "<init>", "(JLjava/lang/String;ILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairOrderId", "()J", "getRepairOrderNumber", "()Ljava/lang/String;", "getLaborAccountId", "()I", "getLaborAccountName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimecardResponseRepairOrder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int laborAccountId;
    private final String laborAccountName;
    private final long repairOrderId;
    private final String repairOrderNumber;

    public static /* synthetic */ TimecardResponseRepairOrder copy$default(TimecardResponseRepairOrder timecardResponseRepairOrder, long j, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = timecardResponseRepairOrder.repairOrderId;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            str = timecardResponseRepairOrder.repairOrderNumber;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            i = timecardResponseRepairOrder.laborAccountId;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str2 = timecardResponseRepairOrder.laborAccountName;
        }
        return timecardResponseRepairOrder.copy(j2, str3, i3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRepairOrderId() {
        return this.repairOrderId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLaborAccountId() {
        return this.laborAccountId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLaborAccountName() {
        return this.laborAccountName;
    }

    public final TimecardResponseRepairOrder copy(long repairOrderId, String repairOrderNumber, int laborAccountId, String laborAccountName) {
        Intrinsics.checkNotNullParameter(repairOrderNumber, "repairOrderNumber");
        Intrinsics.checkNotNullParameter(laborAccountName, "laborAccountName");
        return new TimecardResponseRepairOrder(repairOrderId, repairOrderNumber, laborAccountId, laborAccountName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimecardResponseRepairOrder)) {
            return false;
        }
        TimecardResponseRepairOrder timecardResponseRepairOrder = (TimecardResponseRepairOrder) other;
        return this.repairOrderId == timecardResponseRepairOrder.repairOrderId && Intrinsics.areEqual(this.repairOrderNumber, timecardResponseRepairOrder.repairOrderNumber) && this.laborAccountId == timecardResponseRepairOrder.laborAccountId && Intrinsics.areEqual(this.laborAccountName, timecardResponseRepairOrder.laborAccountName);
    }

    public int hashCode() {
        return (((((Long.hashCode(this.repairOrderId) * 31) + this.repairOrderNumber.hashCode()) * 31) + Integer.hashCode(this.laborAccountId)) * 31) + this.laborAccountName.hashCode();
    }

    public String toString() {
        return "TimecardResponseRepairOrder(repairOrderId=" + this.repairOrderId + ", repairOrderNumber=" + this.repairOrderNumber + ", laborAccountId=" + this.laborAccountId + ", laborAccountName=" + this.laborAccountName + ")";
    }

    /* JADX INFO: compiled from: TimecardResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponseRepairOrder$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponseRepairOrder;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimecardResponseRepairOrder> serializer() {
            return TimecardResponseRepairOrder$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TimecardResponseRepairOrder(int i, long j, String str, int i2, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, TimecardResponseRepairOrder$$serializer.INSTANCE.getDescriptor());
        }
        this.repairOrderId = j;
        this.repairOrderNumber = str;
        this.laborAccountId = i2;
        this.laborAccountName = str2;
    }

    public TimecardResponseRepairOrder(long j, String repairOrderNumber, int i, String laborAccountName) {
        Intrinsics.checkNotNullParameter(repairOrderNumber, "repairOrderNumber");
        Intrinsics.checkNotNullParameter(laborAccountName, "laborAccountName");
        this.repairOrderId = j;
        this.repairOrderNumber = repairOrderNumber;
        this.laborAccountId = i;
        this.laborAccountName = laborAccountName;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimecardResponseRepairOrder self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.repairOrderId);
        output.encodeStringElement(serialDesc, 1, self.repairOrderNumber);
        output.encodeIntElement(serialDesc, 2, self.laborAccountId);
        output.encodeStringElement(serialDesc, 3, self.laborAccountName);
    }

    public final long getRepairOrderId() {
        return this.repairOrderId;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final int getLaborAccountId() {
        return this.laborAccountId;
    }

    public final String getLaborAccountName() {
        return this.laborAccountName;
    }
}
