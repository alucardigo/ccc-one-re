package com.cccis.cccone.domainObjects.rfcloud.vehicle;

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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: StandardVehicle.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/domainObjects/rfcloud/vehicle/StandardVehicle.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/StandardVehicle;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class StandardVehicle$$serializer implements GeneratedSerializer<StandardVehicle> {
    public static final StandardVehicle$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        StandardVehicle$$serializer standardVehicle$$serializer = new StandardVehicle$$serializer();
        INSTANCE = standardVehicle$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.domainObjects.rfcloud.vehicle.StandardVehicle", standardVehicle$$serializer, 25);
        pluginGeneratedSerialDescriptor.addElement("standardVehicleId", false);
        pluginGeneratedSerialDescriptor.addElement("year", false);
        pluginGeneratedSerialDescriptor.addElement("makeName", false);
        pluginGeneratedSerialDescriptor.addElement("makeCode", false);
        pluginGeneratedSerialDescriptor.addElement("modelName", false);
        pluginGeneratedSerialDescriptor.addElement("modelNumber", false);
        pluginGeneratedSerialDescriptor.addElement("modelCode", false);
        pluginGeneratedSerialDescriptor.addElement("bodyStyleName", false);
        pluginGeneratedSerialDescriptor.addElement("bodyStyleCode", false);
        pluginGeneratedSerialDescriptor.addElement("engineName", false);
        pluginGeneratedSerialDescriptor.addElement("engineCode", false);
        pluginGeneratedSerialDescriptor.addElement("typeCode", false);
        pluginGeneratedSerialDescriptor.addElement("regionCode", false);
        pluginGeneratedSerialDescriptor.addElement("motorChapterId", false);
        pluginGeneratedSerialDescriptor.addElement("motorSubId", false);
        pluginGeneratedSerialDescriptor.addElement("description", false);
        pluginGeneratedSerialDescriptor.addElement("partMakeFlags", false);
        pluginGeneratedSerialDescriptor.addElement("partModelFlags", false);
        pluginGeneratedSerialDescriptor.addElement("partEngineFlags", false);
        pluginGeneratedSerialDescriptor.addElement("frameSheetList", false);
        pluginGeneratedSerialDescriptor.addElement("origin", false);
        pluginGeneratedSerialDescriptor.addElement("optionPackageIds", false);
        pluginGeneratedSerialDescriptor.addElement("optionGroupCode", false);
        pluginGeneratedSerialDescriptor.addElement("cccChapterId", false);
        pluginGeneratedSerialDescriptor.addElement("regionValue", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private StandardVehicle$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = StandardVehicle.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[19].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[21].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final StandardVehicle deserialize(Decoder decoder) {
        Integer num;
        Long l;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Integer num2;
        Integer num3;
        String str8;
        String str9;
        String str10;
        String str11;
        Integer num4;
        String str12;
        String str13;
        String str14;
        String str15;
        Integer num5;
        List list;
        String str16;
        List list2;
        int i;
        String str17;
        int i2;
        int i3;
        String str18;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = StandardVehicle.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, null);
            Integer num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, IntSerializer.INSTANCE, null);
            String str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            String str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            String str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            String str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            String str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            String str25 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            String str26 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            String str27 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            String str28 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str29 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            String str30 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            String str31 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, null);
            String str32 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, null);
            String str33 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, null);
            Integer num7 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, IntSerializer.INSTANCE, null);
            Integer num8 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, IntSerializer.INSTANCE, null);
            Integer num9 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, IntSerializer.INSTANCE, null);
            List list3 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 19, (DeserializationStrategy) lazyArr[19].getValue(), null);
            String str34 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 20, StringSerializer.INSTANCE, null);
            List list4 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 21, (DeserializationStrategy) lazyArr[21].getValue(), null);
            String str35 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 22, StringSerializer.INSTANCE, null);
            Integer num10 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 23, IntSerializer.INSTANCE, null);
            num5 = num9;
            num2 = num8;
            l = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 24, LongSerializer.INSTANCE, null);
            num4 = num6;
            num3 = num7;
            str16 = str33;
            str9 = str32;
            str10 = str31;
            list2 = list4;
            list = list3;
            str = str35;
            str8 = str34;
            num = num10;
            str3 = str21;
            str4 = str22;
            str2 = str20;
            str12 = str23;
            str7 = str28;
            str6 = str25;
            str5 = str24;
            str11 = str30;
            str15 = str29;
            str13 = str26;
            str14 = str27;
            str17 = str19;
            i = 33554431;
        } else {
            boolean z = true;
            String str36 = null;
            String str37 = null;
            Integer num11 = null;
            Integer num12 = null;
            List list5 = null;
            Integer num13 = null;
            Integer num14 = null;
            String str38 = null;
            Long l2 = null;
            String str39 = null;
            List list6 = null;
            String str40 = null;
            String str41 = null;
            Integer num15 = null;
            String str42 = null;
            String str43 = null;
            String str44 = null;
            String str45 = null;
            String str46 = null;
            String str47 = null;
            String str48 = null;
            String str49 = null;
            String str50 = null;
            String str51 = null;
            int i4 = 0;
            String str52 = null;
            while (z) {
                String str53 = str38;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        str18 = str53;
                        z = false;
                        str37 = str37;
                        str36 = str36;
                        str38 = str18;
                        break;
                    case 0:
                        str41 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, str41);
                        i4 |= 1;
                        str37 = str37;
                        str36 = str36;
                        str38 = str53;
                        num15 = num15;
                        break;
                    case 1:
                        num15 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, IntSerializer.INSTANCE, num15);
                        i4 |= 2;
                        str37 = str37;
                        str36 = str36;
                        str38 = str53;
                        str42 = str42;
                        break;
                    case 2:
                        str42 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str42);
                        i4 |= 4;
                        str37 = str37;
                        str36 = str36;
                        str38 = str53;
                        str43 = str43;
                        break;
                    case 3:
                        str43 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str43);
                        i4 |= 8;
                        str37 = str37;
                        str36 = str36;
                        str38 = str53;
                        str44 = str44;
                        break;
                    case 4:
                        str44 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str44);
                        i4 |= 16;
                        str37 = str37;
                        str36 = str36;
                        str38 = str53;
                        str45 = str45;
                        break;
                    case 5:
                        str45 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str45);
                        i4 |= 32;
                        str37 = str37;
                        str36 = str36;
                        str38 = str53;
                        str46 = str46;
                        break;
                    case 6:
                        str46 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str46);
                        i4 |= 64;
                        str37 = str37;
                        str36 = str36;
                        str38 = str53;
                        str47 = str47;
                        break;
                    case 7:
                        str47 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str47);
                        i4 |= 128;
                        str37 = str37;
                        str36 = str36;
                        str38 = str53;
                        str48 = str48;
                        break;
                    case 8:
                        str48 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str48);
                        i4 |= 256;
                        str37 = str37;
                        str36 = str36;
                        str38 = str53;
                        str49 = str49;
                        break;
                    case 9:
                        str49 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str49);
                        i4 |= 512;
                        str37 = str37;
                        str36 = str36;
                        str38 = str53;
                        str50 = str50;
                        break;
                    case 10:
                        str50 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str50);
                        i4 |= 1024;
                        str37 = str37;
                        str36 = str36;
                        str38 = str53;
                        str51 = str51;
                        break;
                    case 11:
                        str18 = str53;
                        str51 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str51);
                        i4 |= 2048;
                        str37 = str37;
                        str36 = str36;
                        str38 = str18;
                        break;
                    case 12:
                        str38 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str53);
                        i4 |= 4096;
                        str37 = str37;
                        str36 = str36;
                        break;
                    case 13:
                        str36 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, str36);
                        i4 |= 8192;
                        str37 = str37;
                        str38 = str53;
                        break;
                    case 14:
                        str36 = str36;
                        str37 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, str37);
                        i4 |= 16384;
                        str38 = str53;
                        str36 = str36;
                        break;
                    case 15:
                        str52 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, str52);
                        i2 = 32768;
                        i4 |= i2;
                        str38 = str53;
                        str36 = str36;
                        break;
                    case 16:
                        num14 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, IntSerializer.INSTANCE, num14);
                        i2 = 65536;
                        i4 |= i2;
                        str38 = str53;
                        str36 = str36;
                        break;
                    case 17:
                        num13 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, IntSerializer.INSTANCE, num13);
                        i2 = 131072;
                        i4 |= i2;
                        str38 = str53;
                        str36 = str36;
                        break;
                    case 18:
                        num11 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, IntSerializer.INSTANCE, num11);
                        i2 = 262144;
                        i4 |= i2;
                        str38 = str53;
                        str36 = str36;
                        break;
                    case 19:
                        list5 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 19, (DeserializationStrategy) lazyArr[19].getValue(), list5);
                        i2 = 524288;
                        i4 |= i2;
                        str38 = str53;
                        str36 = str36;
                        break;
                    case 20:
                        str40 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 20, StringSerializer.INSTANCE, str40);
                        i3 = 1048576;
                        i4 |= i3;
                        str38 = str53;
                        str36 = str36;
                        break;
                    case 21:
                        list6 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 21, (DeserializationStrategy) lazyArr[21].getValue(), list6);
                        i2 = 2097152;
                        i4 |= i2;
                        str38 = str53;
                        str36 = str36;
                        break;
                    case 22:
                        str39 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 22, StringSerializer.INSTANCE, str39);
                        i3 = 4194304;
                        i4 |= i3;
                        str38 = str53;
                        str36 = str36;
                        break;
                    case 23:
                        num12 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 23, IntSerializer.INSTANCE, num12);
                        i3 = 8388608;
                        i4 |= i3;
                        str38 = str53;
                        str36 = str36;
                        break;
                    case 24:
                        l2 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 24, LongSerializer.INSTANCE, l2);
                        i3 = 16777216;
                        i4 |= i3;
                        str38 = str53;
                        str36 = str36;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            String str54 = str37;
            String str55 = str41;
            Integer num16 = num15;
            String str56 = str42;
            num = num12;
            l = l2;
            str = str39;
            str2 = str56;
            str3 = str43;
            str4 = str44;
            str5 = str46;
            str6 = str47;
            str7 = str50;
            num2 = num13;
            num3 = num14;
            str8 = str40;
            str9 = str54;
            str10 = str36;
            str11 = str38;
            num4 = num16;
            str12 = str45;
            str13 = str48;
            str14 = str49;
            str15 = str51;
            num5 = num11;
            list = list5;
            str16 = str52;
            list2 = list6;
            i = i4;
            str17 = str55;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new StandardVehicle(i, str17, num4, str2, str3, str4, str12, str5, str6, str13, str14, str7, str15, str11, str10, str9, str16, num3, num2, num5, list, str8, list2, str, num, l, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, StandardVehicle value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        StandardVehicle.write$Self$domainObjects(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
