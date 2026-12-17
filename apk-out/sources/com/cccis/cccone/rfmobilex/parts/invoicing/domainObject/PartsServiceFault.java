package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject;

import com.google.android.gms.analytics.ecommerce.ProductAction;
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

/* JADX INFO: compiled from: PartsServiceErrorResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFault;", "", "faultstring", "", ProductAction.ACTION_DETAIL, "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFaultDetail;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFaultDetail;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFaultDetail;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFaultstring", "()Ljava/lang/String;", "getDetail", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFaultDetail;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PartsServiceFault {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final PartsServiceFaultDetail detail;
    private final String faultstring;

    public static /* synthetic */ PartsServiceFault copy$default(PartsServiceFault partsServiceFault, String str, PartsServiceFaultDetail partsServiceFaultDetail, int i, Object obj) {
        if ((i & 1) != 0) {
            str = partsServiceFault.faultstring;
        }
        if ((i & 2) != 0) {
            partsServiceFaultDetail = partsServiceFault.detail;
        }
        return partsServiceFault.copy(str, partsServiceFaultDetail);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFaultstring() {
        return this.faultstring;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PartsServiceFaultDetail getDetail() {
        return this.detail;
    }

    public final PartsServiceFault copy(String faultstring, PartsServiceFaultDetail detail) {
        Intrinsics.checkNotNullParameter(faultstring, "faultstring");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new PartsServiceFault(faultstring, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartsServiceFault)) {
            return false;
        }
        PartsServiceFault partsServiceFault = (PartsServiceFault) other;
        return Intrinsics.areEqual(this.faultstring, partsServiceFault.faultstring) && Intrinsics.areEqual(this.detail, partsServiceFault.detail);
    }

    public int hashCode() {
        return (this.faultstring.hashCode() * 31) + this.detail.hashCode();
    }

    public String toString() {
        return "PartsServiceFault(faultstring=" + this.faultstring + ", detail=" + this.detail + ")";
    }

    /* JADX INFO: compiled from: PartsServiceErrorResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFault$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceFault;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PartsServiceFault> serializer() {
            return PartsServiceFault$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PartsServiceFault(int i, String str, PartsServiceFaultDetail partsServiceFaultDetail, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, PartsServiceFault$$serializer.INSTANCE.getDescriptor());
        }
        this.faultstring = str;
        this.detail = partsServiceFaultDetail;
    }

    public PartsServiceFault(String faultstring, PartsServiceFaultDetail detail) {
        Intrinsics.checkNotNullParameter(faultstring, "faultstring");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.faultstring = faultstring;
        this.detail = detail;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(PartsServiceFault self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.faultstring);
        output.encodeSerializableElement(serialDesc, 1, PartsServiceFaultDetail$$serializer.INSTANCE, self.detail);
    }

    public final String getFaultstring() {
        return this.faultstring;
    }

    public final PartsServiceFaultDetail getDetail() {
        return this.detail;
    }
}
