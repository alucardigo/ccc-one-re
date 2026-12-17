package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: GetTimeCardResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetTimeCardResponse;", "", "response", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "hasPastTimeCardActivePunch", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getResponse", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "getHasPastTimeCardActivePunch", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetTimeCardResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean hasPastTimeCardActivePunch;
    private final TimecardResponse response;

    /* JADX WARN: Multi-variable type inference failed */
    public GetTimeCardResponse() {
        this((TimecardResponse) null, false, 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ GetTimeCardResponse copy$default(GetTimeCardResponse getTimeCardResponse, TimecardResponse timecardResponse, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            timecardResponse = getTimeCardResponse.response;
        }
        if ((i & 2) != 0) {
            z = getTimeCardResponse.hasPastTimeCardActivePunch;
        }
        return getTimeCardResponse.copy(timecardResponse, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TimecardResponse getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasPastTimeCardActivePunch() {
        return this.hasPastTimeCardActivePunch;
    }

    public final GetTimeCardResponse copy(TimecardResponse response, boolean hasPastTimeCardActivePunch) {
        return new GetTimeCardResponse(response, hasPastTimeCardActivePunch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetTimeCardResponse)) {
            return false;
        }
        GetTimeCardResponse getTimeCardResponse = (GetTimeCardResponse) other;
        return Intrinsics.areEqual(this.response, getTimeCardResponse.response) && this.hasPastTimeCardActivePunch == getTimeCardResponse.hasPastTimeCardActivePunch;
    }

    public int hashCode() {
        TimecardResponse timecardResponse = this.response;
        return ((timecardResponse == null ? 0 : timecardResponse.hashCode()) * 31) + Boolean.hashCode(this.hasPastTimeCardActivePunch);
    }

    public String toString() {
        return "GetTimeCardResponse(response=" + this.response + ", hasPastTimeCardActivePunch=" + this.hasPastTimeCardActivePunch + ")";
    }

    /* JADX INFO: compiled from: GetTimeCardResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetTimeCardResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetTimeCardResponse;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GetTimeCardResponse> serializer() {
            return GetTimeCardResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetTimeCardResponse(int i, TimecardResponse timecardResponse, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        this.response = (i & 1) == 0 ? null : timecardResponse;
        if ((i & 2) == 0) {
            this.hasPastTimeCardActivePunch = false;
        } else {
            this.hasPastTimeCardActivePunch = z;
        }
    }

    public GetTimeCardResponse(TimecardResponse timecardResponse, boolean z) {
        this.response = timecardResponse;
        this.hasPastTimeCardActivePunch = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(GetTimeCardResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.response != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, TimecardResponse$$serializer.INSTANCE, self.response);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.hasPastTimeCardActivePunch) {
            output.encodeBooleanElement(serialDesc, 1, self.hasPastTimeCardActivePunch);
        }
    }

    public /* synthetic */ GetTimeCardResponse(TimecardResponse timecardResponse, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : timecardResponse, (i & 2) != 0 ? false : z);
    }

    public final TimecardResponse getResponse() {
        return this.response;
    }

    public final boolean getHasPastTimeCardActivePunch() {
        return this.hasPastTimeCardActivePunch;
    }
}
