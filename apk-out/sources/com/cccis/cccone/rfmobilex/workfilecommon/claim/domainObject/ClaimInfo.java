package com.cccis.cccone.rfmobilex.workfilecommon.claim.domainObject;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ClaimInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006&"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/claim/domainObject/ClaimInfo;", "", "claimNumber", "", "totalLossDateTime", "Lkotlinx/datetime/LocalDateTime;", "totalLossType", "<init>", "(Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getClaimNumber", "()Ljava/lang/String;", "getTotalLossDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getTotalLossType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$workfileCommon", "$serializer", "Companion", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ClaimInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String claimNumber;
    private final LocalDateTime totalLossDateTime;
    private final String totalLossType;

    public static /* synthetic */ ClaimInfo copy$default(ClaimInfo claimInfo, String str, LocalDateTime localDateTime, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = claimInfo.claimNumber;
        }
        if ((i & 2) != 0) {
            localDateTime = claimInfo.totalLossDateTime;
        }
        if ((i & 4) != 0) {
            str2 = claimInfo.totalLossType;
        }
        return claimInfo.copy(str, localDateTime, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClaimNumber() {
        return this.claimNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getTotalLossDateTime() {
        return this.totalLossDateTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTotalLossType() {
        return this.totalLossType;
    }

    public final ClaimInfo copy(String claimNumber, LocalDateTime totalLossDateTime, String totalLossType) {
        Intrinsics.checkNotNullParameter(claimNumber, "claimNumber");
        return new ClaimInfo(claimNumber, totalLossDateTime, totalLossType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClaimInfo)) {
            return false;
        }
        ClaimInfo claimInfo = (ClaimInfo) other;
        return Intrinsics.areEqual(this.claimNumber, claimInfo.claimNumber) && Intrinsics.areEqual(this.totalLossDateTime, claimInfo.totalLossDateTime) && Intrinsics.areEqual(this.totalLossType, claimInfo.totalLossType);
    }

    public int hashCode() {
        int iHashCode = this.claimNumber.hashCode() * 31;
        LocalDateTime localDateTime = this.totalLossDateTime;
        int iHashCode2 = (iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        String str = this.totalLossType;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ClaimInfo(claimNumber=" + this.claimNumber + ", totalLossDateTime=" + this.totalLossDateTime + ", totalLossType=" + this.totalLossType + ")";
    }

    /* JADX INFO: compiled from: ClaimInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/claim/domainObject/ClaimInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/claim/domainObject/ClaimInfo;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ClaimInfo> serializer() {
            return ClaimInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ClaimInfo(int i, String str, LocalDateTime localDateTime, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, ClaimInfo$$serializer.INSTANCE.getDescriptor());
        }
        this.claimNumber = str;
        if ((i & 2) == 0) {
            this.totalLossDateTime = null;
        } else {
            this.totalLossDateTime = localDateTime;
        }
        if ((i & 4) == 0) {
            this.totalLossType = null;
        } else {
            this.totalLossType = str2;
        }
    }

    public ClaimInfo(String claimNumber, LocalDateTime localDateTime, String str) {
        Intrinsics.checkNotNullParameter(claimNumber, "claimNumber");
        this.claimNumber = claimNumber;
        this.totalLossDateTime = localDateTime;
        this.totalLossType = str;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$workfileCommon(ClaimInfo self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.claimNumber);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.totalLossDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, LocalDateTimeSerializer.INSTANCE, self.totalLossDateTime);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.totalLossType == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.totalLossType);
    }

    public /* synthetic */ ClaimInfo(String str, LocalDateTime localDateTime, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : localDateTime, (i & 4) != 0 ? null : str2);
    }

    public final String getClaimNumber() {
        return this.claimNumber;
    }

    public final LocalDateTime getTotalLossDateTime() {
        return this.totalLossDateTime;
    }

    public final String getTotalLossType() {
        return this.totalLossType;
    }
}
