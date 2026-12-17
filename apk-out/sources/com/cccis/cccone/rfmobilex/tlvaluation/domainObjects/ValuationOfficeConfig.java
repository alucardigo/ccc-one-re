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

/* JADX INFO: compiled from: ValuationOfficeConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeConfig;", "", "tlUserProfile", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossUserProfile;", "conditionSettings", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossUserProfile;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossUserProfile;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTlUserProfile", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossUserProfile;", "getConditionSettings", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ValuationOfficeConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final SearchConditionsDetailResponse conditionSettings;
    private final TotalLossUserProfile tlUserProfile;

    public static /* synthetic */ ValuationOfficeConfig copy$default(ValuationOfficeConfig valuationOfficeConfig, TotalLossUserProfile totalLossUserProfile, SearchConditionsDetailResponse searchConditionsDetailResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            totalLossUserProfile = valuationOfficeConfig.tlUserProfile;
        }
        if ((i & 2) != 0) {
            searchConditionsDetailResponse = valuationOfficeConfig.conditionSettings;
        }
        return valuationOfficeConfig.copy(totalLossUserProfile, searchConditionsDetailResponse);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TotalLossUserProfile getTlUserProfile() {
        return this.tlUserProfile;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SearchConditionsDetailResponse getConditionSettings() {
        return this.conditionSettings;
    }

    public final ValuationOfficeConfig copy(TotalLossUserProfile tlUserProfile, SearchConditionsDetailResponse conditionSettings) {
        Intrinsics.checkNotNullParameter(tlUserProfile, "tlUserProfile");
        return new ValuationOfficeConfig(tlUserProfile, conditionSettings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValuationOfficeConfig)) {
            return false;
        }
        ValuationOfficeConfig valuationOfficeConfig = (ValuationOfficeConfig) other;
        return Intrinsics.areEqual(this.tlUserProfile, valuationOfficeConfig.tlUserProfile) && Intrinsics.areEqual(this.conditionSettings, valuationOfficeConfig.conditionSettings);
    }

    public int hashCode() {
        int iHashCode = this.tlUserProfile.hashCode() * 31;
        SearchConditionsDetailResponse searchConditionsDetailResponse = this.conditionSettings;
        return iHashCode + (searchConditionsDetailResponse == null ? 0 : searchConditionsDetailResponse.hashCode());
    }

    public String toString() {
        return "ValuationOfficeConfig(tlUserProfile=" + this.tlUserProfile + ", conditionSettings=" + this.conditionSettings + ")";
    }

    /* JADX INFO: compiled from: ValuationOfficeConfig.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeConfig;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ValuationOfficeConfig> serializer() {
            return ValuationOfficeConfig$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ValuationOfficeConfig(int i, TotalLossUserProfile totalLossUserProfile, SearchConditionsDetailResponse searchConditionsDetailResponse, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, ValuationOfficeConfig$$serializer.INSTANCE.getDescriptor());
        }
        this.tlUserProfile = totalLossUserProfile;
        if ((i & 2) == 0) {
            this.conditionSettings = null;
        } else {
            this.conditionSettings = searchConditionsDetailResponse;
        }
    }

    public ValuationOfficeConfig(TotalLossUserProfile tlUserProfile, SearchConditionsDetailResponse searchConditionsDetailResponse) {
        Intrinsics.checkNotNullParameter(tlUserProfile, "tlUserProfile");
        this.tlUserProfile = tlUserProfile;
        this.conditionSettings = searchConditionsDetailResponse;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(ValuationOfficeConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, TotalLossUserProfile$$serializer.INSTANCE, self.tlUserProfile);
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.conditionSettings == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 1, SearchConditionsDetailResponse$$serializer.INSTANCE, self.conditionSettings);
    }

    public /* synthetic */ ValuationOfficeConfig(TotalLossUserProfile totalLossUserProfile, SearchConditionsDetailResponse searchConditionsDetailResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(totalLossUserProfile, (i & 2) != 0 ? null : searchConditionsDetailResponse);
    }

    public final TotalLossUserProfile getTlUserProfile() {
        return this.tlUserProfile;
    }

    public final SearchConditionsDetailResponse getConditionSettings() {
        return this.conditionSettings;
    }
}
