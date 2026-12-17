package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan;

import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail$$serializer;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: UpsertInvoiceScanResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/UpsertInvoiceScanResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/UpsertInvoiceScanResponse;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class UpsertInvoiceScanResponse$$serializer implements GeneratedSerializer<UpsertInvoiceScanResponse> {
    public static final UpsertInvoiceScanResponse$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        UpsertInvoiceScanResponse$$serializer upsertInvoiceScanResponse$$serializer = new UpsertInvoiceScanResponse$$serializer();
        INSTANCE = upsertInvoiceScanResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.UpsertInvoiceScanResponse", upsertInvoiceScanResponse$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement("invoiceScanChangeResultCode", false);
        pluginGeneratedSerialDescriptor.addElement("invoiceExtractID", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceScan", true);
        pluginGeneratedSerialDescriptor.addElement("invoice", true);
        pluginGeneratedSerialDescriptor.addElement("repairOrderParts", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private UpsertInvoiceScanResponse$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = UpsertInvoiceScanResponse.$childSerializers;
        return new KSerializer[]{lazyArr[0].getValue(), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(InvoiceScan$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(WorkfileInvoiceDetail$$serializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue())};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final UpsertInvoiceScanResponse deserialize(Decoder decoder) {
        int i;
        InvoiceScanChangeResultCode invoiceScanChangeResultCode;
        Long l;
        InvoiceScan invoiceScan;
        WorkfileInvoiceDetail workfileInvoiceDetail;
        List list;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = UpsertInvoiceScanResponse.$childSerializers;
        int i2 = 0;
        InvoiceScanChangeResultCode invoiceScanChangeResultCode2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            InvoiceScanChangeResultCode invoiceScanChangeResultCode3 = (InvoiceScanChangeResultCode) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            Long l2 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, null);
            InvoiceScan invoiceScan2 = (InvoiceScan) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, InvoiceScan$$serializer.INSTANCE, null);
            WorkfileInvoiceDetail workfileInvoiceDetail2 = (WorkfileInvoiceDetail) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, WorkfileInvoiceDetail$$serializer.INSTANCE, null);
            list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            invoiceScanChangeResultCode = invoiceScanChangeResultCode3;
            workfileInvoiceDetail = workfileInvoiceDetail2;
            invoiceScan = invoiceScan2;
            i = 31;
            l = l2;
        } else {
            int i3 = 1;
            int i4 = 0;
            Long l3 = null;
            InvoiceScan invoiceScan3 = null;
            WorkfileInvoiceDetail workfileInvoiceDetail3 = null;
            List list2 = null;
            while (i3 != 0) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                int i5 = i2;
                if (iDecodeElementIndex == -1) {
                    i2 = i5;
                    i3 = i2;
                } else if (iDecodeElementIndex != 0) {
                    if (iDecodeElementIndex == 1) {
                        l3 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, l3);
                        i4 |= 2;
                    } else if (iDecodeElementIndex == 2) {
                        invoiceScan3 = (InvoiceScan) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, InvoiceScan$$serializer.INSTANCE, invoiceScan3);
                        i4 |= 4;
                    } else if (iDecodeElementIndex == 3) {
                        workfileInvoiceDetail3 = (WorkfileInvoiceDetail) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, WorkfileInvoiceDetail$$serializer.INSTANCE, workfileInvoiceDetail3);
                        i4 |= 8;
                    } else {
                        if (iDecodeElementIndex != 4) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), list2);
                        i4 |= 16;
                    }
                    i2 = i5;
                } else {
                    invoiceScanChangeResultCode2 = (InvoiceScanChangeResultCode) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), invoiceScanChangeResultCode2);
                    i4 |= 1;
                    i2 = i5;
                }
            }
            i = i4;
            invoiceScanChangeResultCode = invoiceScanChangeResultCode2;
            l = l3;
            invoiceScan = invoiceScan3;
            workfileInvoiceDetail = workfileInvoiceDetail3;
            list = list2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new UpsertInvoiceScanResponse(i, invoiceScanChangeResultCode, l, invoiceScan, workfileInvoiceDetail, list, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, UpsertInvoiceScanResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        UpsertInvoiceScanResponse.write$Self$parts(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
