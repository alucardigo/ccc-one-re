package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: PartsServiceErrorResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFaultResponse;", "", "fault", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFault;", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFault;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFault;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFault", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFault;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "Companion", "$serializer", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PartsServiceFaultResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final PartsServiceFault fault;

    public static /* synthetic */ PartsServiceFaultResponse copy$default(PartsServiceFaultResponse partsServiceFaultResponse, PartsServiceFault partsServiceFault, int i, Object obj) {
        if ((i & 1) != 0) {
            partsServiceFault = partsServiceFaultResponse.fault;
        }
        return partsServiceFaultResponse.copy(partsServiceFault);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PartsServiceFault getFault() {
        return this.fault;
    }

    public final PartsServiceFaultResponse copy(PartsServiceFault fault) {
        Intrinsics.checkNotNullParameter(fault, "fault");
        return new PartsServiceFaultResponse(fault);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PartsServiceFaultResponse) && Intrinsics.areEqual(this.fault, ((PartsServiceFaultResponse) other).fault);
    }

    public int hashCode() {
        return this.fault.hashCode();
    }

    public String toString() {
        return "PartsServiceFaultResponse(fault=" + this.fault + ")";
    }

    public /* synthetic */ PartsServiceFaultResponse(int i, PartsServiceFault partsServiceFault, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, PartsServiceFaultResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.fault = partsServiceFault;
    }

    public PartsServiceFaultResponse(PartsServiceFault fault) {
        Intrinsics.checkNotNullParameter(fault, "fault");
        this.fault = fault;
    }

    public final PartsServiceFault getFault() {
        return this.fault;
    }

    /* JADX INFO: compiled from: PartsServiceErrorResponse.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFaultResponse$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFaultResponse;", "value", "", "serializer", "Lkotlinx/serialization/KSerializer;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PartsServiceFaultResponse> serializer() {
            return PartsServiceFaultResponse$$serializer.INSTANCE;
        }

        public final PartsServiceFaultResponse fromJson(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Json jsonJson$default = JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.PartsServiceFaultResponse$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PartsServiceFaultResponse.Companion.fromJson$lambda$0((JsonBuilder) obj);
                }
            }, 1, null);
            try {
                jsonJson$default.getSerializersModule();
                return (PartsServiceFaultResponse) jsonJson$default.decodeFromString(BuiltinSerializersKt.getNullable(PartsServiceFaultResponse.INSTANCE.serializer()), value);
            } catch (Exception unused) {
                return null;
            }
        }

        static final Unit fromJson$lambda$0(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setLenient(true);
            return Unit.INSTANCE;
        }
    }
}
