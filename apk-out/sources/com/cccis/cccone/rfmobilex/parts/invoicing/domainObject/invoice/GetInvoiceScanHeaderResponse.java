package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice;

import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: GetInvoiceScanHeaderResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\fJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceScanHeaderResponse;", "", "invoiceScanHeaders", "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceScanHeader;", "totalCount", "", "<init>", "(Ljava/util/List;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceScanHeaders", "()Ljava/util/List;", "getTotalCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetInvoiceScanHeaderResponse {
    private final List<InvoiceScanHeader> invoiceScanHeaders;
    private final int totalCount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.GetInvoiceScanHeaderResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GetInvoiceScanHeaderResponse._childSerializers$_anonymous_();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(InvoiceScanHeader$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetInvoiceScanHeaderResponse copy$default(GetInvoiceScanHeaderResponse getInvoiceScanHeaderResponse, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = getInvoiceScanHeaderResponse.invoiceScanHeaders;
        }
        if ((i2 & 2) != 0) {
            i = getInvoiceScanHeaderResponse.totalCount;
        }
        return getInvoiceScanHeaderResponse.copy(list, i);
    }

    public final List<InvoiceScanHeader> component1() {
        return this.invoiceScanHeaders;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    public final GetInvoiceScanHeaderResponse copy(List<InvoiceScanHeader> invoiceScanHeaders, int totalCount) {
        Intrinsics.checkNotNullParameter(invoiceScanHeaders, "invoiceScanHeaders");
        return new GetInvoiceScanHeaderResponse(invoiceScanHeaders, totalCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetInvoiceScanHeaderResponse)) {
            return false;
        }
        GetInvoiceScanHeaderResponse getInvoiceScanHeaderResponse = (GetInvoiceScanHeaderResponse) other;
        return Intrinsics.areEqual(this.invoiceScanHeaders, getInvoiceScanHeaderResponse.invoiceScanHeaders) && this.totalCount == getInvoiceScanHeaderResponse.totalCount;
    }

    public int hashCode() {
        return (this.invoiceScanHeaders.hashCode() * 31) + Integer.hashCode(this.totalCount);
    }

    public String toString() {
        return "GetInvoiceScanHeaderResponse(invoiceScanHeaders=" + this.invoiceScanHeaders + ", totalCount=" + this.totalCount + ")";
    }

    /* JADX INFO: compiled from: GetInvoiceScanHeaderResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceScanHeaderResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceScanHeaderResponse;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GetInvoiceScanHeaderResponse> serializer() {
            return GetInvoiceScanHeaderResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetInvoiceScanHeaderResponse(int i, List list, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, GetInvoiceScanHeaderResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.invoiceScanHeaders = list;
        this.totalCount = i2;
    }

    public GetInvoiceScanHeaderResponse(List<InvoiceScanHeader> invoiceScanHeaders, int i) {
        Intrinsics.checkNotNullParameter(invoiceScanHeaders, "invoiceScanHeaders");
        this.invoiceScanHeaders = invoiceScanHeaders;
        this.totalCount = i;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(GetInvoiceScanHeaderResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.invoiceScanHeaders);
        output.encodeIntElement(serialDesc, 1, self.totalCount);
    }

    public final List<InvoiceScanHeader> getInvoiceScanHeaders() {
        return this.invoiceScanHeaders;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }
}
