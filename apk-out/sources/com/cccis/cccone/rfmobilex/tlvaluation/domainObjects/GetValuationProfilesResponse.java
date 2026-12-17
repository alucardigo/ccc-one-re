package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: GetValuationProfilesResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,BC\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bBS\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0006HÖ\u0081\u0004J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014¨\u0006-"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationProfilesResponse;", "", "totalLossIds", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;", "companyCode", "", "repairFacilityZip", "repairFacilityStateCode", "claimType", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTotalLossIds", "()Ljava/util/List;", "getCompanyCode", "()Ljava/lang/String;", "getRepairFacilityZip", "getRepairFacilityStateCode", "getClaimType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetValuationProfilesResponse {
    private final String claimType;
    private final String companyCode;
    private final String repairFacilityStateCode;
    private final String repairFacilityZip;
    private final List<TotalLossIdResponse> totalLossIds;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationProfilesResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GetValuationProfilesResponse._childSerializers$_anonymous_();
        }
    }), null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(TotalLossIdResponse$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetValuationProfilesResponse copy$default(GetValuationProfilesResponse getValuationProfilesResponse, List list, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = getValuationProfilesResponse.totalLossIds;
        }
        if ((i & 2) != 0) {
            str = getValuationProfilesResponse.companyCode;
        }
        if ((i & 4) != 0) {
            str2 = getValuationProfilesResponse.repairFacilityZip;
        }
        if ((i & 8) != 0) {
            str3 = getValuationProfilesResponse.repairFacilityStateCode;
        }
        if ((i & 16) != 0) {
            str4 = getValuationProfilesResponse.claimType;
        }
        String str5 = str4;
        String str6 = str2;
        return getValuationProfilesResponse.copy(list, str, str6, str3, str5);
    }

    public final List<TotalLossIdResponse> component1() {
        return this.totalLossIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCompanyCode() {
        return this.companyCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRepairFacilityZip() {
        return this.repairFacilityZip;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRepairFacilityStateCode() {
        return this.repairFacilityStateCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClaimType() {
        return this.claimType;
    }

    public final GetValuationProfilesResponse copy(List<TotalLossIdResponse> totalLossIds, String companyCode, String repairFacilityZip, String repairFacilityStateCode, String claimType) {
        Intrinsics.checkNotNullParameter(totalLossIds, "totalLossIds");
        Intrinsics.checkNotNullParameter(companyCode, "companyCode");
        return new GetValuationProfilesResponse(totalLossIds, companyCode, repairFacilityZip, repairFacilityStateCode, claimType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetValuationProfilesResponse)) {
            return false;
        }
        GetValuationProfilesResponse getValuationProfilesResponse = (GetValuationProfilesResponse) other;
        return Intrinsics.areEqual(this.totalLossIds, getValuationProfilesResponse.totalLossIds) && Intrinsics.areEqual(this.companyCode, getValuationProfilesResponse.companyCode) && Intrinsics.areEqual(this.repairFacilityZip, getValuationProfilesResponse.repairFacilityZip) && Intrinsics.areEqual(this.repairFacilityStateCode, getValuationProfilesResponse.repairFacilityStateCode) && Intrinsics.areEqual(this.claimType, getValuationProfilesResponse.claimType);
    }

    public int hashCode() {
        int iHashCode = ((this.totalLossIds.hashCode() * 31) + this.companyCode.hashCode()) * 31;
        String str = this.repairFacilityZip;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.repairFacilityStateCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.claimType;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "GetValuationProfilesResponse(totalLossIds=" + this.totalLossIds + ", companyCode=" + this.companyCode + ", repairFacilityZip=" + this.repairFacilityZip + ", repairFacilityStateCode=" + this.repairFacilityStateCode + ", claimType=" + this.claimType + ")";
    }

    /* JADX INFO: compiled from: GetValuationProfilesResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationProfilesResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationProfilesResponse;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GetValuationProfilesResponse> serializer() {
            return GetValuationProfilesResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetValuationProfilesResponse(int i, List list, String str, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (2 != (i & 2)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2, GetValuationProfilesResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.totalLossIds = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        this.companyCode = str;
        if ((i & 4) == 0) {
            this.repairFacilityZip = null;
        } else {
            this.repairFacilityZip = str2;
        }
        if ((i & 8) == 0) {
            this.repairFacilityStateCode = null;
        } else {
            this.repairFacilityStateCode = str3;
        }
        if ((i & 16) == 0) {
            this.claimType = null;
        } else {
            this.claimType = str4;
        }
    }

    public GetValuationProfilesResponse(List<TotalLossIdResponse> totalLossIds, String companyCode, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(totalLossIds, "totalLossIds");
        Intrinsics.checkNotNullParameter(companyCode, "companyCode");
        this.totalLossIds = totalLossIds;
        this.companyCode = companyCode;
        this.repairFacilityZip = str;
        this.repairFacilityStateCode = str2;
        this.claimType = str3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(GetValuationProfilesResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.totalLossIds, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.totalLossIds);
        }
        output.encodeStringElement(serialDesc, 1, self.companyCode);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.repairFacilityZip != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.repairFacilityZip);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.repairFacilityStateCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.repairFacilityStateCode);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.claimType == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.claimType);
    }

    public /* synthetic */ GetValuationProfilesResponse(List list, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4);
    }

    public final List<TotalLossIdResponse> getTotalLossIds() {
        return this.totalLossIds;
    }

    public final String getCompanyCode() {
        return this.companyCode;
    }

    public final String getRepairFacilityZip() {
        return this.repairFacilityZip;
    }

    public final String getRepairFacilityStateCode() {
        return this.repairFacilityStateCode;
    }

    public final String getClaimType() {
        return this.claimType;
    }
}
