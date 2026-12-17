package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ROSearchResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchResult.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchResult;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class ROSearchResult$$serializer implements GeneratedSerializer<ROSearchResult> {
    public static final ROSearchResult$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        ROSearchResult$$serializer rOSearchResult$$serializer = new ROSearchResult$$serializer();
        INSTANCE = rOSearchResult$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResult", rOSearchResult$$serializer, 17);
        pluginGeneratedSerialDescriptor.addElement("repairOrderId", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderNumber", true);
        pluginGeneratedSerialDescriptor.addElement("primaryPhotoGuid", true);
        pluginGeneratedSerialDescriptor.addElement("hatNumber", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleOwnerCompanyName", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleOwnerFullName", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleVin", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleYear", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleMake", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleModel", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleLicenseNumber", true);
        pluginGeneratedSerialDescriptor.addElement("insuranceCompanyName", true);
        pluginGeneratedSerialDescriptor.addElement("claimNumber", true);
        pluginGeneratedSerialDescriptor.addElement("estimateGrossTotalAmount", true);
        pluginGeneratedSerialDescriptor.addElement("serviceWriterDisplayName", true);
        pluginGeneratedSerialDescriptor.addElement("laborAccounts", true);
        pluginGeneratedSerialDescriptor.addElement("assignedToMe", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private ROSearchResult$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{LongSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) ROSearchResult.$childSerializers[15].getValue()), BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final ROSearchResult deserialize(Decoder decoder) {
        String str;
        Double d;
        String str2;
        String str3;
        Integer num;
        String str4;
        int i;
        String str5;
        List list;
        boolean zDecodeBooleanElement;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        long j;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = ROSearchResult.$childSerializers;
        String str13 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            String str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            String str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            String str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            String str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            String str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            String str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            Integer num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, IntSerializer.INSTANCE, null);
            String str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            String str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            String str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            String str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            Double d2 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, DoubleSerializer.INSTANCE, null);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, null);
            list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 16);
            str10 = str19;
            str3 = str20;
            str4 = str23;
            d = d2;
            str2 = str24;
            str11 = str15;
            str8 = str16;
            num = num2;
            str5 = str18;
            j = jDecodeLongElement;
            str6 = str14;
            str9 = str22;
            str12 = str21;
            i = 131071;
            str7 = str17;
        } else {
            int i4 = 16;
            boolean z = true;
            boolean zDecodeBooleanElement2 = false;
            int i5 = 0;
            String str25 = null;
            String str26 = null;
            String str27 = null;
            String str28 = null;
            Double d3 = null;
            String str29 = null;
            String str30 = null;
            String str31 = null;
            String str32 = null;
            String str33 = null;
            Integer num3 = null;
            String str34 = null;
            String str35 = null;
            List list2 = null;
            long jDecodeLongElement2 = 0;
            while (z) {
                str13 = str13;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        str25 = str25;
                        i4 = 16;
                        str35 = str35;
                        str13 = str13;
                        str26 = str26;
                        break;
                    case 0:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i5 |= 1;
                        str25 = str25;
                        i4 = 16;
                        str35 = str35;
                        str13 = str13;
                        str26 = str26;
                        break;
                    case 1:
                        i5 |= 2;
                        str26 = str26;
                        i4 = 16;
                        str35 = str35;
                        str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str13);
                        str25 = str25;
                        break;
                    case 2:
                        str25 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str25);
                        i5 |= 4;
                        str26 = str26;
                        i4 = 16;
                        str35 = str35;
                        str13 = str13;
                        break;
                    case 3:
                        int i6 = i5;
                        str28 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str28);
                        i5 = i6 | 8;
                        str25 = str25;
                        i4 = 16;
                        str35 = str35;
                        str13 = str13;
                        break;
                    case 4:
                        str27 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str27);
                        i2 = i5 | 16;
                        str28 = str28;
                        str25 = str25;
                        i5 = i2;
                        str35 = str35;
                        str13 = str13;
                        i4 = 16;
                        break;
                    case 5:
                        str26 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str26);
                        i2 = i5 | 32;
                        str28 = str28;
                        str25 = str25;
                        i5 = i2;
                        str35 = str35;
                        str13 = str13;
                        i4 = 16;
                        break;
                    case 6:
                        str33 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str33);
                        i2 = i5 | 64;
                        str28 = str28;
                        str25 = str25;
                        i5 = i2;
                        str35 = str35;
                        str13 = str13;
                        i4 = 16;
                        break;
                    case 7:
                        num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, IntSerializer.INSTANCE, num3);
                        i2 = i5 | 128;
                        str28 = str28;
                        str25 = str25;
                        i5 = i2;
                        str35 = str35;
                        str13 = str13;
                        i4 = 16;
                        break;
                    case 8:
                        str32 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str32);
                        i2 = i5 | 256;
                        str28 = str28;
                        str25 = str25;
                        i5 = i2;
                        str35 = str35;
                        str13 = str13;
                        i4 = 16;
                        break;
                    case 9:
                        str31 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str31);
                        i2 = i5 | 512;
                        str28 = str28;
                        str25 = str25;
                        i5 = i2;
                        str35 = str35;
                        str13 = str13;
                        i4 = 16;
                        break;
                    case 10:
                        str30 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str30);
                        i2 = i5 | 1024;
                        str28 = str28;
                        str25 = str25;
                        i5 = i2;
                        str35 = str35;
                        str13 = str13;
                        i4 = 16;
                        break;
                    case 11:
                        str34 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str34);
                        i2 = i5 | 2048;
                        str28 = str28;
                        str25 = str25;
                        i5 = i2;
                        str35 = str35;
                        str13 = str13;
                        i4 = 16;
                        break;
                    case 12:
                        str29 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str29);
                        i2 = i5 | 4096;
                        str28 = str28;
                        str25 = str25;
                        i5 = i2;
                        str35 = str35;
                        str13 = str13;
                        i4 = 16;
                        break;
                    case 13:
                        d3 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, DoubleSerializer.INSTANCE, d3);
                        i2 = i5 | 8192;
                        str28 = str28;
                        str25 = str25;
                        i5 = i2;
                        str35 = str35;
                        str13 = str13;
                        i4 = 16;
                        break;
                    case 14:
                        i3 = i5 | 16384;
                        str28 = str28;
                        list2 = list2;
                        str35 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, str35);
                        str25 = str25;
                        i5 = i3;
                        i4 = 16;
                        break;
                    case 15:
                        int i7 = i5;
                        list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), list2);
                        i3 = i7 | 32768;
                        str28 = str28;
                        str25 = str25;
                        i5 = i3;
                        i4 = 16;
                        break;
                    case 16:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i4);
                        i5 |= 65536;
                        str13 = str13;
                        i4 = 16;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            String str36 = str26;
            str = str35;
            d = d3;
            str2 = str29;
            str3 = str32;
            num = num3;
            str4 = str34;
            i = i5;
            str5 = str36;
            list = list2;
            zDecodeBooleanElement = zDecodeBooleanElement2;
            str6 = str13;
            str7 = str27;
            str8 = str28;
            str9 = str30;
            str10 = str33;
            str11 = str25;
            str12 = str31;
            j = jDecodeLongElement2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new ROSearchResult(i, j, str6, str11, str8, str7, str5, str10, num, str3, str12, str9, str4, str2, d, str, list, zDecodeBooleanElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, ROSearchResult value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        ROSearchResult.write$Self$timemanagement(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
