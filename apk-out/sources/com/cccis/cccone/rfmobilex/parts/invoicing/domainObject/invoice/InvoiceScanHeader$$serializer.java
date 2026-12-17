package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InvoiceScanHeader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceScanHeader.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceScanHeader;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class InvoiceScanHeader$$serializer implements GeneratedSerializer<InvoiceScanHeader> {
    public static final InvoiceScanHeader$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        InvoiceScanHeader$$serializer invoiceScanHeader$$serializer = new InvoiceScanHeader$$serializer();
        INSTANCE = invoiceScanHeader$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.InvoiceScanHeader", invoiceScanHeader$$serializer, 14);
        pluginGeneratedSerialDescriptor.addElement("invoiceScanID", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceID", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceExtractID", true);
        pluginGeneratedSerialDescriptor.addElement("createdDateTime", false);
        pluginGeneratedSerialDescriptor.addElement("modifiedDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("receivedDate", true);
        pluginGeneratedSerialDescriptor.addElement("repairOrderID", true);
        pluginGeneratedSerialDescriptor.addElement("repairOrderNumber", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceStatus", false);
        pluginGeneratedSerialDescriptor.addElement("vendorID", true);
        pluginGeneratedSerialDescriptor.addElement("vendorName", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceNumber", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceAmount", true);
        pluginGeneratedSerialDescriptor.addElement("isProcessing", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private InvoiceScanHeader$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), LocalDateTimeSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LocalDateTimeSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LocalDateTimeSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final InvoiceScanHeader deserialize(Decoder decoder) {
        Long l;
        LocalDateTime localDateTime;
        int i;
        String str;
        Long l2;
        String str2;
        LocalDateTime localDateTime2;
        Double d;
        boolean zDecodeBooleanElement;
        Long l3;
        Long l4;
        LocalDateTime localDateTime3;
        String str3;
        Long l5;
        String str4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Long l6 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            Long l7 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, LongSerializer.INSTANCE, null);
            l = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, null);
            Long l8 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, null);
            LocalDateTime localDateTime4 = (LocalDateTime) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, LocalDateTimeSerializer.INSTANCE, null);
            LocalDateTime localDateTime5 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LocalDateTimeSerializer.INSTANCE, null);
            LocalDateTime localDateTime6 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, LocalDateTimeSerializer.INSTANCE, null);
            Long l9 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, LongSerializer.INSTANCE, null);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 8);
            Long l10 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, LongSerializer.INSTANCE, null);
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            l2 = l10;
            l3 = l7;
            d = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, DoubleSerializer.INSTANCE, null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
            str = str7;
            str2 = str6;
            i = 16383;
            str4 = strDecodeStringElement;
            localDateTime2 = localDateTime6;
            localDateTime3 = localDateTime4;
            localDateTime = localDateTime5;
            l4 = l9;
            l5 = l8;
            str3 = str5;
        } else {
            int i2 = 13;
            int i3 = 0;
            boolean zDecodeBooleanElement2 = false;
            l = null;
            Double d2 = null;
            String str8 = null;
            Long l11 = null;
            String str9 = null;
            Long l12 = null;
            localDateTime = null;
            String str10 = null;
            LocalDateTime localDateTime7 = null;
            LocalDateTime localDateTime8 = null;
            String strDecodeStringElement2 = null;
            boolean z = true;
            Long l13 = null;
            while (z) {
                Long l14 = l6;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        l6 = l14;
                        z = false;
                        d2 = d2;
                        break;
                    case 0:
                        l6 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, LongSerializer.INSTANCE, l14);
                        i3 |= 1;
                        d2 = d2;
                        i2 = 13;
                        break;
                    case 1:
                        l = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, l);
                        i3 |= 2;
                        d2 = d2;
                        l6 = l14;
                        i2 = 13;
                        break;
                    case 2:
                        l13 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, l13);
                        i3 |= 4;
                        d2 = d2;
                        l6 = l14;
                        i2 = 13;
                        break;
                    case 3:
                        localDateTime8 = (LocalDateTime) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, LocalDateTimeSerializer.INSTANCE, localDateTime8);
                        i3 |= 8;
                        d2 = d2;
                        l6 = l14;
                        i2 = 13;
                        break;
                    case 4:
                        localDateTime = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LocalDateTimeSerializer.INSTANCE, localDateTime);
                        i3 |= 16;
                        d2 = d2;
                        l6 = l14;
                        i2 = 13;
                        break;
                    case 5:
                        localDateTime7 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, LocalDateTimeSerializer.INSTANCE, localDateTime7);
                        i3 |= 32;
                        d2 = d2;
                        l6 = l14;
                        i2 = 13;
                        break;
                    case 6:
                        l12 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, LongSerializer.INSTANCE, l12);
                        i3 |= 64;
                        d2 = d2;
                        l6 = l14;
                        i2 = 13;
                        break;
                    case 7:
                        str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str9);
                        i3 |= 128;
                        d2 = d2;
                        l6 = l14;
                        i2 = 13;
                        break;
                    case 8:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 8);
                        i3 |= 256;
                        l6 = l14;
                        i2 = 13;
                        break;
                    case 9:
                        l11 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, LongSerializer.INSTANCE, l11);
                        i3 |= 512;
                        l6 = l14;
                        i2 = 13;
                        break;
                    case 10:
                        str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str10);
                        i3 |= 1024;
                        l6 = l14;
                        i2 = 13;
                        break;
                    case 11:
                        str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str8);
                        i3 |= 2048;
                        l6 = l14;
                        i2 = 13;
                        break;
                    case 12:
                        d2 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, DoubleSerializer.INSTANCE, d2);
                        i3 |= 4096;
                        l6 = l14;
                        i2 = 13;
                        break;
                    case 13:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i2);
                        i3 |= 8192;
                        l6 = l14;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            Double d3 = d2;
            i = i3;
            str = str8;
            l2 = l11;
            str2 = str10;
            localDateTime2 = localDateTime7;
            d = d3;
            zDecodeBooleanElement = zDecodeBooleanElement2;
            l3 = l6;
            l4 = l12;
            localDateTime3 = localDateTime8;
            str3 = str9;
            l5 = l13;
            str4 = strDecodeStringElement2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new InvoiceScanHeader(i, l3, l, l5, localDateTime3, localDateTime, localDateTime2, l4, str3, str4, l2, str2, str, d, zDecodeBooleanElement, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, InvoiceScanHeader value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        InvoiceScanHeader.write$Self$parts(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
