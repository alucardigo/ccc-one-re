package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems;

import com.cccis.cccone.xrfmobile.core.currency.CurrencyFormatter;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: InvoiceItemsTotalModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B-\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ$\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0016HÖ\u0081\u0004J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006-"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsTotalModel;", "", "invoiceTotal", "", "variance", "<init>", "(DLjava/lang/Double;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IDLjava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceTotal", "()D", "getVariance", "()Ljava/lang/Double;", "Ljava/lang/Double;", "hasVariance", "", "getHasVariance", "()Z", "invoiceTotalFormatted", "", "getInvoiceTotalFormatted", "()Ljava/lang/String;", "varianceDisplay", "getVarianceDisplay", "component1", "component2", "copy", "(DLjava/lang/Double;)Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsTotalModel;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InvoiceItemsTotalModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final double invoiceTotal;
    private final Double variance;

    public static /* synthetic */ InvoiceItemsTotalModel copy$default(InvoiceItemsTotalModel invoiceItemsTotalModel, double d, Double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = invoiceItemsTotalModel.invoiceTotal;
        }
        if ((i & 2) != 0) {
            d2 = invoiceItemsTotalModel.variance;
        }
        return invoiceItemsTotalModel.copy(d, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getInvoiceTotal() {
        return this.invoiceTotal;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getVariance() {
        return this.variance;
    }

    public final InvoiceItemsTotalModel copy(double invoiceTotal, Double variance) {
        return new InvoiceItemsTotalModel(invoiceTotal, variance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceItemsTotalModel)) {
            return false;
        }
        InvoiceItemsTotalModel invoiceItemsTotalModel = (InvoiceItemsTotalModel) other;
        return Double.compare(this.invoiceTotal, invoiceItemsTotalModel.invoiceTotal) == 0 && Intrinsics.areEqual((Object) this.variance, (Object) invoiceItemsTotalModel.variance);
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.invoiceTotal) * 31;
        Double d = this.variance;
        return iHashCode + (d == null ? 0 : d.hashCode());
    }

    public String toString() {
        return "InvoiceItemsTotalModel(invoiceTotal=" + this.invoiceTotal + ", variance=" + this.variance + ")";
    }

    /* JADX INFO: compiled from: InvoiceItemsTotalModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsTotalModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsTotalModel;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InvoiceItemsTotalModel> serializer() {
            return InvoiceItemsTotalModel$$serializer.INSTANCE;
        }
    }

    public InvoiceItemsTotalModel(double d, Double d2) {
        this.invoiceTotal = d;
        this.variance = d2;
    }

    public /* synthetic */ InvoiceItemsTotalModel(int i, double d, Double d2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, InvoiceItemsTotalModel$$serializer.INSTANCE.getDescriptor());
        }
        this.invoiceTotal = d;
        this.variance = d2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(InvoiceItemsTotalModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeDoubleElement(serialDesc, 0, self.invoiceTotal);
        output.encodeNullableSerializableElement(serialDesc, 1, DoubleSerializer.INSTANCE, self.variance);
    }

    public final double getInvoiceTotal() {
        return this.invoiceTotal;
    }

    public final Double getVariance() {
        return this.variance;
    }

    public final boolean getHasVariance() {
        Double d = this.variance;
        return !((d != null ? d.doubleValue() : 0.0d) == 0.0d);
    }

    public final String getInvoiceTotalFormatted() {
        return new CurrencyFormatter().format(this.invoiceTotal);
    }

    public final String getVarianceDisplay() {
        Double d = this.variance;
        if (d == null || Intrinsics.areEqual(d, 0.0d)) {
            return null;
        }
        return new CurrencyFormatter().format(this.variance.doubleValue()) + " variance";
    }
}
