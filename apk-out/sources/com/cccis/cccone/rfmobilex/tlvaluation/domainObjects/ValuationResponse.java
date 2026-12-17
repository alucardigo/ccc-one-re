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
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ValuationResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fBk\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001cJn\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010+J\u0014\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0011HÖ\u0081\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001cR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001f\u0010\u001cR\u0015\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b \u0010\u001cR\u0015\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b!\u0010\u001c¨\u0006<"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationResponse;", "", "vehicleValuationRequest", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;", "vehicleValuationResponse", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;", "totalLossStatus", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossStatus;", "submittedTaxableAdjustmentAmount", "", "submittedNonTaxableAdjustmentAmount", "supplementalPreTaxAdjustment", "supplementalPostTaxAdjustment", "salesTax", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossStatus;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossStatus;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVehicleValuationRequest", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;", "getVehicleValuationResponse", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;", "getTotalLossStatus", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossStatus;", "getSubmittedTaxableAdjustmentAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getSubmittedNonTaxableAdjustmentAmount", "getSupplementalPreTaxAdjustment", "getSupplementalPostTaxAdjustment", "getSalesTax", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossStatus;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationResponse;", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ValuationResponse {
    private final Double salesTax;
    private final Double submittedNonTaxableAdjustmentAmount;
    private final Double submittedTaxableAdjustmentAmount;
    private final Double supplementalPostTaxAdjustment;
    private final Double supplementalPreTaxAdjustment;
    private final TotalLossStatus totalLossStatus;
    private final VehicleValuationRequest vehicleValuationRequest;
    private final VehicleValuationResponse vehicleValuationResponse;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ValuationResponse._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null};

    public ValuationResponse() {
        this((VehicleValuationRequest) null, (VehicleValuationResponse) null, (TotalLossStatus) null, (Double) null, (Double) null, (Double) null, (Double) null, (Double) null, 255, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return TotalLossStatus.INSTANCE.serializer();
    }

    public static /* synthetic */ ValuationResponse copy$default(ValuationResponse valuationResponse, VehicleValuationRequest vehicleValuationRequest, VehicleValuationResponse vehicleValuationResponse, TotalLossStatus totalLossStatus, Double d, Double d2, Double d3, Double d4, Double d5, int i, Object obj) {
        if ((i & 1) != 0) {
            vehicleValuationRequest = valuationResponse.vehicleValuationRequest;
        }
        if ((i & 2) != 0) {
            vehicleValuationResponse = valuationResponse.vehicleValuationResponse;
        }
        if ((i & 4) != 0) {
            totalLossStatus = valuationResponse.totalLossStatus;
        }
        if ((i & 8) != 0) {
            d = valuationResponse.submittedTaxableAdjustmentAmount;
        }
        if ((i & 16) != 0) {
            d2 = valuationResponse.submittedNonTaxableAdjustmentAmount;
        }
        if ((i & 32) != 0) {
            d3 = valuationResponse.supplementalPreTaxAdjustment;
        }
        if ((i & 64) != 0) {
            d4 = valuationResponse.supplementalPostTaxAdjustment;
        }
        if ((i & 128) != 0) {
            d5 = valuationResponse.salesTax;
        }
        Double d6 = d4;
        Double d7 = d5;
        Double d8 = d2;
        Double d9 = d3;
        return valuationResponse.copy(vehicleValuationRequest, vehicleValuationResponse, totalLossStatus, d, d8, d9, d6, d7);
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

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getSalesTax() {
        return this.salesTax;
    }

    public final ValuationResponse copy(VehicleValuationRequest vehicleValuationRequest, VehicleValuationResponse vehicleValuationResponse, TotalLossStatus totalLossStatus, Double submittedTaxableAdjustmentAmount, Double submittedNonTaxableAdjustmentAmount, Double supplementalPreTaxAdjustment, Double supplementalPostTaxAdjustment, Double salesTax) {
        return new ValuationResponse(vehicleValuationRequest, vehicleValuationResponse, totalLossStatus, submittedTaxableAdjustmentAmount, submittedNonTaxableAdjustmentAmount, supplementalPreTaxAdjustment, supplementalPostTaxAdjustment, salesTax);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValuationResponse)) {
            return false;
        }
        ValuationResponse valuationResponse = (ValuationResponse) other;
        return Intrinsics.areEqual(this.vehicleValuationRequest, valuationResponse.vehicleValuationRequest) && Intrinsics.areEqual(this.vehicleValuationResponse, valuationResponse.vehicleValuationResponse) && this.totalLossStatus == valuationResponse.totalLossStatus && Intrinsics.areEqual((Object) this.submittedTaxableAdjustmentAmount, (Object) valuationResponse.submittedTaxableAdjustmentAmount) && Intrinsics.areEqual((Object) this.submittedNonTaxableAdjustmentAmount, (Object) valuationResponse.submittedNonTaxableAdjustmentAmount) && Intrinsics.areEqual((Object) this.supplementalPreTaxAdjustment, (Object) valuationResponse.supplementalPreTaxAdjustment) && Intrinsics.areEqual((Object) this.supplementalPostTaxAdjustment, (Object) valuationResponse.supplementalPostTaxAdjustment) && Intrinsics.areEqual((Object) this.salesTax, (Object) valuationResponse.salesTax);
    }

    public int hashCode() {
        VehicleValuationRequest vehicleValuationRequest = this.vehicleValuationRequest;
        int iHashCode = (vehicleValuationRequest == null ? 0 : vehicleValuationRequest.hashCode()) * 31;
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
        int iHashCode7 = (iHashCode6 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.salesTax;
        return iHashCode7 + (d5 != null ? d5.hashCode() : 0);
    }

    public String toString() {
        return "ValuationResponse(vehicleValuationRequest=" + this.vehicleValuationRequest + ", vehicleValuationResponse=" + this.vehicleValuationResponse + ", totalLossStatus=" + this.totalLossStatus + ", submittedTaxableAdjustmentAmount=" + this.submittedTaxableAdjustmentAmount + ", submittedNonTaxableAdjustmentAmount=" + this.submittedNonTaxableAdjustmentAmount + ", supplementalPreTaxAdjustment=" + this.supplementalPreTaxAdjustment + ", supplementalPostTaxAdjustment=" + this.supplementalPostTaxAdjustment + ", salesTax=" + this.salesTax + ")";
    }

    /* JADX INFO: compiled from: ValuationResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationResponse;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ValuationResponse> serializer() {
            return ValuationResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ValuationResponse(int i, VehicleValuationRequest vehicleValuationRequest, VehicleValuationResponse vehicleValuationResponse, TotalLossStatus totalLossStatus, Double d, Double d2, Double d3, Double d4, Double d5, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.vehicleValuationRequest = null;
        } else {
            this.vehicleValuationRequest = vehicleValuationRequest;
        }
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
        if ((i & 128) == 0) {
            this.salesTax = null;
        } else {
            this.salesTax = d5;
        }
    }

    public ValuationResponse(VehicleValuationRequest vehicleValuationRequest, VehicleValuationResponse vehicleValuationResponse, TotalLossStatus totalLossStatus, Double d, Double d2, Double d3, Double d4, Double d5) {
        this.vehicleValuationRequest = vehicleValuationRequest;
        this.vehicleValuationResponse = vehicleValuationResponse;
        this.totalLossStatus = totalLossStatus;
        this.submittedTaxableAdjustmentAmount = d;
        this.submittedNonTaxableAdjustmentAmount = d2;
        this.supplementalPreTaxAdjustment = d3;
        this.supplementalPostTaxAdjustment = d4;
        this.salesTax = d5;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(ValuationResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.vehicleValuationRequest != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, VehicleValuationRequest$$serializer.INSTANCE, self.vehicleValuationRequest);
        }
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
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.supplementalPostTaxAdjustment != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, DoubleSerializer.INSTANCE, self.supplementalPostTaxAdjustment);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && self.salesTax == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 7, DoubleSerializer.INSTANCE, self.salesTax);
    }

    public /* synthetic */ ValuationResponse(VehicleValuationRequest vehicleValuationRequest, VehicleValuationResponse vehicleValuationResponse, TotalLossStatus totalLossStatus, Double d, Double d2, Double d3, Double d4, Double d5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : vehicleValuationRequest, (i & 2) != 0 ? null : vehicleValuationResponse, (i & 4) != 0 ? null : totalLossStatus, (i & 8) != 0 ? null : d, (i & 16) != 0 ? null : d2, (i & 32) != 0 ? null : d3, (i & 64) != 0 ? null : d4, (i & 128) != 0 ? null : d5);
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

    public final Double getSalesTax() {
        return this.salesTax;
    }
}
