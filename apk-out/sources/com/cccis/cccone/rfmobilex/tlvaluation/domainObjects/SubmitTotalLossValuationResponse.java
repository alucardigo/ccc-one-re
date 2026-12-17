package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SubmitTotalLossValuationResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SubmitTotalLossValuationResponse;", "", "vrNumber", "", "valuationUniqueReferenceId", "vehValuationDate", "Lkotlinx/datetime/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVrNumber", "()Ljava/lang/String;", "getValuationUniqueReferenceId$annotations", "()V", "getValuationUniqueReferenceId", "getVehValuationDate", "()Lkotlinx/datetime/LocalDateTime;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SubmitTotalLossValuationResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String valuationUniqueReferenceId;
    private final LocalDateTime vehValuationDate;
    private final String vrNumber;

    public static /* synthetic */ SubmitTotalLossValuationResponse copy$default(SubmitTotalLossValuationResponse submitTotalLossValuationResponse, String str, String str2, LocalDateTime localDateTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = submitTotalLossValuationResponse.vrNumber;
        }
        if ((i & 2) != 0) {
            str2 = submitTotalLossValuationResponse.valuationUniqueReferenceId;
        }
        if ((i & 4) != 0) {
            localDateTime = submitTotalLossValuationResponse.vehValuationDate;
        }
        return submitTotalLossValuationResponse.copy(str, str2, localDateTime);
    }

    @SerialName(TypedValues.Custom.S_REFERENCE)
    public static /* synthetic */ void getValuationUniqueReferenceId$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVrNumber() {
        return this.vrNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValuationUniqueReferenceId() {
        return this.valuationUniqueReferenceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getVehValuationDate() {
        return this.vehValuationDate;
    }

    public final SubmitTotalLossValuationResponse copy(String vrNumber, String valuationUniqueReferenceId, LocalDateTime vehValuationDate) {
        Intrinsics.checkNotNullParameter(vrNumber, "vrNumber");
        return new SubmitTotalLossValuationResponse(vrNumber, valuationUniqueReferenceId, vehValuationDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubmitTotalLossValuationResponse)) {
            return false;
        }
        SubmitTotalLossValuationResponse submitTotalLossValuationResponse = (SubmitTotalLossValuationResponse) other;
        return Intrinsics.areEqual(this.vrNumber, submitTotalLossValuationResponse.vrNumber) && Intrinsics.areEqual(this.valuationUniqueReferenceId, submitTotalLossValuationResponse.valuationUniqueReferenceId) && Intrinsics.areEqual(this.vehValuationDate, submitTotalLossValuationResponse.vehValuationDate);
    }

    public int hashCode() {
        int iHashCode = this.vrNumber.hashCode() * 31;
        String str = this.valuationUniqueReferenceId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LocalDateTime localDateTime = this.vehValuationDate;
        return iHashCode2 + (localDateTime != null ? localDateTime.hashCode() : 0);
    }

    public String toString() {
        return "SubmitTotalLossValuationResponse(vrNumber=" + this.vrNumber + ", valuationUniqueReferenceId=" + this.valuationUniqueReferenceId + ", vehValuationDate=" + this.vehValuationDate + ")";
    }

    /* JADX INFO: compiled from: SubmitTotalLossValuationResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SubmitTotalLossValuationResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SubmitTotalLossValuationResponse;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SubmitTotalLossValuationResponse> serializer() {
            return SubmitTotalLossValuationResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SubmitTotalLossValuationResponse(int i, String str, String str2, LocalDateTime localDateTime, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, SubmitTotalLossValuationResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.vrNumber = str;
        if ((i & 2) == 0) {
            this.valuationUniqueReferenceId = null;
        } else {
            this.valuationUniqueReferenceId = str2;
        }
        if ((i & 4) == 0) {
            this.vehValuationDate = null;
        } else {
            this.vehValuationDate = localDateTime;
        }
    }

    public SubmitTotalLossValuationResponse(String vrNumber, String str, LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(vrNumber, "vrNumber");
        this.vrNumber = vrNumber;
        this.valuationUniqueReferenceId = str;
        this.vehValuationDate = localDateTime;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(SubmitTotalLossValuationResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.vrNumber);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.valuationUniqueReferenceId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.valuationUniqueReferenceId);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.vehValuationDate == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, LocalDateTimeSerializer.INSTANCE, self.vehValuationDate);
    }

    public /* synthetic */ SubmitTotalLossValuationResponse(String str, String str2, LocalDateTime localDateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : localDateTime);
    }

    public final String getVrNumber() {
        return this.vrNumber;
    }

    public final String getValuationUniqueReferenceId() {
        return this.valuationUniqueReferenceId;
    }

    public final LocalDateTime getVehValuationDate() {
        return this.vehValuationDate;
    }
}
