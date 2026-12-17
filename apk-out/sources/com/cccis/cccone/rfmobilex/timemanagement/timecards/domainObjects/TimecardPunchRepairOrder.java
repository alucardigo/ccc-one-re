package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: PunchInCommand.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002*+B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nBA\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J8\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012¨\u0006,"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchRepairOrder;", "", "repairOrderId", "", "repairOrderNumber", "", "laborAccountId", "", "laborAccountName", "<init>", "(JLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairOrderId", "()J", "getRepairOrderNumber", "()Ljava/lang/String;", "getLaborAccountId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLaborAccountName", "component1", "component2", "component3", "component4", "copy", "(JLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchRepairOrder;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "Companion", "$serializer", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimecardPunchRepairOrder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer laborAccountId;
    private final String laborAccountName;
    private final long repairOrderId;
    private final String repairOrderNumber;

    public static /* synthetic */ TimecardPunchRepairOrder copy$default(TimecardPunchRepairOrder timecardPunchRepairOrder, long j, String str, Integer num, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = timecardPunchRepairOrder.repairOrderId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = timecardPunchRepairOrder.repairOrderNumber;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            num = timecardPunchRepairOrder.laborAccountId;
        }
        Integer num2 = num;
        if ((i & 8) != 0) {
            str2 = timecardPunchRepairOrder.laborAccountName;
        }
        return timecardPunchRepairOrder.copy(j2, str3, num2, str2);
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
    public final Integer getLaborAccountId() {
        return this.laborAccountId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLaborAccountName() {
        return this.laborAccountName;
    }

    public final TimecardPunchRepairOrder copy(long repairOrderId, String repairOrderNumber, Integer laborAccountId, String laborAccountName) {
        Intrinsics.checkNotNullParameter(repairOrderNumber, "repairOrderNumber");
        Intrinsics.checkNotNullParameter(laborAccountName, "laborAccountName");
        return new TimecardPunchRepairOrder(repairOrderId, repairOrderNumber, laborAccountId, laborAccountName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimecardPunchRepairOrder)) {
            return false;
        }
        TimecardPunchRepairOrder timecardPunchRepairOrder = (TimecardPunchRepairOrder) other;
        return this.repairOrderId == timecardPunchRepairOrder.repairOrderId && Intrinsics.areEqual(this.repairOrderNumber, timecardPunchRepairOrder.repairOrderNumber) && Intrinsics.areEqual(this.laborAccountId, timecardPunchRepairOrder.laborAccountId) && Intrinsics.areEqual(this.laborAccountName, timecardPunchRepairOrder.laborAccountName);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.repairOrderId) * 31) + this.repairOrderNumber.hashCode()) * 31;
        Integer num = this.laborAccountId;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.laborAccountName.hashCode();
    }

    public String toString() {
        return "TimecardPunchRepairOrder(repairOrderId=" + this.repairOrderId + ", repairOrderNumber=" + this.repairOrderNumber + ", laborAccountId=" + this.laborAccountId + ", laborAccountName=" + this.laborAccountName + ")";
    }

    public /* synthetic */ TimecardPunchRepairOrder(int i, long j, String str, Integer num, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (11 != (i & 11)) {
            PluginExceptionsKt.throwMissingFieldException(i, 11, TimecardPunchRepairOrder$$serializer.INSTANCE.getDescriptor());
        }
        this.repairOrderId = j;
        this.repairOrderNumber = str;
        if ((i & 4) == 0) {
            this.laborAccountId = null;
        } else {
            this.laborAccountId = num;
        }
        this.laborAccountName = str2;
    }

    public TimecardPunchRepairOrder(long j, String repairOrderNumber, Integer num, String laborAccountName) {
        Intrinsics.checkNotNullParameter(repairOrderNumber, "repairOrderNumber");
        Intrinsics.checkNotNullParameter(laborAccountName, "laborAccountName");
        this.repairOrderId = j;
        this.repairOrderNumber = repairOrderNumber;
        this.laborAccountId = num;
        this.laborAccountName = laborAccountName;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimecardPunchRepairOrder self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.repairOrderId);
        output.encodeStringElement(serialDesc, 1, self.repairOrderNumber);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.laborAccountId != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.laborAccountId);
        }
        output.encodeStringElement(serialDesc, 3, self.laborAccountName);
    }

    public /* synthetic */ TimecardPunchRepairOrder(long j, String str, Integer num, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i & 4) != 0 ? null : num, str2);
    }

    public final long getRepairOrderId() {
        return this.repairOrderId;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final Integer getLaborAccountId() {
        return this.laborAccountId;
    }

    public final String getLaborAccountName() {
        return this.laborAccountName;
    }

    /* JADX INFO: compiled from: PunchInCommand.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchRepairOrder$Companion;", "", "<init>", "()V", "fromResponseRepairOrder", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchRepairOrder;", "responseRO", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponseRepairOrder;", "serializer", "Lkotlinx/serialization/KSerializer;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimecardPunchRepairOrder> serializer() {
            return TimecardPunchRepairOrder$$serializer.INSTANCE;
        }

        public final TimecardPunchRepairOrder fromResponseRepairOrder(TimecardResponseRepairOrder responseRO) {
            Intrinsics.checkNotNullParameter(responseRO, "responseRO");
            return new TimecardPunchRepairOrder(responseRO.getRepairOrderId(), responseRO.getRepairOrderNumber(), Integer.valueOf(responseRO.getLaborAccountId()), responseRO.getLaborAccountName());
        }
    }
}
