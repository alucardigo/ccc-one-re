package com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects;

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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InvoicePartScanSearchResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResult.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResult;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class InvoicePartScanSearchResult$$serializer implements GeneratedSerializer<InvoicePartScanSearchResult> {
    public static final InvoicePartScanSearchResult$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        InvoicePartScanSearchResult$$serializer invoicePartScanSearchResult$$serializer = new InvoicePartScanSearchResult$$serializer();
        INSTANCE = invoicePartScanSearchResult$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects.InvoicePartScanSearchResult", invoicePartScanSearchResult$$serializer, 20);
        pluginGeneratedSerialDescriptor.addElement("repairFacilityID", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderID", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceID", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceExtractID", true);
        pluginGeneratedSerialDescriptor.addElement("vendorID", true);
        pluginGeneratedSerialDescriptor.addElement("invoiceNumber", true);
        pluginGeneratedSerialDescriptor.addElement("partNumber", false);
        pluginGeneratedSerialDescriptor.addElement("partDescription", false);
        pluginGeneratedSerialDescriptor.addElement("unitListPrice", true);
        pluginGeneratedSerialDescriptor.addElement("unitCost", true);
        pluginGeneratedSerialDescriptor.addElement("accountID", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderNumber", true);
        pluginGeneratedSerialDescriptor.addElement("vin", true);
        pluginGeneratedSerialDescriptor.addElement("year", true);
        pluginGeneratedSerialDescriptor.addElement("makeCode", true);
        pluginGeneratedSerialDescriptor.addElement("makeName", true);
        pluginGeneratedSerialDescriptor.addElement("modelName", true);
        pluginGeneratedSerialDescriptor.addElement("bodyStyleName", true);
        pluginGeneratedSerialDescriptor.addElement("engineName", true);
        pluginGeneratedSerialDescriptor.addElement("primaryPhotoGuid", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private InvoicePartScanSearchResult$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), StringSerializer.INSTANCE, StringSerializer.INSTANCE, DoubleSerializer.INSTANCE, DoubleSerializer.INSTANCE, IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(ShortSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final InvoicePartScanSearchResult deserialize(Decoder decoder) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        int i2;
        String str6;
        String str7;
        String str8;
        double d;
        double d2;
        Long l;
        String str9;
        String str10;
        String str11;
        Long l2;
        int i3;
        Long l3;
        Short sh;
        Long l4;
        String str12;
        int i4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        String str13 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 0);
            Long l5 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, null);
            Long l6 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, null);
            Long l7 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LongSerializer.INSTANCE, null);
            Long l8 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, null);
            String str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 6);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 7);
            double dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
            double dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 9);
            int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 10);
            String str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            String str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            Short sh2 = (Short) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, ShortSerializer.INSTANCE, null);
            String str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, null);
            String str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, null);
            String str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, null);
            String str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, StringSerializer.INSTANCE, null);
            str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, StringSerializer.INSTANCE, null);
            l2 = l8;
            str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 19, StringSerializer.INSTANCE, null);
            sh = sh2;
            str4 = str20;
            str9 = str19;
            str10 = str18;
            str2 = str17;
            str = str14;
            l3 = l5;
            str7 = strDecodeStringElement2;
            str6 = strDecodeStringElement;
            l = l7;
            l4 = l6;
            i = iDecodeIntElement2;
            d2 = dDecodeDoubleElement2;
            str11 = str15;
            str5 = str16;
            i3 = iDecodeIntElement;
            d = dDecodeDoubleElement;
            i2 = 1048575;
        } else {
            int i5 = 0;
            int iDecodeIntElement3 = 0;
            boolean z = true;
            Long l9 = null;
            String str21 = null;
            String str22 = null;
            Long l10 = null;
            Long l11 = null;
            String str23 = null;
            String str24 = null;
            String str25 = null;
            Short sh3 = null;
            String str26 = null;
            String str27 = null;
            Long l12 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            String str28 = null;
            double dDecodeDoubleElement3 = 0.0d;
            double dDecodeDoubleElement4 = 0.0d;
            int iDecodeIntElement4 = 0;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        str28 = str28;
                        l11 = l11;
                        str13 = str13;
                        z = false;
                        l9 = l9;
                        l12 = l12;
                        i5 = i5;
                        break;
                    case 0:
                        iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 0);
                        str28 = str28;
                        l11 = l11;
                        str13 = str13;
                        l9 = l9;
                        l12 = l12;
                        i5 |= 1;
                        break;
                    case 1:
                        str28 = str28;
                        l11 = l11;
                        str13 = str13;
                        l9 = l9;
                        l12 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, LongSerializer.INSTANCE, l12);
                        i5 |= 2;
                        break;
                    case 2:
                        Long l13 = l11;
                        i5 |= 4;
                        str13 = str13;
                        str28 = str28;
                        l11 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LongSerializer.INSTANCE, l13);
                        break;
                    case 3:
                        l11 = l11;
                        str12 = str28;
                        str13 = str13;
                        l10 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, LongSerializer.INSTANCE, l10);
                        i5 |= 8;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 4:
                        l11 = l11;
                        str12 = str28;
                        str13 = str13;
                        l9 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, l9);
                        i5 |= 16;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 5:
                        l11 = l11;
                        str12 = str28;
                        str13 = str13;
                        str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str21);
                        i5 |= 32;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 6:
                        l11 = l11;
                        str12 = str28;
                        str13 = str13;
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 6);
                        i5 |= 64;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 7:
                        l11 = l11;
                        str12 = str28;
                        str13 = str13;
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 7);
                        i5 |= 128;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 8:
                        l11 = l11;
                        str12 = str28;
                        str13 = str13;
                        dDecodeDoubleElement3 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
                        i5 |= 256;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 9:
                        l11 = l11;
                        str12 = str28;
                        str13 = str13;
                        dDecodeDoubleElement4 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 9);
                        i5 |= 512;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 10:
                        l11 = l11;
                        str12 = str28;
                        str13 = str13;
                        iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 10);
                        i5 |= 1024;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 11:
                        l11 = l11;
                        str12 = str28;
                        str13 = str13;
                        str27 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str27);
                        i5 |= 2048;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 12:
                        l11 = l11;
                        str12 = str28;
                        str13 = str13;
                        str26 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str26);
                        i5 |= 4096;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 13:
                        l11 = l11;
                        str12 = str28;
                        str13 = str13;
                        sh3 = (Short) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, ShortSerializer.INSTANCE, sh3);
                        i5 |= 8192;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 14:
                        l11 = l11;
                        str12 = str28;
                        str13 = str13;
                        str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, str22);
                        i5 |= 16384;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 15:
                        str12 = str28;
                        str25 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, str25);
                        i4 = 32768;
                        i5 |= i4;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 16:
                        str12 = str28;
                        str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, str24);
                        i4 = 65536;
                        i5 |= i4;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 17:
                        str12 = str28;
                        str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, StringSerializer.INSTANCE, str23);
                        i4 = 131072;
                        i5 |= i4;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 18:
                        str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, StringSerializer.INSTANCE, str28);
                        i4 = 262144;
                        i5 |= i4;
                        str13 = str13;
                        str28 = str12;
                        l11 = l11;
                        break;
                    case 19:
                        l11 = l11;
                        str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 19, StringSerializer.INSTANCE, str13);
                        i5 |= 524288;
                        l11 = l11;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            str = str21;
            str2 = str22;
            str3 = str28;
            str4 = str23;
            str5 = str26;
            i = iDecodeIntElement4;
            i2 = i5;
            str6 = strDecodeStringElement3;
            str7 = strDecodeStringElement4;
            str8 = str13;
            d = dDecodeDoubleElement3;
            d2 = dDecodeDoubleElement4;
            l = l10;
            str9 = str24;
            str10 = str25;
            str11 = str27;
            l2 = l9;
            i3 = iDecodeIntElement3;
            l3 = l12;
            sh = sh3;
            l4 = l11;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new InvoicePartScanSearchResult(i2, i3, l3, l4, l, l2, str, str6, str7, d, d2, i, str11, str5, sh, str2, str10, str9, str4, str3, str8, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, InvoicePartScanSearchResult value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        InvoicePartScanSearchResult.write$Self$parts(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
