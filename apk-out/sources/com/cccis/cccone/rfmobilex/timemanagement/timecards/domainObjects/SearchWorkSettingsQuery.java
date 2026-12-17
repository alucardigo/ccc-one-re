package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SearchWorkSettingsQuery.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nBA\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J<\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0006HÖ\u0081\u0004J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0007\u0010\u0016¨\u0006,"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SearchWorkSettingsQuery;", "", "repairerId", "", "repairFacilityId", "stateCode", "", "isActive", "", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairerId", "()I", "getRepairFacilityId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStateCode", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SearchWorkSettingsQuery;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SearchWorkSettingsQuery {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean isActive;
    private final Integer repairFacilityId;
    private final int repairerId;
    private final String stateCode;

    public static /* synthetic */ SearchWorkSettingsQuery copy$default(SearchWorkSettingsQuery searchWorkSettingsQuery, int i, Integer num, String str, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = searchWorkSettingsQuery.repairerId;
        }
        if ((i2 & 2) != 0) {
            num = searchWorkSettingsQuery.repairFacilityId;
        }
        if ((i2 & 4) != 0) {
            str = searchWorkSettingsQuery.stateCode;
        }
        if ((i2 & 8) != 0) {
            bool = searchWorkSettingsQuery.isActive;
        }
        return searchWorkSettingsQuery.copy(i, num, str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRepairerId() {
        return this.repairerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStateCode() {
        return this.stateCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsActive() {
        return this.isActive;
    }

    public final SearchWorkSettingsQuery copy(int repairerId, Integer repairFacilityId, String stateCode, Boolean isActive) {
        return new SearchWorkSettingsQuery(repairerId, repairFacilityId, stateCode, isActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchWorkSettingsQuery)) {
            return false;
        }
        SearchWorkSettingsQuery searchWorkSettingsQuery = (SearchWorkSettingsQuery) other;
        return this.repairerId == searchWorkSettingsQuery.repairerId && Intrinsics.areEqual(this.repairFacilityId, searchWorkSettingsQuery.repairFacilityId) && Intrinsics.areEqual(this.stateCode, searchWorkSettingsQuery.stateCode) && Intrinsics.areEqual(this.isActive, searchWorkSettingsQuery.isActive);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.repairerId) * 31;
        Integer num = this.repairFacilityId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.stateCode;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isActive;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "SearchWorkSettingsQuery(repairerId=" + this.repairerId + ", repairFacilityId=" + this.repairFacilityId + ", stateCode=" + this.stateCode + ", isActive=" + this.isActive + ")";
    }

    /* JADX INFO: compiled from: SearchWorkSettingsQuery.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SearchWorkSettingsQuery$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SearchWorkSettingsQuery;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SearchWorkSettingsQuery> serializer() {
            return SearchWorkSettingsQuery$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SearchWorkSettingsQuery(int i, int i2, Integer num, String str, Boolean bool, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, SearchWorkSettingsQuery$$serializer.INSTANCE.getDescriptor());
        }
        this.repairerId = i2;
        if ((i & 2) == 0) {
            this.repairFacilityId = null;
        } else {
            this.repairFacilityId = num;
        }
        if ((i & 4) == 0) {
            this.stateCode = null;
        } else {
            this.stateCode = str;
        }
        if ((i & 8) == 0) {
            this.isActive = null;
        } else {
            this.isActive = bool;
        }
    }

    public SearchWorkSettingsQuery(int i, Integer num, String str, Boolean bool) {
        this.repairerId = i;
        this.repairFacilityId = num;
        this.stateCode = str;
        this.isActive = bool;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(SearchWorkSettingsQuery self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.repairerId);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.repairFacilityId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.repairFacilityId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.stateCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.stateCode);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.isActive == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, BooleanSerializer.INSTANCE, self.isActive);
    }

    public /* synthetic */ SearchWorkSettingsQuery(int i, Integer num, String str, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : bool);
    }

    public final int getRepairerId() {
        return this.repairerId;
    }

    public final Integer getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final String getStateCode() {
        return this.stateCode;
    }

    public final Boolean isActive() {
        return this.isActive;
    }
}
