package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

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
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ValuationRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000278BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eBa\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ`\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004J%\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001¢\u0006\u0002\b6R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001e\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001f\u0010\u001b¨\u00069"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationRequest;", "", "vehicleValuationRequest", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;", "vehicleValuationResponse", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;", "totalLossStatus", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossStatus;", "submittedTaxableAdjustmentAmount", "", "submittedNonTaxableAdjustmentAmount", "supplementalPreTaxAdjustment", "supplementalPostTaxAdjustment", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossStatus;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossStatus;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVehicleValuationRequest", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;", "getVehicleValuationResponse", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;", "getTotalLossStatus", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossStatus;", "getSubmittedTaxableAdjustmentAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getSubmittedNonTaxableAdjustmentAmount", "getSupplementalPreTaxAdjustment", "getSupplementalPostTaxAdjustment", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossStatus;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationRequest;", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ValuationRequest {
    private final Double submittedNonTaxableAdjustmentAmount;
    private final Double submittedTaxableAdjustmentAmount;
    private final Double supplementalPostTaxAdjustment;
    private final Double supplementalPreTaxAdjustment;
    private final TotalLossStatus totalLossStatus;
    private final VehicleValuationRequest vehicleValuationRequest;
    private final VehicleValuationResponse vehicleValuationResponse;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ValuationRequest._childSerializers$_anonymous_();
        }
    }), null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return TotalLossStatus.INSTANCE.serializer();
    }

    public static /* synthetic */ ValuationRequest copy$default(ValuationRequest valuationRequest, VehicleValuationRequest vehicleValuationRequest, VehicleValuationResponse vehicleValuationResponse, TotalLossStatus totalLossStatus, Double d, Double d2, Double d3, Double d4, int i, Object obj) {
        if ((i & 1) != 0) {
            vehicleValuationRequest = valuationRequest.vehicleValuationRequest;
        }
        if ((i & 2) != 0) {
            vehicleValuationResponse = valuationRequest.vehicleValuationResponse;
        }
        if ((i & 4) != 0) {
            totalLossStatus = valuationRequest.totalLossStatus;
        }
        if ((i & 8) != 0) {
            d = valuationRequest.submittedTaxableAdjustmentAmount;
        }
        if ((i & 16) != 0) {
            d2 = valuationRequest.submittedNonTaxableAdjustmentAmount;
        }
        if ((i & 32) != 0) {
            d3 = valuationRequest.supplementalPreTaxAdjustment;
        }
        if ((i & 64) != 0) {
            d4 = valuationRequest.supplementalPostTaxAdjustment;
        }
        Double d5 = d3;
        Double d6 = d4;
        Double d7 = d2;
        TotalLossStatus totalLossStatus2 = totalLossStatus;
        return valuationRequest.copy(vehicleValuationRequest, vehicleValuationResponse, totalLossStatus2, d, d7, d5, d6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VehicleValuationRequest getVehicleValuationRequest() {
        return this.vehicleValuationRequest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VehicleValuationResponse getVehicleValuationResponse() {
        return this.vehicleValuationResponse;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TotalLossStatus getTotalLossStatus() {
        return this.totalLossStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getSubmittedTaxableAdjustmentAmount() {
        return this.submittedTaxableAdjustmentAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getSubmittedNonTaxableAdjustmentAmount() {
        return this.submittedNonTaxableAdjustmentAmount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getSupplementalPreTaxAdjustment() {
        return this.supplementalPreTaxAdjustment;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getSupplementalPostTaxAdjustment() {
        return this.supplementalPostTaxAdjustment;
    }

    public final ValuationRequest copy(VehicleValuationRequest vehicleValuationRequest, VehicleValuationResponse vehicleValuationResponse, TotalLossStatus totalLossStatus, Double submittedTaxableAdjustmentAmount, Double submittedNonTaxableAdjustmentAmount, Double supplementalPreTaxAdjustment, Double supplementalPostTaxAdjustment) {
        Intrinsics.checkNotNullParameter(vehicleValuationRequest, "vehicleValuationRequest");
        return new ValuationRequest(vehicleValuationRequest, vehicleValuationResponse, totalLossStatus, submittedTaxableAdjustmentAmount, submittedNonTaxableAdjustmentAmount, supplementalPreTaxAdjustment, supplementalPostTaxAdjustment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValuationRequest)) {
            return false;
        }
        ValuationRequest valuationRequest = (ValuationRequest) other;
        return Intrinsics.areEqual(this.vehicleValuationRequest, valuationRequest.vehicleValuationRequest) && Intrinsics.areEqual(this.vehicleValuationResponse, valuationRequest.vehicleValuationResponse) && this.totalLossStatus == valuationRequest.totalLossStatus && Intrinsics.areEqual((Object) this.submittedTaxableAdjustmentAmount, (Object) valuationRequest.submittedTaxableAdjustmentAmount) && Intrinsics.areEqual((Object) this.submittedNonTaxableAdjustmentAmount, (Object) valuationRequest.submittedNonTaxableAdjustmentAmount) && Intrinsics.areEqual((Object) this.supplementalPreTaxAdjustment, (Object) valuationRequest.supplementalPreTaxAdjustment) && Intrinsics.areEqual((Object) this.supplementalPostTaxAdjustment, (Object) valuationRequest.supplementalPostTaxAdjustment);
    }

    public int hashCode() {
        int iHashCode = this.vehicleValuationRequest.hashCode() * 31;
        VehicleValuationResponse vehicleValuationResponse = this.vehicleValuationResponse;
        int iHashCode2 = (iHashCode + (vehicleValuationResponse == null ? 0 : vehicleValuationResponse.hashCode())) * 31;
        TotalLossStatus totalLossStatus = this.totalLossStatus;
        int iHashCode3 = (iHashCode2 + (totalLossStatus == null ? 0 : totalLossStatus.hashCode())) * 31;
        Double d = this.submittedTaxableAdjustmentAmount;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.submittedNonTaxableAdjustmentAmount;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.supplementalPreTaxAdjustment;
        int iHashCode6 = (iHashCode5 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.supplementalPostTaxAdjustment;
        return iHashCode6 + (d4 != null ? d4.hashCode() : 0);
    }

    public String toString() {
        return "ValuationRequest(vehicleValuationRequest=" + this.vehicleValuationRequest + ", vehicleValuationResponse=" + this.vehicleValuationResponse + ", totalLossStatus=" + this.totalLossStatus + ", submittedTaxableAdjustmentAmount=" + this.submittedTaxableAdjustmentAmount + ", submittedNonTaxableAdjustmentAmount=" + this.submittedNonTaxableAdjustmentAmount + ", supplementalPreTaxAdjustment=" + this.supplementalPreTaxAdjustment + ", supplementalPostTaxAdjustment=" + this.supplementalPostTaxAdjustment + ")";
    }

    /* JADX INFO: compiled from: ValuationRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationRequest;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ValuationRequest> serializer() {
            return ValuationRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ValuationRequest(int i, VehicleValuationRequest vehicleValuationRequest, VehicleValuationResponse vehicleValuationResponse, TotalLossStatus totalLossStatus, Double d, Double d2, Double d3, Double d4, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, ValuationRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.vehicleValuationRequest = vehicleValuationRequest;
        if ((i & 2) == 0) {
            this.vehicleValuationResponse = null;
        } else {
            this.vehicleValuationResponse = vehicleValuationResponse;
        }
        if ((i & 4) == 0) {
            this.totalLossStatus = null;
        } else {
            this.totalLossStatus = totalLossStatus;
        }
        if ((i & 8) == 0) {
            this.submittedTaxableAdjustmentAmount = null;
        } else {
            this.submittedTaxableAdjustmentAmount = d;
        }
        if ((i & 16) == 0) {
            this.submittedNonTaxableAdjustmentAmount = null;
        } else {
            this.submittedNonTaxableAdjustmentAmount = d2;
        }
        if ((i & 32) == 0) {
            this.supplementalPreTaxAdjustment = null;
        } else {
            this.supplementalPreTaxAdjustment = d3;
        }
        if ((i & 64) == 0) {
            this.supplementalPostTaxAdjustment = null;
        } else {
            this.supplementalPostTaxAdjustment = d4;
        }
    }

    public ValuationRequest(VehicleValuationRequest vehicleValuationRequest, VehicleValuationResponse vehicleValuationResponse, TotalLossStatus totalLossStatus, Double d, Double d2, Double d3, Double d4) {
        Intrinsics.checkNotNullParameter(vehicleValuationRequest, "vehicleValuationRequest");
        this.vehicleValuationRequest = vehicleValuationRequest;
        this.vehicleValuationResponse = vehicleValuationResponse;
        this.totalLossStatus = totalLossStatus;
        this.submittedTaxableAdjustmentAmount = d;
        this.submittedNonTaxableAdjustmentAmount = d2;
        this.supplementalPreTaxAdjustment = d3;
        this.supplementalPostTaxAdjustment = d4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(ValuationRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, VehicleValuationRequest$$serializer.INSTANCE, self.vehicleValuationRequest);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.vehicleValuationResponse != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, VehicleValuationResponse$$serializer.INSTANCE, self.vehicleValuationResponse);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.totalLossStatus != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.totalLossStatus);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.submittedTaxableAdjustmentAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, DoubleSerializer.INSTANCE, self.submittedTaxableAdjustmentAmount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.submittedNonTaxableAdjustmentAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, DoubleSerializer.INSTANCE, self.submittedNonTaxableAdjustmentAmount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.supplementalPreTaxAdjustment != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, DoubleSerializer.INSTANCE, self.supplementalPreTaxAdjustment);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.supplementalPostTaxAdjustment == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 6, DoubleSerializer.INSTANCE, self.supplementalPostTaxAdjustment);
    }

    public /* synthetic */ ValuationRequest(VehicleValuationRequest vehicleValuationRequest, VehicleValuationResponse vehicleValuationResponse, TotalLossStatus totalLossStatus, Double d, Double d2, Double d3, Double d4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(vehicleValuationRequest, (i & 2) != 0 ? null : vehicleValuationResponse, (i & 4) != 0 ? null : totalLossStatus, (i & 8) != 0 ? null : d, (i & 16) != 0 ? null : d2, (i & 32) != 0 ? null : d3, (i & 64) != 0 ? null : d4);
    }

    public final VehicleValuationRequest getVehicleValuationRequest() {
        return this.vehicleValuationRequest;
    }

    public final VehicleValuationResponse getVehicleValuationResponse() {
        return this.vehicleValuationResponse;
    }

    public final TotalLossStatus getTotalLossStatus() {
        return this.totalLossStatus;
    }

    public final Double getSubmittedTaxableAdjustmentAmount() {
        return this.submittedTaxableAdjustmentAmount;
    }

    public final Double getSubmittedNonTaxableAdjustmentAmount() {
        return this.submittedNonTaxableAdjustmentAmount;
    }

    public final Double getSupplementalPreTaxAdjustment() {
        return this.supplementalPreTaxAdjustment;
    }

    public final Double getSupplementalPostTaxAdjustment() {
        return this.supplementalPostTaxAdjustment;
    }
}
