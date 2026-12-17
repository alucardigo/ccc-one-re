package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.core.app.NotificationCompat;
import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.account.Account$$serializer;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanFlagReason;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItemStatus;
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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InvoiceItemModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class InvoiceItemModel$$serializer implements GeneratedSerializer<InvoiceItemModel> {
    public static final InvoiceItemModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        InvoiceItemModel$$serializer invoiceItemModel$$serializer = new InvoiceItemModel$$serializer();
        INSTANCE = invoiceItemModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemModel", invoiceItemModel$$serializer, 27);
        pluginGeneratedSerialDescriptor.addElement("id", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceScanItemID", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceScanID", true);
        pluginGeneratedSerialDescriptor.addElement("repairOrderItemID", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceItemID", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceID", true);
        pluginGeneratedSerialDescriptor.addElement("account", true);
        pluginGeneratedSerialDescriptor.addElement("partNumber", true);
        pluginGeneratedSerialDescriptor.addElement("partType", true);
        pluginGeneratedSerialDescriptor.addElement("partDescription", true);
        pluginGeneratedSerialDescriptor.addElement("roPartDescription", true);
        pluginGeneratedSerialDescriptor.addElement("receiveQuantity", true);
        pluginGeneratedSerialDescriptor.addElement("unitListPrice", true);
        pluginGeneratedSerialDescriptor.addElement("unitCost", true);
        pluginGeneratedSerialDescriptor.addElement("extendedCost", true);
        pluginGeneratedSerialDescriptor.addElement("discountPercentage", true);
        pluginGeneratedSerialDescriptor.addElement("vendorDiscountPercent", true);
        pluginGeneratedSerialDescriptor.addElement("purchaseOrderItemID", true);
        pluginGeneratedSerialDescriptor.addElement("lineNumber", true);
        pluginGeneratedSerialDescriptor.addElement("marginCost", true);
        pluginGeneratedSerialDescriptor.addElement("isFlagged", true);
        pluginGeneratedSerialDescriptor.addElement("flagReason", true);
        pluginGeneratedSerialDescriptor.addElement(NotificationCompat.CATEGORY_STATUS, true);
        pluginGeneratedSerialDescriptor.addElement("hasWarning", true);
        pluginGeneratedSerialDescriptor.addElement("isReceived", true);
        pluginGeneratedSerialDescriptor.addElement("isOrphaned", true);
        pluginGeneratedSerialDescriptor.addElement("isLinkedToRO", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private InvoiceItemModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = InvoiceItemModel.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(Account$$serializer.INSTANCE), StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), StringSerializer.INSTANCE, ShortSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), DoubleSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[21].getValue()), lazyArr[22].getValue(), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final InvoiceItemModel deserialize(Decoder decoder) {
        boolean zDecodeBooleanElement;
        Long l;
        String str;
        String str2;
        Account account;
        Long l2;
        String str3;
        Long l3;
        String str4;
        String str5;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        boolean zDecodeBooleanElement2;
        Long l4;
        Long l5;
        Long l6;
        Integer num;
        boolean z;
        boolean z2;
        short s;
        boolean z3;
        int i;
        InvoiceScanItemStatus invoiceScanItemStatus;
        InvoiceScanFlagReason invoiceScanFlagReason;
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = InvoiceItemModel.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            Long l7 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, null);
            Long l8 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, null);
            Long l9 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LongSerializer.INSTANCE, null);
            Long l10 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, null);
            Long l11 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, LongSerializer.INSTANCE, null);
            Account account2 = (Account) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, Account$$serializer.INSTANCE, null);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 7);
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            String str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 10);
            short sDecodeShortElement = compositeDecoderBeginStructure.decodeShortElement(serialDescriptor, 11);
            double dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 12);
            double dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 13);
            double dDecodeDoubleElement3 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 14);
            double dDecodeDoubleElement4 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 15);
            double dDecodeDoubleElement5 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 16);
            Long l12 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, LongSerializer.INSTANCE, null);
            Integer num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, IntSerializer.INSTANCE, null);
            double dDecodeDoubleElement6 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 19);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 20);
            InvoiceScanFlagReason invoiceScanFlagReason2 = (InvoiceScanFlagReason) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 21, (DeserializationStrategy) lazyArr[21].getValue(), null);
            InvoiceScanItemStatus invoiceScanItemStatus2 = (InvoiceScanItemStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 22, (DeserializationStrategy) lazyArr[22].getValue(), null);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 23);
            boolean zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 24);
            boolean zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 25);
            l3 = l12;
            zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 26);
            z3 = zDecodeBooleanElement4;
            z = zDecodeBooleanElement5;
            zDecodeBooleanElement = zDecodeBooleanElement3;
            invoiceScanItemStatus = invoiceScanItemStatus2;
            invoiceScanFlagReason = invoiceScanFlagReason2;
            num = num2;
            z2 = zDecodeBooleanElement6;
            d6 = dDecodeDoubleElement6;
            str2 = str6;
            str4 = strDecodeStringElement2;
            s = sDecodeShortElement;
            str3 = strDecodeStringElement;
            d4 = dDecodeDoubleElement4;
            l5 = l9;
            l2 = l10;
            d3 = dDecodeDoubleElement2;
            d2 = dDecodeDoubleElement;
            str5 = strDecodeStringElement3;
            str = str7;
            i = 134217727;
            d5 = dDecodeDoubleElement5;
            d = dDecodeDoubleElement3;
            account = account2;
            l = l11;
            l6 = l8;
            l4 = l7;
        } else {
            boolean zDecodeBooleanElement7 = false;
            zDecodeBooleanElement = false;
            boolean zDecodeBooleanElement8 = false;
            short sDecodeShortElement2 = 0;
            boolean zDecodeBooleanElement9 = false;
            boolean z4 = true;
            InvoiceScanItemStatus invoiceScanItemStatus3 = null;
            Long l13 = null;
            Long l14 = null;
            Long l15 = null;
            Long l16 = null;
            InvoiceScanFlagReason invoiceScanFlagReason3 = null;
            Integer num3 = null;
            String str8 = null;
            String str9 = null;
            Account account3 = null;
            Long l17 = null;
            String strDecodeStringElement4 = null;
            String strDecodeStringElement5 = null;
            double dDecodeDoubleElement7 = 0.0d;
            double dDecodeDoubleElement8 = 0.0d;
            double dDecodeDoubleElement9 = 0.0d;
            double dDecodeDoubleElement10 = 0.0d;
            double dDecodeDoubleElement11 = 0.0d;
            double dDecodeDoubleElement12 = 0.0d;
            int i5 = 0;
            boolean zDecodeBooleanElement10 = false;
            Long l18 = null;
            String strDecodeStringElement6 = null;
            while (z4) {
                boolean z5 = zDecodeBooleanElement7;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z4 = false;
                        l18 = l18;
                        l13 = l13;
                        invoiceScanItemStatus3 = invoiceScanItemStatus3;
                        zDecodeBooleanElement7 = z5;
                        break;
                    case 0:
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i5 |= 1;
                        l18 = l18;
                        l13 = l13;
                        invoiceScanItemStatus3 = invoiceScanItemStatus3;
                        zDecodeBooleanElement7 = z5;
                        break;
                    case 1:
                        invoiceScanItemStatus3 = invoiceScanItemStatus3;
                        l13 = l13;
                        l18 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, l18);
                        i5 |= 2;
                        l13 = l13;
                        invoiceScanItemStatus3 = invoiceScanItemStatus3;
                        zDecodeBooleanElement7 = z5;
                        break;
                    case 2:
                        l16 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, l16);
                        i5 |= 4;
                        invoiceScanItemStatus3 = invoiceScanItemStatus3;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 3:
                        l15 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LongSerializer.INSTANCE, l15);
                        i5 |= 8;
                        invoiceScanItemStatus3 = invoiceScanItemStatus3;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 4:
                        l17 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, l17);
                        i5 |= 16;
                        invoiceScanItemStatus3 = invoiceScanItemStatus3;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 5:
                        l14 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, LongSerializer.INSTANCE, l14);
                        i5 |= 32;
                        invoiceScanItemStatus3 = invoiceScanItemStatus3;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 6:
                        account3 = (Account) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, Account$$serializer.INSTANCE, account3);
                        i5 |= 64;
                        invoiceScanItemStatus3 = invoiceScanItemStatus3;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 7:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 7);
                        i5 |= 128;
                        invoiceScanItemStatus3 = invoiceScanItemStatus3;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 8:
                        str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str9);
                        i5 |= 256;
                        invoiceScanItemStatus3 = invoiceScanItemStatus3;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 9:
                        str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str8);
                        i5 |= 512;
                        invoiceScanItemStatus3 = invoiceScanItemStatus3;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 10:
                        l18 = l18;
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 10);
                        i5 |= 1024;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 11:
                        l18 = l18;
                        sDecodeShortElement2 = compositeDecoderBeginStructure.decodeShortElement(serialDescriptor, 11);
                        i5 |= 2048;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 12:
                        l18 = l18;
                        dDecodeDoubleElement8 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 12);
                        i5 |= 4096;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 13:
                        l18 = l18;
                        dDecodeDoubleElement9 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 13);
                        i5 |= 8192;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 14:
                        l18 = l18;
                        dDecodeDoubleElement7 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 14);
                        i5 |= 16384;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 15:
                        l18 = l18;
                        dDecodeDoubleElement10 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 15);
                        i5 |= 32768;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 16:
                        l18 = l18;
                        dDecodeDoubleElement11 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 16);
                        i5 |= 65536;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 17:
                        l13 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, LongSerializer.INSTANCE, l13);
                        i3 = 131072;
                        i5 |= i3;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 18:
                        num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, IntSerializer.INSTANCE, num3);
                        i3 = 262144;
                        i5 |= i3;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 19:
                        dDecodeDoubleElement12 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 19);
                        i4 = 524288;
                        i5 |= i4;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 20:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 20);
                        i4 = 1048576;
                        i5 |= i4;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 21:
                        invoiceScanFlagReason3 = (InvoiceScanFlagReason) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 21, (DeserializationStrategy) lazyArr[21].getValue(), invoiceScanFlagReason3);
                        i4 = 2097152;
                        i5 |= i4;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 22:
                        invoiceScanItemStatus3 = (InvoiceScanItemStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 22, (DeserializationStrategy) lazyArr[22].getValue(), invoiceScanItemStatus3);
                        i3 = 4194304;
                        i5 |= i3;
                        zDecodeBooleanElement7 = z5;
                        l18 = l18;
                        break;
                    case 23:
                        zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 23);
                        i5 |= 8388608;
                        break;
                    case 24:
                        zDecodeBooleanElement10 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 24);
                        i2 = 16777216;
                        i5 |= i2;
                        zDecodeBooleanElement7 = z5;
                        break;
                    case 25:
                        zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 25);
                        i2 = GroupFlagsKt.HasAuxSlotFlag;
                        i5 |= i2;
                        zDecodeBooleanElement7 = z5;
                        break;
                    case 26:
                        zDecodeBooleanElement9 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 26);
                        i2 = 67108864;
                        i5 |= i2;
                        zDecodeBooleanElement7 = z5;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            l = l14;
            str = str8;
            str2 = str9;
            account = account3;
            l2 = l17;
            str3 = strDecodeStringElement6;
            l3 = l13;
            str4 = strDecodeStringElement4;
            str5 = strDecodeStringElement5;
            d = dDecodeDoubleElement7;
            d2 = dDecodeDoubleElement8;
            d3 = dDecodeDoubleElement9;
            d4 = dDecodeDoubleElement10;
            d5 = dDecodeDoubleElement11;
            d6 = dDecodeDoubleElement12;
            zDecodeBooleanElement2 = zDecodeBooleanElement9;
            l4 = l18;
            l5 = l15;
            l6 = l16;
            num = num3;
            z = zDecodeBooleanElement10;
            z2 = zDecodeBooleanElement8;
            s = sDecodeShortElement2;
            z3 = zDecodeBooleanElement7;
            i = i5;
            invoiceScanItemStatus = invoiceScanItemStatus3;
            invoiceScanFlagReason = invoiceScanFlagReason3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new InvoiceItemModel(i, str3, l4, l6, l5, l2, l, account, str4, str2, str, str5, s, d2, d3, d, d4, d5, l3, num, d6, zDecodeBooleanElement, invoiceScanFlagReason, invoiceScanItemStatus, z3, z, z2, zDecodeBooleanElement2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, InvoiceItemModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        InvoiceItemModel.write$Self$parts(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
