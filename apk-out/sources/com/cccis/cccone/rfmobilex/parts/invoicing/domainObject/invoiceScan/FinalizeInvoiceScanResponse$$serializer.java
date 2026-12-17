package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan;

import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail$$serializer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: FinalizeInvoiceScanResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/FinalizeInvoiceScanResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/FinalizeInvoiceScanResponse;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class FinalizeInvoiceScanResponse$$serializer implements GeneratedSerializer<FinalizeInvoiceScanResponse> {
    public static final FinalizeInvoiceScanResponse$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        FinalizeInvoiceScanResponse$$serializer finalizeInvoiceScanResponse$$serializer = new FinalizeInvoiceScanResponse$$serializer();
        INSTANCE = finalizeInvoiceScanResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.FinalizeInvoiceScanResponse", finalizeInvoiceScanResponse$$serializer, 3);
        pluginGeneratedSerialDescriptor.addElement("invoiceExtractID", false);
        pluginGeneratedSerialDescriptor.addElement("invoice", false);
        pluginGeneratedSerialDescriptor.addElement("invoiceScanMatchResult", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private FinalizeInvoiceScanResponse$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{LongSerializer.INSTANCE, WorkfileInvoiceDetail$$serializer.INSTANCE, InvoiceScanMatchResult$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final FinalizeInvoiceScanResponse deserialize(Decoder decoder) {
        int i;
        WorkfileInvoiceDetail workfileInvoiceDetail;
        InvoiceScanMatchResult invoiceScanMatchResult;
        long j;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        WorkfileInvoiceDetail workfileInvoiceDetail2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            workfileInvoiceDetail = (WorkfileInvoiceDetail) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, WorkfileInvoiceDetail$$serializer.INSTANCE, null);
            invoiceScanMatchResult = (InvoiceScanMatchResult) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, InvoiceScanMatchResult$$serializer.INSTANCE, null);
            i = 7;
            j = jDecodeLongElement;
        } else {
            boolean z = true;
            int i2 = 0;
            long jDecodeLongElement2 = 0;
            InvoiceScanMatchResult invoiceScanMatchResult2 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    workfileInvoiceDetail2 = (WorkfileInvoiceDetail) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, WorkfileInvoiceDetail$$serializer.INSTANCE, workfileInvoiceDetail2);
                    i2 |= 2;
                } else {
                    if (iDecodeElementIndex != 2) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    invoiceScanMatchResult2 = (InvoiceScanMatchResult) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, InvoiceScanMatchResult$$serializer.INSTANCE, invoiceScanMatchResult2);
                    i2 |= 4;
                }
            }
            i = i2;
            workfileInvoiceDetail = workfileInvoiceDetail2;
            invoiceScanMatchResult = invoiceScanMatchResult2;
            j = jDecodeLongElement2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new FinalizeInvoiceScanResponse(i, j, workfileInvoiceDetail, invoiceScanMatchResult, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, FinalizeInvoiceScanResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        FinalizeInvoiceScanResponse.write$Self$parts(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
