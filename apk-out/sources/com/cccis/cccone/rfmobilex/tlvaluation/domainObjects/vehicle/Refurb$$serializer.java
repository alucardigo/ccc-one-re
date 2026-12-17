package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbEngineType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbInteriorType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbPaintType;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Refurb.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/Refurb.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/Refurb;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class Refurb$$serializer implements GeneratedSerializer<Refurb> {
    public static final Refurb$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Refurb$$serializer refurb$$serializer = new Refurb$$serializer();
        INSTANCE = refurb$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.Refurb", refurb$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("code", true);
        pluginGeneratedSerialDescriptor.addElement("category", true);
        pluginGeneratedSerialDescriptor.addElement("purchasePrice", true);
        pluginGeneratedSerialDescriptor.addElement("purchaseDate", true);
        pluginGeneratedSerialDescriptor.addElement("dateSet", true);
        pluginGeneratedSerialDescriptor.addElement("mileage", true);
        pluginGeneratedSerialDescriptor.addElement("fuel", true);
        pluginGeneratedSerialDescriptor.addElement("paintType", true);
        pluginGeneratedSerialDescriptor.addElement("numTires", true);
        pluginGeneratedSerialDescriptor.addElement("tireWear", true);
        pluginGeneratedSerialDescriptor.addElement("interiorType", true);
        pluginGeneratedSerialDescriptor.addElement("afOption", true);
        pluginGeneratedSerialDescriptor.addElement("restorePrice", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private Refurb$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = Refurb.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[3].getValue()), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[6].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[7].getValue()), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[10].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Refurb deserialize(Decoder decoder) {
        LocalDateTime localDateTime;
        int i;
        String str;
        String str2;
        Integer num;
        Integer num2;
        Integer num3;
        String str3;
        Boolean bool;
        Integer num4;
        TotalLossRefurbInteriorType totalLossRefurbInteriorType;
        TotalLossRefurbPaintType totalLossRefurbPaintType;
        TotalLossRefurbEngineType totalLossRefurbEngineType;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = Refurb.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, null);
            String str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            Integer num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, null);
            LocalDateTime localDateTime2 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            Boolean bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, BooleanSerializer.INSTANCE, null);
            Integer num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, IntSerializer.INSTANCE, null);
            totalLossRefurbEngineType = (TotalLossRefurbEngineType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            TotalLossRefurbPaintType totalLossRefurbPaintType2 = (TotalLossRefurbPaintType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            Integer num7 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, IntSerializer.INSTANCE, null);
            String str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            TotalLossRefurbInteriorType totalLossRefurbInteriorType2 = (TotalLossRefurbInteriorType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            String str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            i = 8191;
            totalLossRefurbInteriorType = totalLossRefurbInteriorType2;
            num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, IntSerializer.INSTANCE, null);
            str = str8;
            num3 = num7;
            str3 = str9;
            str2 = str7;
            bool = bool2;
            num2 = num5;
            localDateTime = localDateTime2;
            totalLossRefurbPaintType = totalLossRefurbPaintType2;
            num = num6;
            str4 = str6;
        } else {
            Integer num8 = null;
            TotalLossRefurbInteriorType totalLossRefurbInteriorType3 = null;
            TotalLossRefurbEngineType totalLossRefurbEngineType2 = null;
            String str10 = null;
            Integer num9 = null;
            localDateTime = null;
            String str11 = null;
            int i2 = 10;
            int i3 = 7;
            int i4 = 6;
            int i5 = 3;
            boolean z = true;
            i = 0;
            String str12 = null;
            String str13 = null;
            Integer num10 = null;
            TotalLossRefurbPaintType totalLossRefurbPaintType3 = null;
            Boolean bool3 = null;
            Integer num11 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        str5 = str11;
                        z = false;
                        str12 = str12;
                        i5 = 3;
                        i4 = 6;
                        i3 = 7;
                        i2 = 10;
                        str11 = str5;
                        num8 = num8;
                        break;
                    case 0:
                        str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, str11);
                        i |= 1;
                        str12 = str12;
                        i5 = 3;
                        i4 = 6;
                        i3 = 7;
                        i2 = 10;
                        str11 = str5;
                        num8 = num8;
                        break;
                    case 1:
                        str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str12);
                        i |= 2;
                        num8 = num8;
                        i5 = 3;
                        i4 = 6;
                        i3 = 7;
                        i2 = 10;
                        break;
                    case 2:
                        num11 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, num11);
                        i |= 4;
                        str12 = str12;
                        i5 = 3;
                        i4 = 6;
                        i3 = 7;
                        i2 = 10;
                        break;
                    case 3:
                        localDateTime = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), localDateTime);
                        i |= 8;
                        str12 = str12;
                        i4 = 6;
                        i3 = 7;
                        i2 = 10;
                        break;
                    case 4:
                        bool3 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, BooleanSerializer.INSTANCE, bool3);
                        i |= 16;
                        str12 = str12;
                        i4 = 6;
                        i3 = 7;
                        i2 = 10;
                        break;
                    case 5:
                        num9 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, IntSerializer.INSTANCE, num9);
                        i |= 32;
                        str12 = str12;
                        i4 = 6;
                        i3 = 7;
                        i2 = 10;
                        break;
                    case 6:
                        totalLossRefurbEngineType2 = (TotalLossRefurbEngineType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), totalLossRefurbEngineType2);
                        i |= 64;
                        str12 = str12;
                        i3 = 7;
                        i2 = 10;
                        break;
                    case 7:
                        totalLossRefurbPaintType3 = (TotalLossRefurbPaintType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), totalLossRefurbPaintType3);
                        i |= 128;
                        str12 = str12;
                        i2 = 10;
                        break;
                    case 8:
                        num10 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, IntSerializer.INSTANCE, num10);
                        i |= 256;
                        str12 = str12;
                        i2 = 10;
                        break;
                    case 9:
                        str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str10);
                        i |= 512;
                        str12 = str12;
                        i2 = 10;
                        break;
                    case 10:
                        totalLossRefurbInteriorType3 = (TotalLossRefurbInteriorType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), totalLossRefurbInteriorType3);
                        i |= 1024;
                        str12 = str12;
                        break;
                    case 11:
                        str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str13);
                        i |= 2048;
                        str12 = str12;
                        break;
                    case 12:
                        num8 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, IntSerializer.INSTANCE, num8);
                        i |= 4096;
                        str12 = str12;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            Integer num12 = num8;
            String str14 = str11;
            str = str10;
            str2 = str12;
            Integer num13 = num10;
            num = num9;
            num2 = num11;
            num3 = num13;
            str3 = str13;
            bool = bool3;
            num4 = num12;
            totalLossRefurbInteriorType = totalLossRefurbInteriorType3;
            totalLossRefurbPaintType = totalLossRefurbPaintType3;
            totalLossRefurbEngineType = totalLossRefurbEngineType2;
            str4 = str14;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new Refurb(i, str4, str2, num2, localDateTime, bool, num, totalLossRefurbEngineType, totalLossRefurbPaintType, num3, str, totalLossRefurbInteriorType, str3, num4, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Refurb value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        Refurb.write$Self$tlvaluation(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
