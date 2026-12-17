package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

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

/* JADX INFO: compiled from: SearchConditionsDetailRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bBU\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006."}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailRequest;", "", "stateCode", "", "totalLossId", "cccRefId36", "modelYear", "", "lossDate", "coverageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStateCode", "()Ljava/lang/String;", "getTotalLossId", "getCccRefId36", "getModelYear", "()I", "getLossDate", "getCoverageType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SearchConditionsDetailRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String cccRefId36;
    private final String coverageType;
    private final String lossDate;
    private final int modelYear;
    private final String stateCode;
    private final String totalLossId;

    public static /* synthetic */ SearchConditionsDetailRequest copy$default(SearchConditionsDetailRequest searchConditionsDetailRequest, String str, String str2, String str3, int i, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = searchConditionsDetailRequest.stateCode;
        }
        if ((i2 & 2) != 0) {
            str2 = searchConditionsDetailRequest.totalLossId;
        }
        if ((i2 & 4) != 0) {
            str3 = searchConditionsDetailRequest.cccRefId36;
        }
        if ((i2 & 8) != 0) {
            i = searchConditionsDetailRequest.modelYear;
        }
        if ((i2 & 16) != 0) {
            str4 = searchConditionsDetailRequest.lossDate;
        }
        if ((i2 & 32) != 0) {
            str5 = searchConditionsDetailRequest.coverageType;
        }
        String str6 = str4;
        String str7 = str5;
        return searchConditionsDetailRequest.copy(str, str2, str3, i, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStateCode() {
        return this.stateCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTotalLossId() {
        return this.totalLossId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCccRefId36() {
        return this.cccRefId36;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getModelYear() {
        return this.modelYear;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLossDate() {
        return this.lossDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCoverageType() {
        return this.coverageType;
    }

    public final SearchConditionsDetailRequest copy(String stateCode, String totalLossId, String cccRefId36, int modelYear, String lossDate, String coverageType) {
        Intrinsics.checkNotNullParameter(stateCode, "stateCode");
        Intrinsics.checkNotNullParameter(totalLossId, "totalLossId");
        Intrinsics.checkNotNullParameter(lossDate, "lossDate");
        return new SearchConditionsDetailRequest(stateCode, totalLossId, cccRefId36, modelYear, lossDate, coverageType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchConditionsDetailRequest)) {
            return false;
        }
        SearchConditionsDetailRequest searchConditionsDetailRequest = (SearchConditionsDetailRequest) other;
        return Intrinsics.areEqual(this.stateCode, searchConditionsDetailRequest.stateCode) && Intrinsics.areEqual(this.totalLossId, searchConditionsDetailRequest.totalLossId) && Intrinsics.areEqual(this.cccRefId36, searchConditionsDetailRequest.cccRefId36) && this.modelYear == searchConditionsDetailRequest.modelYear && Intrinsics.areEqual(this.lossDate, searchConditionsDetailRequest.lossDate) && Intrinsics.areEqual(this.coverageType, searchConditionsDetailRequest.coverageType);
    }

    public int hashCode() {
        int iHashCode = ((this.stateCode.hashCode() * 31) + this.totalLossId.hashCode()) * 31;
        String str = this.cccRefId36;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.modelYear)) * 31) + this.lossDate.hashCode()) * 31;
        String str2 = this.coverageType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SearchConditionsDetailRequest(stateCode=" + this.stateCode + ", totalLossId=" + this.totalLossId + ", cccRefId36=" + this.cccRefId36 + ", modelYear=" + this.modelYear + ", lossDate=" + this.lossDate + ", coverageType=" + this.coverageType + ")";
    }

    /* JADX INFO: compiled from: SearchConditionsDetailRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailRequest;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SearchConditionsDetailRequest> serializer() {
            return SearchConditionsDetailRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SearchConditionsDetailRequest(int i, String str, String str2, String str3, int i2, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (27 != (i & 27)) {
            PluginExceptionsKt.throwMissingFieldException(i, 27, SearchConditionsDetailRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.stateCode = str;
        this.totalLossId = str2;
        if ((i & 4) == 0) {
            this.cccRefId36 = null;
        } else {
            this.cccRefId36 = str3;
        }
        this.modelYear = i2;
        this.lossDate = str4;
        if ((i & 32) == 0) {
            this.coverageType = null;
        } else {
            this.coverageType = str5;
        }
    }

    public SearchConditionsDetailRequest(String stateCode, String totalLossId, String str, int i, String lossDate, String str2) {
        Intrinsics.checkNotNullParameter(stateCode, "stateCode");
        Intrinsics.checkNotNullParameter(totalLossId, "totalLossId");
        Intrinsics.checkNotNullParameter(lossDate, "lossDate");
        this.stateCode = stateCode;
        this.totalLossId = totalLossId;
        this.cccRefId36 = str;
        this.modelYear = i;
        this.lossDate = lossDate;
        this.coverageType = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(SearchConditionsDetailRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.stateCode);
        output.encodeStringElement(serialDesc, 1, self.totalLossId);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.cccRefId36 != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.cccRefId36);
        }
        output.encodeIntElement(serialDesc, 3, self.modelYear);
        output.encodeStringElement(serialDesc, 4, self.lossDate);
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.coverageType == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.coverageType);
    }

    public /* synthetic */ SearchConditionsDetailRequest(String str, String str2, String str3, int i, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, i, str4, (i2 & 32) != 0 ? null : str5);
    }

    public final String getStateCode() {
        return this.stateCode;
    }

    public final String getTotalLossId() {
        return this.totalLossId;
    }

    public final String getCccRefId36() {
        return this.cccRefId36;
    }

    public final int getModelYear() {
        return this.modelYear;
    }

    public final String getLossDate() {
        return this.lossDate;
    }

    public final String getCoverageType() {
        return this.coverageType;
    }
}
