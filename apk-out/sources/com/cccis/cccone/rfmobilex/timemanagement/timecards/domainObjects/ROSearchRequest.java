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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ROSearchRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fB]\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0013J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003JW\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001J\u0014\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0006HÖ\u0081\u0004J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\b2R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001a¨\u00065"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchRequest;", "", "workerId", "", "repairFacilityId", "quickSearchTerms", "", "assignedToMe", "", "maxResultCount", "repairOrderIds", "", "", "limitResultToRepairOrders", "<init>", "(IILjava/lang/String;ZILjava/util/List;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILjava/lang/String;ZILjava/util/List;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getWorkerId", "()I", "getRepairFacilityId", "getQuickSearchTerms", "()Ljava/lang/String;", "getAssignedToMe", "()Z", "getMaxResultCount", "getRepairOrderIds", "()Ljava/util/List;", "getLimitResultToRepairOrders", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ROSearchRequest {
    private final boolean assignedToMe;
    private final boolean limitResultToRepairOrders;
    private final int maxResultCount;
    private final String quickSearchTerms;
    private final int repairFacilityId;
    private final List<Long> repairOrderIds;
    private final int workerId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ROSearchRequest._childSerializers$_anonymous_();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(LongSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ROSearchRequest copy$default(ROSearchRequest rOSearchRequest, int i, int i2, String str, boolean z, int i3, List list, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = rOSearchRequest.workerId;
        }
        if ((i4 & 2) != 0) {
            i2 = rOSearchRequest.repairFacilityId;
        }
        if ((i4 & 4) != 0) {
            str = rOSearchRequest.quickSearchTerms;
        }
        if ((i4 & 8) != 0) {
            z = rOSearchRequest.assignedToMe;
        }
        if ((i4 & 16) != 0) {
            i3 = rOSearchRequest.maxResultCount;
        }
        if ((i4 & 32) != 0) {
            list = rOSearchRequest.repairOrderIds;
        }
        if ((i4 & 64) != 0) {
            z2 = rOSearchRequest.limitResultToRepairOrders;
        }
        List list2 = list;
        boolean z3 = z2;
        int i5 = i3;
        String str2 = str;
        return rOSearchRequest.copy(i, i2, str2, z, i5, list2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWorkerId() {
        return this.workerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuickSearchTerms() {
        return this.quickSearchTerms;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAssignedToMe() {
        return this.assignedToMe;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMaxResultCount() {
        return this.maxResultCount;
    }

    public final List<Long> component6() {
        return this.repairOrderIds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getLimitResultToRepairOrders() {
        return this.limitResultToRepairOrders;
    }

    public final ROSearchRequest copy(int workerId, int repairFacilityId, String quickSearchTerms, boolean assignedToMe, int maxResultCount, List<Long> repairOrderIds, boolean limitResultToRepairOrders) {
        Intrinsics.checkNotNullParameter(repairOrderIds, "repairOrderIds");
        return new ROSearchRequest(workerId, repairFacilityId, quickSearchTerms, assignedToMe, maxResultCount, repairOrderIds, limitResultToRepairOrders);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ROSearchRequest)) {
            return false;
        }
        ROSearchRequest rOSearchRequest = (ROSearchRequest) other;
        return this.workerId == rOSearchRequest.workerId && this.repairFacilityId == rOSearchRequest.repairFacilityId && Intrinsics.areEqual(this.quickSearchTerms, rOSearchRequest.quickSearchTerms) && this.assignedToMe == rOSearchRequest.assignedToMe && this.maxResultCount == rOSearchRequest.maxResultCount && Intrinsics.areEqual(this.repairOrderIds, rOSearchRequest.repairOrderIds) && this.limitResultToRepairOrders == rOSearchRequest.limitResultToRepairOrders;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.workerId) * 31) + Integer.hashCode(this.repairFacilityId)) * 31;
        String str = this.quickSearchTerms;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.assignedToMe)) * 31) + Integer.hashCode(this.maxResultCount)) * 31) + this.repairOrderIds.hashCode()) * 31) + Boolean.hashCode(this.limitResultToRepairOrders);
    }

    public String toString() {
        return "ROSearchRequest(workerId=" + this.workerId + ", repairFacilityId=" + this.repairFacilityId + ", quickSearchTerms=" + this.quickSearchTerms + ", assignedToMe=" + this.assignedToMe + ", maxResultCount=" + this.maxResultCount + ", repairOrderIds=" + this.repairOrderIds + ", limitResultToRepairOrders=" + this.limitResultToRepairOrders + ")";
    }

    /* JADX INFO: compiled from: ROSearchRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchRequest;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ROSearchRequest> serializer() {
            return ROSearchRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ROSearchRequest(int i, int i2, int i3, String str, boolean z, int i4, List list, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (123 != (i & 123)) {
            PluginExceptionsKt.throwMissingFieldException(i, 123, ROSearchRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.workerId = i2;
        this.repairFacilityId = i3;
        if ((i & 4) == 0) {
            this.quickSearchTerms = null;
        } else {
            this.quickSearchTerms = str;
        }
        this.assignedToMe = z;
        this.maxResultCount = i4;
        this.repairOrderIds = list;
        this.limitResultToRepairOrders = z2;
    }

    public ROSearchRequest(int i, int i2, String str, boolean z, int i3, List<Long> repairOrderIds, boolean z2) {
        Intrinsics.checkNotNullParameter(repairOrderIds, "repairOrderIds");
        this.workerId = i;
        this.repairFacilityId = i2;
        this.quickSearchTerms = str;
        this.assignedToMe = z;
        this.maxResultCount = i3;
        this.repairOrderIds = repairOrderIds;
        this.limitResultToRepairOrders = z2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(ROSearchRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeIntElement(serialDesc, 0, self.workerId);
        output.encodeIntElement(serialDesc, 1, self.repairFacilityId);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.quickSearchTerms != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.quickSearchTerms);
        }
        output.encodeBooleanElement(serialDesc, 3, self.assignedToMe);
        output.encodeIntElement(serialDesc, 4, self.maxResultCount);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.repairOrderIds);
        output.encodeBooleanElement(serialDesc, 6, self.limitResultToRepairOrders);
    }

    public /* synthetic */ ROSearchRequest(int i, int i2, String str, boolean z, int i3, List list, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i4 & 4) != 0 ? null : str, z, i3, list, z2);
    }

    public final int getWorkerId() {
        return this.workerId;
    }

    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final String getQuickSearchTerms() {
        return this.quickSearchTerms;
    }

    public final boolean getAssignedToMe() {
        return this.assignedToMe;
    }

    public final int getMaxResultCount() {
        return this.maxResultCount;
    }

    public final List<Long> getRepairOrderIds() {
        return this.repairOrderIds;
    }

    public final boolean getLimitResultToRepairOrders() {
        return this.limitResultToRepairOrders;
    }
}
