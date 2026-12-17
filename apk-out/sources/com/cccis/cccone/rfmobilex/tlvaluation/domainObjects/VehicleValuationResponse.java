package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: VehicleValuationResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000267B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eBa\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003Jb\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u000bHÖ\u0081\u0004J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001a\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001f¨\u00068"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;", "", "cashValue", "", "cashValueSpecified", "", "salvageValue", "salvageValueSpecified", "validationDate", "Lkotlinx/datetime/LocalDateTime;", "id", "", "response", "<init>", "(Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Boolean;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Boolean;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCashValue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCashValueSpecified", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSalvageValue", "getSalvageValueSpecified", "getValidationDate", "()Lkotlinx/datetime/LocalDateTime;", "getId", "()Ljava/lang/String;", "getResponse", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Boolean;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;)Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class VehicleValuationResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Double cashValue;
    private final Boolean cashValueSpecified;
    private final String id;
    private final String response;
    private final Double salvageValue;
    private final Boolean salvageValueSpecified;
    private final LocalDateTime validationDate;

    public VehicleValuationResponse() {
        this((Double) null, (Boolean) null, (Double) null, (Boolean) null, (LocalDateTime) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ VehicleValuationResponse copy$default(VehicleValuationResponse vehicleValuationResponse, Double d, Boolean bool, Double d2, Boolean bool2, LocalDateTime localDateTime, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = vehicleValuationResponse.cashValue;
        }
        if ((i & 2) != 0) {
            bool = vehicleValuationResponse.cashValueSpecified;
        }
        if ((i & 4) != 0) {
            d2 = vehicleValuationResponse.salvageValue;
        }
        if ((i & 8) != 0) {
            bool2 = vehicleValuationResponse.salvageValueSpecified;
        }
        if ((i & 16) != 0) {
            localDateTime = vehicleValuationResponse.validationDate;
        }
        if ((i & 32) != 0) {
            str = vehicleValuationResponse.id;
        }
        if ((i & 64) != 0) {
            str2 = vehicleValuationResponse.response;
        }
        String str3 = str;
        String str4 = str2;
        LocalDateTime localDateTime2 = localDateTime;
        Double d3 = d2;
        return vehicleValuationResponse.copy(d, bool, d3, bool2, localDateTime2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getCashValue() {
        return this.cashValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getCashValueSpecified() {
        return this.cashValueSpecified;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getSalvageValue() {
        return this.salvageValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getSalvageValueSpecified() {
        return this.salvageValueSpecified;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getValidationDate() {
        return this.validationDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    public final VehicleValuationResponse copy(Double cashValue, Boolean cashValueSpecified, Double salvageValue, Boolean salvageValueSpecified, LocalDateTime validationDate, String id, String response) {
        return new VehicleValuationResponse(cashValue, cashValueSpecified, salvageValue, salvageValueSpecified, validationDate, id, response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleValuationResponse)) {
            return false;
        }
        VehicleValuationResponse vehicleValuationResponse = (VehicleValuationResponse) other;
        return Intrinsics.areEqual((Object) this.cashValue, (Object) vehicleValuationResponse.cashValue) && Intrinsics.areEqual(this.cashValueSpecified, vehicleValuationResponse.cashValueSpecified) && Intrinsics.areEqual((Object) this.salvageValue, (Object) vehicleValuationResponse.salvageValue) && Intrinsics.areEqual(this.salvageValueSpecified, vehicleValuationResponse.salvageValueSpecified) && Intrinsics.areEqual(this.validationDate, vehicleValuationResponse.validationDate) && Intrinsics.areEqual(this.id, vehicleValuationResponse.id) && Intrinsics.areEqual(this.response, vehicleValuationResponse.response);
    }

    public int hashCode() {
        Double d = this.cashValue;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Boolean bool = this.cashValueSpecified;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d2 = this.salvageValue;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Boolean bool2 = this.salvageValueSpecified;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        LocalDateTime localDateTime = this.validationDate;
        int iHashCode5 = (iHashCode4 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        String str = this.id;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.response;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "VehicleValuationResponse(cashValue=" + this.cashValue + ", cashValueSpecified=" + this.cashValueSpecified + ", salvageValue=" + this.salvageValue + ", salvageValueSpecified=" + this.salvageValueSpecified + ", validationDate=" + this.validationDate + ", id=" + this.id + ", response=" + this.response + ")";
    }

    /* JADX INFO: compiled from: VehicleValuationResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationResponse;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<VehicleValuationResponse> serializer() {
            return VehicleValuationResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ VehicleValuationResponse(int i, Double d, Boolean bool, Double d2, Boolean bool2, LocalDateTime localDateTime, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.cashValue = null;
        } else {
            this.cashValue = d;
        }
        if ((i & 2) == 0) {
            this.cashValueSpecified = null;
        } else {
            this.cashValueSpecified = bool;
        }
        if ((i & 4) == 0) {
            this.salvageValue = null;
        } else {
            this.salvageValue = d2;
        }
        if ((i & 8) == 0) {
            this.salvageValueSpecified = null;
        } else {
            this.salvageValueSpecified = bool2;
        }
        if ((i & 16) == 0) {
            this.validationDate = null;
        } else {
            this.validationDate = localDateTime;
        }
        if ((i & 32) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i & 64) == 0) {
            this.response = null;
        } else {
            this.response = str2;
        }
    }

    public VehicleValuationResponse(Double d, Boolean bool, Double d2, Boolean bool2, LocalDateTime localDateTime, String str, String str2) {
        this.cashValue = d;
        this.cashValueSpecified = bool;
        this.salvageValue = d2;
        this.salvageValueSpecified = bool2;
        this.validationDate = localDateTime;
        this.id = str;
        this.response = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(VehicleValuationResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.cashValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, DoubleSerializer.INSTANCE, self.cashValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.cashValueSpecified != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, BooleanSerializer.INSTANCE, self.cashValueSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.salvageValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, DoubleSerializer.INSTANCE, self.salvageValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.salvageValueSpecified != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, BooleanSerializer.INSTANCE, self.salvageValueSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.validationDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LocalDateTimeSerializer.INSTANCE, self.validationDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.id);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.response == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.response);
    }

    public /* synthetic */ VehicleValuationResponse(Double d, Boolean bool, Double d2, Boolean bool2, LocalDateTime localDateTime, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : d, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : d2, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? null : localDateTime, (i & 32) != 0 ? null : str, (i & 64) != 0 ? null : str2);
    }

    public final Double getCashValue() {
        return this.cashValue;
    }

    public final Boolean getCashValueSpecified() {
        return this.cashValueSpecified;
    }

    public final Double getSalvageValue() {
        return this.salvageValue;
    }

    public final Boolean getSalvageValueSpecified() {
        return this.salvageValueSpecified;
    }

    public final LocalDateTime getValidationDate() {
        return this.validationDate;
    }

    public final String getId() {
        return this.id;
    }

    public final String getResponse() {
        return this.response;
    }
}
