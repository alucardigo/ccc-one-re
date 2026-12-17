package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.account.Account$$serializer;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InvoiceScanItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItem.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItem;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class InvoiceScanItem$$serializer implements GeneratedSerializer<InvoiceScanItem> {
    public static final InvoiceScanItem$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        InvoiceScanItem$$serializer invoiceScanItem$$serializer = new InvoiceScanItem$$serializer();
        INSTANCE = invoiceScanItem$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItem", invoiceScanItem$$serializer, 18);
        pluginGeneratedSerialDescriptor.addElement("invoiceScanItemID", false);
        pluginGeneratedSerialDescriptor.addElement("invoiceScanID", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderItemID", false);
        pluginGeneratedSerialDescriptor.addElement("purchaseOrderItemID", false);
        pluginGeneratedSerialDescriptor.addElement("partNumber", false);
        pluginGeneratedSerialDescriptor.addElement("partDescription", false);
        pluginGeneratedSerialDescriptor.addElement("partType", false);
        pluginGeneratedSerialDescriptor.addElement("receiveQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("unitListPrice", false);
        pluginGeneratedSerialDescriptor.addElement("unitCost", false);
        pluginGeneratedSerialDescriptor.addElement("vendorDiscountPercent", false);
        pluginGeneratedSerialDescriptor.addElement("extendedCost", false);
        pluginGeneratedSerialDescriptor.addElement("discountPercent", false);
        pluginGeneratedSerialDescriptor.addElement("account", false);
        pluginGeneratedSerialDescriptor.addElement("lineNumber", false);
        pluginGeneratedSerialDescriptor.addElement("isReceived", false);
        pluginGeneratedSerialDescriptor.addElement("flagReasonID", false);
        pluginGeneratedSerialDescriptor.addElement("invoiceScanItemStatus", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private InvoiceScanItem$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = InvoiceScanItem.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), ShortSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, Account$$serializer.INSTANCE, BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[16].getValue()), lazyArr[17].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final InvoiceScanItem deserialize(Decoder decoder) {
        Long l;
        Long l2;
        Long l3;
        int i;
        Long l4;
        String str;
        String str2;
        double d;
        short s;
        double d2;
        double d3;
        double d4;
        Account account;
        Integer num;
        String str3;
        boolean z;
        double d5;
        InvoiceScanItemStatus invoiceScanItemStatus;
        InvoiceScanFlagReason invoiceScanFlagReason;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = InvoiceScanItem.$childSerializers;
        int i2 = 10;
        int i3 = 9;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            Long l5 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, LongSerializer.INSTANCE, null);
            Long l6 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, null);
            Long l7 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, null);
            Long l8 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LongSerializer.INSTANCE, null);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 4);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 5);
            String str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            short sDecodeShortElement = compositeDecoderBeginStructure.decodeShortElement(serialDescriptor, 7);
            double dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
            double dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 9);
            double dDecodeDoubleElement3 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 10);
            double dDecodeDoubleElement4 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 11);
            double dDecodeDoubleElement5 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 12);
            Account account2 = (Account) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, Account$$serializer.INSTANCE, null);
            Integer num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, IntSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
            num = num2;
            invoiceScanFlagReason = (InvoiceScanFlagReason) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, (DeserializationStrategy) lazyArr[16].getValue(), null);
            invoiceScanItemStatus = (InvoiceScanItemStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 17, (DeserializationStrategy) lazyArr[17].getValue(), null);
            i = 262143;
            z = zDecodeBooleanElement;
            d = dDecodeDoubleElement3;
            d2 = dDecodeDoubleElement;
            d3 = dDecodeDoubleElement5;
            d5 = dDecodeDoubleElement2;
            account = account2;
            d4 = dDecodeDoubleElement4;
            str = strDecodeStringElement;
            l = l7;
            s = sDecodeShortElement;
            str3 = str4;
            str2 = strDecodeStringElement2;
            l3 = l8;
            l2 = l6;
            l4 = l5;
        } else {
            int i4 = 17;
            boolean z2 = true;
            boolean zDecodeBooleanElement2 = false;
            short sDecodeShortElement2 = 0;
            Long l9 = null;
            Account account3 = null;
            Long l10 = null;
            Long l11 = null;
            InvoiceScanItemStatus invoiceScanItemStatus2 = null;
            InvoiceScanFlagReason invoiceScanFlagReason2 = null;
            Integer num3 = null;
            String str5 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            double dDecodeDoubleElement6 = 0.0d;
            double dDecodeDoubleElement7 = 0.0d;
            double dDecodeDoubleElement8 = 0.0d;
            double dDecodeDoubleElement9 = 0.0d;
            double dDecodeDoubleElement10 = 0.0d;
            int i5 = 0;
            Long l12 = null;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 0:
                        l11 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, LongSerializer.INSTANCE, l11);
                        i5 |= 1;
                        i4 = 17;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 1:
                        l12 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, l12);
                        i5 |= 2;
                        i4 = 17;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 2:
                        l9 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, l9);
                        i5 |= 4;
                        i4 = 17;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 3:
                        l10 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LongSerializer.INSTANCE, l10);
                        i5 |= 8;
                        i4 = 17;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 4:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 4);
                        i5 |= 16;
                        i4 = 17;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 5:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 5);
                        i5 |= 32;
                        i4 = 17;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 6:
                        str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str5);
                        i5 |= 64;
                        i4 = 17;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 7:
                        sDecodeShortElement2 = compositeDecoderBeginStructure.decodeShortElement(serialDescriptor, 7);
                        i5 |= 128;
                        i4 = 17;
                        i3 = 9;
                        break;
                    case 8:
                        dDecodeDoubleElement7 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
                        i5 |= 256;
                        i4 = 17;
                        i3 = 9;
                        break;
                    case 9:
                        int i6 = i3;
                        dDecodeDoubleElement9 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, i6);
                        i5 |= 512;
                        i3 = i6;
                        i4 = 17;
                        break;
                    case 10:
                        dDecodeDoubleElement6 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, i2);
                        i5 |= 1024;
                        i4 = 17;
                        i3 = 9;
                        break;
                    case 11:
                        dDecodeDoubleElement10 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 11);
                        i5 |= 2048;
                        i4 = 17;
                        i3 = 9;
                        break;
                    case 12:
                        dDecodeDoubleElement8 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 12);
                        i5 |= 4096;
                        i4 = 17;
                        i3 = 9;
                        break;
                    case 13:
                        account3 = (Account) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, Account$$serializer.INSTANCE, account3);
                        i5 |= 8192;
                        i4 = 17;
                        i3 = 9;
                        break;
                    case 14:
                        num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, IntSerializer.INSTANCE, num3);
                        i5 |= 16384;
                        i4 = 17;
                        i3 = 9;
                        break;
                    case 15:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
                        i5 |= 32768;
                        i4 = 17;
                        break;
                    case 16:
                        invoiceScanFlagReason2 = (InvoiceScanFlagReason) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, (DeserializationStrategy) lazyArr[16].getValue(), invoiceScanFlagReason2);
                        i5 |= 65536;
                        i4 = 17;
                        break;
                    case 17:
                        invoiceScanItemStatus2 = (InvoiceScanItemStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), invoiceScanItemStatus2);
                        i5 |= 131072;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            l = l9;
            l2 = l12;
            l3 = l10;
            i = i5;
            l4 = l11;
            str = strDecodeStringElement3;
            str2 = strDecodeStringElement4;
            d = dDecodeDoubleElement6;
            s = sDecodeShortElement2;
            d2 = dDecodeDoubleElement7;
            d3 = dDecodeDoubleElement8;
            d4 = dDecodeDoubleElement10;
            account = account3;
            num = num3;
            str3 = str5;
            z = zDecodeBooleanElement2;
            d5 = dDecodeDoubleElement9;
            invoiceScanItemStatus = invoiceScanItemStatus2;
            invoiceScanFlagReason = invoiceScanFlagReason2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new InvoiceScanItem(i, l4, l2, l, l3, str, str2, str3, s, d2, d5, d, d4, d3, account, num, z, invoiceScanFlagReason, invoiceScanItemStatus, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, InvoiceScanItem value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        InvoiceScanItem.write$Self$parts(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
