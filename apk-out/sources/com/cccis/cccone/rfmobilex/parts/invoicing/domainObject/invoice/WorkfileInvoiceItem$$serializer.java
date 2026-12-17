package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.account.Account$$serializer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkfileInvoiceItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceItem.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceItem;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class WorkfileInvoiceItem$$serializer implements GeneratedSerializer<WorkfileInvoiceItem> {
    public static final WorkfileInvoiceItem$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        WorkfileInvoiceItem$$serializer workfileInvoiceItem$$serializer = new WorkfileInvoiceItem$$serializer();
        INSTANCE = workfileInvoiceItem$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceItem", workfileInvoiceItem$$serializer, 18);
        pluginGeneratedSerialDescriptor.addElement("invoiceItemID", false);
        pluginGeneratedSerialDescriptor.addElement("invoiceID", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderItemID", false);
        pluginGeneratedSerialDescriptor.addElement("purchaseOrderItemID", false);
        pluginGeneratedSerialDescriptor.addElement("poItemIDLinkedToRo", false);
        pluginGeneratedSerialDescriptor.addElement("account", false);
        pluginGeneratedSerialDescriptor.addElement("partNumber", false);
        pluginGeneratedSerialDescriptor.addElement("partDescription", false);
        pluginGeneratedSerialDescriptor.addElement("receiveQuantity", false);
        pluginGeneratedSerialDescriptor.addElement("unitListPrice", false);
        pluginGeneratedSerialDescriptor.addElement("unitCost", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderListAmount", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderSaleAmount", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderItemDescription", false);
        pluginGeneratedSerialDescriptor.addElement("vendorDiscountPercent", false);
        pluginGeneratedSerialDescriptor.addElement("clientItemCorrellationGuid", false);
        pluginGeneratedSerialDescriptor.addElement("lineNumber", false);
        pluginGeneratedSerialDescriptor.addElement("extendedCost", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private WorkfileInvoiceItem$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{LongSerializer.INSTANCE, LongSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), Account$$serializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), IntSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), DoubleSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), DoubleSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final WorkfileInvoiceItem deserialize(Decoder decoder) {
        String str;
        Long l;
        Long l2;
        Long l3;
        Double d;
        Double d2;
        Account account;
        String str2;
        double d3;
        double d4;
        double d5;
        double dDecodeDoubleElement;
        int i;
        Integer num;
        String str3;
        int i2;
        long j;
        String str4;
        long j2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            long jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 1);
            Long l4 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, null);
            Long l5 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LongSerializer.INSTANCE, null);
            Long l6 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, null);
            Account account2 = (Account) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, Account$$serializer.INSTANCE, null);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 8);
            double dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 9);
            double dDecodeDoubleElement3 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 10);
            Double d6 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, DoubleSerializer.INSTANCE, null);
            Double d7 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, DoubleSerializer.INSTANCE, null);
            String str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, null);
            double dDecodeDoubleElement4 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 14);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 15);
            i2 = iDecodeIntElement;
            l3 = l4;
            d5 = dDecodeDoubleElement2;
            num = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, IntSerializer.INSTANCE, null);
            str2 = strDecodeStringElement;
            d4 = dDecodeDoubleElement4;
            d = d7;
            str = str7;
            dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 17);
            l2 = l5;
            d2 = d6;
            d3 = dDecodeDoubleElement3;
            account = account2;
            l = l6;
            j2 = jDecodeLongElement2;
            i = 262143;
            str3 = str6;
            str4 = str5;
            j = jDecodeLongElement;
        } else {
            int i3 = 17;
            boolean z = true;
            String str8 = null;
            Long l7 = null;
            Long l8 = null;
            Integer num2 = null;
            Double d8 = null;
            Double d9 = null;
            String str9 = null;
            Account account3 = null;
            String str10 = null;
            String strDecodeStringElement2 = null;
            long jDecodeLongElement3 = 0;
            double dDecodeDoubleElement5 = 0.0d;
            double dDecodeDoubleElement6 = 0.0d;
            double dDecodeDoubleElement7 = 0.0d;
            double dDecodeDoubleElement8 = 0.0d;
            int i4 = 0;
            int iDecodeIntElement2 = 0;
            Long l9 = null;
            long jDecodeLongElement4 = 0;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i3 = 17;
                        break;
                    case 0:
                        jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i4 |= 1;
                        i3 = 17;
                        break;
                    case 1:
                        jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 1);
                        i4 |= 2;
                        i3 = 17;
                        break;
                    case 2:
                        l9 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, l9);
                        i4 |= 4;
                        i3 = 17;
                        break;
                    case 3:
                        l8 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LongSerializer.INSTANCE, l8);
                        i4 |= 8;
                        i3 = 17;
                        break;
                    case 4:
                        l7 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, l7);
                        i4 |= 16;
                        i3 = 17;
                        break;
                    case 5:
                        account3 = (Account) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, Account$$serializer.INSTANCE, account3);
                        i4 |= 32;
                        i3 = 17;
                        break;
                    case 6:
                        str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str10);
                        i4 |= 64;
                        i3 = 17;
                        break;
                    case 7:
                        str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str9);
                        i4 |= 128;
                        i3 = 17;
                        break;
                    case 8:
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 8);
                        i4 |= 256;
                        i3 = 17;
                        break;
                    case 9:
                        dDecodeDoubleElement7 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 9);
                        i4 |= 512;
                        i3 = 17;
                        break;
                    case 10:
                        dDecodeDoubleElement5 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 10);
                        i4 |= 1024;
                        i3 = 17;
                        break;
                    case 11:
                        d9 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, DoubleSerializer.INSTANCE, d9);
                        i4 |= 2048;
                        i3 = 17;
                        break;
                    case 12:
                        d8 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, DoubleSerializer.INSTANCE, d8);
                        i4 |= 4096;
                        i3 = 17;
                        break;
                    case 13:
                        str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, str8);
                        i4 |= 8192;
                        i3 = 17;
                        break;
                    case 14:
                        dDecodeDoubleElement6 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 14);
                        i4 |= 16384;
                        i3 = 17;
                        break;
                    case 15:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 15);
                        i4 |= 32768;
                        i3 = 17;
                        break;
                    case 16:
                        num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, IntSerializer.INSTANCE, num2);
                        i4 |= 65536;
                        i3 = 17;
                        break;
                    case 17:
                        dDecodeDoubleElement8 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, i3);
                        i4 |= 131072;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            str = str8;
            l = l7;
            l2 = l8;
            l3 = l9;
            d = d8;
            d2 = d9;
            account = account3;
            str2 = strDecodeStringElement2;
            d3 = dDecodeDoubleElement5;
            d4 = dDecodeDoubleElement6;
            d5 = dDecodeDoubleElement7;
            dDecodeDoubleElement = dDecodeDoubleElement8;
            i = i4;
            num = num2;
            long j3 = jDecodeLongElement4;
            str3 = str9;
            i2 = iDecodeIntElement2;
            j = jDecodeLongElement3;
            str4 = str10;
            j2 = j3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new WorkfileInvoiceItem(i, j, j2, l3, l2, l, account, str4, str3, i2, d5, d3, d2, d, str, d4, str2, num, dDecodeDoubleElement, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, WorkfileInvoiceItem value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        WorkfileInvoiceItem.write$Self$parts(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
