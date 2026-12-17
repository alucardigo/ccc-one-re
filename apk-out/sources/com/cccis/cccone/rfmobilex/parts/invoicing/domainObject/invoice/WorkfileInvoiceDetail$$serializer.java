package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor$$serializer;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import sdk.pendo.io.events.ConditionData;

/* JADX INFO: compiled from: WorkfileInvoiceDetail.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class WorkfileInvoiceDetail$$serializer implements GeneratedSerializer<WorkfileInvoiceDetail> {
    public static final WorkfileInvoiceDetail$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        WorkfileInvoiceDetail$$serializer workfileInvoiceDetail$$serializer = new WorkfileInvoiceDetail$$serializer();
        INSTANCE = workfileInvoiceDetail$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail", workfileInvoiceDetail$$serializer, 18);
        pluginGeneratedSerialDescriptor.addElement("invoiceID", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderID", false);
        pluginGeneratedSerialDescriptor.addElement("vendor", false);
        pluginGeneratedSerialDescriptor.addElement("vendorDiscountPercent", false);
        pluginGeneratedSerialDescriptor.addElement(NotificationCompat.CATEGORY_STATUS, false);
        pluginGeneratedSerialDescriptor.addElement("paymentType", false);
        pluginGeneratedSerialDescriptor.addElement("paymentCheckNumber", true);
        pluginGeneratedSerialDescriptor.addElement(ConditionData.NUMBER_VALUE, false);
        pluginGeneratedSerialDescriptor.addElement("isPostedToAccounting", false);
        pluginGeneratedSerialDescriptor.addElement("totalAmount", false);
        pluginGeneratedSerialDescriptor.addElement("freightAmount", false);
        pluginGeneratedSerialDescriptor.addElement("taxAmount", false);
        pluginGeneratedSerialDescriptor.addElement("createdDateTime", false);
        pluginGeneratedSerialDescriptor.addElement("receivedDate", false);
        pluginGeneratedSerialDescriptor.addElement("procurementStatus", true);
        pluginGeneratedSerialDescriptor.addElement("procurementID", true);
        pluginGeneratedSerialDescriptor.addElement("attachments", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceItems", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private WorkfileInvoiceDetail$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = WorkfileInvoiceDetail.$childSerializers;
        return new KSerializer[]{LongSerializer.INSTANCE, LongSerializer.INSTANCE, Vendor$$serializer.INSTANCE, DoubleSerializer.INSTANCE, lazyArr[4].getValue(), lazyArr[5].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[12].getValue()), lazyArr[13].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[16].getValue()), lazyArr[17].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final WorkfileInvoiceDetail deserialize(Decoder decoder) {
        String str;
        InvoicePaymentType invoicePaymentType;
        LocalDateTime localDateTime;
        int i;
        LocalDateTime localDateTime2;
        String str2;
        double d;
        boolean z;
        double d2;
        double d3;
        double dDecodeDoubleElement;
        String str3;
        Long l;
        List list;
        List list2;
        long j;
        long j2;
        InvoiceStatus invoiceStatus;
        Vendor vendor;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = WorkfileInvoiceDetail.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            long jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 1);
            Vendor vendor2 = (Vendor) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, Vendor$$serializer.INSTANCE, null);
            double dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 3);
            InvoiceStatus invoiceStatus2 = (InvoiceStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            InvoicePaymentType invoicePaymentType2 = (InvoicePaymentType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            String str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
            double dDecodeDoubleElement3 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 9);
            double dDecodeDoubleElement4 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 10);
            dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 11);
            LocalDateTime localDateTime3 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            LocalDateTime localDateTime4 = (LocalDateTime) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), null);
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, null);
            l = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, LongSerializer.INSTANCE, null);
            list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, (DeserializationStrategy) lazyArr[16].getValue(), null);
            vendor = vendor2;
            invoiceStatus = invoiceStatus2;
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 17, (DeserializationStrategy) lazyArr[17].getValue(), null);
            localDateTime2 = localDateTime3;
            invoicePaymentType = invoicePaymentType2;
            localDateTime = localDateTime4;
            str3 = str6;
            d3 = dDecodeDoubleElement2;
            d = dDecodeDoubleElement4;
            str = str5;
            str2 = str4;
            i = 262143;
            j = jDecodeLongElement2;
            z = zDecodeBooleanElement;
            j2 = jDecodeLongElement;
            d2 = dDecodeDoubleElement3;
        } else {
            int i2 = 17;
            InvoiceStatus invoiceStatus3 = null;
            int i3 = 0;
            boolean zDecodeBooleanElement2 = false;
            int i4 = 5;
            String str7 = null;
            InvoicePaymentType invoicePaymentType3 = null;
            String str8 = null;
            Vendor vendor3 = null;
            List list3 = null;
            Long l2 = null;
            LocalDateTime localDateTime5 = null;
            List list4 = null;
            boolean z2 = true;
            long jDecodeLongElement3 = 0;
            long jDecodeLongElement4 = 0;
            double dDecodeDoubleElement5 = 0.0d;
            double dDecodeDoubleElement6 = 0.0d;
            double dDecodeDoubleElement7 = 0.0d;
            double dDecodeDoubleElement8 = 0.0d;
            int i5 = 4;
            LocalDateTime localDateTime6 = null;
            String str9 = null;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        i2 = 17;
                        i5 = 4;
                        i4 = 5;
                        break;
                    case 0:
                        jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i3 |= 1;
                        list3 = list3;
                        i2 = 17;
                        i5 = 4;
                        i4 = 5;
                        break;
                    case 1:
                        jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 1);
                        i3 |= 2;
                        list3 = list3;
                        i2 = 17;
                        i5 = 4;
                        i4 = 5;
                        break;
                    case 2:
                        vendor3 = (Vendor) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, Vendor$$serializer.INSTANCE, vendor3);
                        i3 |= 4;
                        list3 = list3;
                        i2 = 17;
                        i5 = 4;
                        i4 = 5;
                        break;
                    case 3:
                        dDecodeDoubleElement7 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 3);
                        i3 |= 8;
                        list3 = list3;
                        i2 = 17;
                        i4 = 5;
                        break;
                    case 4:
                        invoiceStatus3 = (InvoiceStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), invoiceStatus3);
                        i3 |= 16;
                        list3 = list3;
                        i2 = 17;
                        i4 = 5;
                        break;
                    case 5:
                        invoicePaymentType3 = (InvoicePaymentType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), invoicePaymentType3);
                        i3 |= 32;
                        list3 = list3;
                        i2 = 17;
                        break;
                    case 6:
                        str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str9);
                        i3 |= 64;
                        list3 = list3;
                        i2 = 17;
                        break;
                    case 7:
                        str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str7);
                        i3 |= 128;
                        list3 = list3;
                        i2 = 17;
                        break;
                    case 8:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
                        i3 |= 256;
                        list3 = list3;
                        i2 = 17;
                        break;
                    case 9:
                        dDecodeDoubleElement6 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 9);
                        i3 |= 512;
                        list3 = list3;
                        i2 = 17;
                        break;
                    case 10:
                        dDecodeDoubleElement5 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 10);
                        i3 |= 1024;
                        list3 = list3;
                        i2 = 17;
                        break;
                    case 11:
                        dDecodeDoubleElement8 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 11);
                        i3 |= 2048;
                        list3 = list3;
                        i2 = 17;
                        break;
                    case 12:
                        localDateTime5 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), localDateTime5);
                        i3 |= 4096;
                        list3 = list3;
                        i2 = 17;
                        break;
                    case 13:
                        localDateTime6 = (LocalDateTime) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), localDateTime6);
                        i3 |= 8192;
                        list3 = list3;
                        i2 = 17;
                        break;
                    case 14:
                        str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, str8);
                        i3 |= 16384;
                        list3 = list3;
                        i2 = 17;
                        break;
                    case 15:
                        l2 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, LongSerializer.INSTANCE, l2);
                        i3 |= 32768;
                        list3 = list3;
                        i2 = 17;
                        break;
                    case 16:
                        list3 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, (DeserializationStrategy) lazyArr[16].getValue(), list3);
                        i3 |= 65536;
                        i2 = 17;
                        break;
                    case 17:
                        list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), list4);
                        i3 |= 131072;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            List list5 = list3;
            str = str7;
            invoicePaymentType = invoicePaymentType3;
            localDateTime = localDateTime6;
            i = i3;
            localDateTime2 = localDateTime5;
            str2 = str9;
            d = dDecodeDoubleElement5;
            z = zDecodeBooleanElement2;
            d2 = dDecodeDoubleElement6;
            d3 = dDecodeDoubleElement7;
            dDecodeDoubleElement = dDecodeDoubleElement8;
            str3 = str8;
            l = l2;
            list = list4;
            list2 = list5;
            j = jDecodeLongElement3;
            j2 = jDecodeLongElement4;
            invoiceStatus = invoiceStatus3;
            vendor = vendor3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new WorkfileInvoiceDetail(i, j2, j, vendor, d3, invoiceStatus, invoicePaymentType, str2, str, z, d2, d, dDecodeDoubleElement, localDateTime2, localDateTime, str3, l, list2, list, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, WorkfileInvoiceDetail value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        WorkfileInvoiceDetail.write$Self$parts(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
