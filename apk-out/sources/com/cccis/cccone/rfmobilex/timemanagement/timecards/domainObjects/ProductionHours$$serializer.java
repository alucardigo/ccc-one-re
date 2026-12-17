package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: GetGeofenceSettingsByWorkerResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ProductionHours.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ProductionHours;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class ProductionHours$$serializer implements GeneratedSerializer<ProductionHours> {
    public static final ProductionHours$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        ProductionHours$$serializer productionHours$$serializer = new ProductionHours$$serializer();
        INSTANCE = productionHours$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ProductionHours", productionHours$$serializer, 21);
        pluginGeneratedSerialDescriptor.addElement("sundayIsOpen", false);
        pluginGeneratedSerialDescriptor.addElement("sundayOpenTime", true);
        pluginGeneratedSerialDescriptor.addElement("sundayCloseTime", true);
        pluginGeneratedSerialDescriptor.addElement("mondayIsOpen", false);
        pluginGeneratedSerialDescriptor.addElement("mondayOpenTime", true);
        pluginGeneratedSerialDescriptor.addElement("mondayCloseTime", true);
        pluginGeneratedSerialDescriptor.addElement("tuesdayIsOpen", false);
        pluginGeneratedSerialDescriptor.addElement("tuesdayOpenTime", true);
        pluginGeneratedSerialDescriptor.addElement("tuesdayCloseTime", true);
        pluginGeneratedSerialDescriptor.addElement("wednesdayIsOpen", false);
        pluginGeneratedSerialDescriptor.addElement("wednesdayOpenTime", true);
        pluginGeneratedSerialDescriptor.addElement("wednesdayCloseTime", true);
        pluginGeneratedSerialDescriptor.addElement("thursdayIsOpen", false);
        pluginGeneratedSerialDescriptor.addElement("thursdayOpenTime", true);
        pluginGeneratedSerialDescriptor.addElement("thursdayCloseTime", true);
        pluginGeneratedSerialDescriptor.addElement("fridayIsOpen", false);
        pluginGeneratedSerialDescriptor.addElement("fridayOpenTime", true);
        pluginGeneratedSerialDescriptor.addElement("fridayCloseTime", true);
        pluginGeneratedSerialDescriptor.addElement("saturdayIsOpen", false);
        pluginGeneratedSerialDescriptor.addElement("saturdayOpenTime", true);
        pluginGeneratedSerialDescriptor.addElement("saturdayCloseTime", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private ProductionHours$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final ProductionHours deserialize(Decoder decoder) {
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        boolean z2;
        boolean z3;
        String str8;
        String str9;
        boolean z4;
        boolean z5;
        boolean z6;
        String str10;
        String str11;
        boolean z7;
        String str12;
        String str13;
        String str14;
        String str15;
        int i2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        String str16 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 0);
            String str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            String str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
            String str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            String str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
            String str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            String str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
            String str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
            String str25 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, null);
            String str26 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
            String str27 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, null);
            String str28 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 18);
            str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 19, StringSerializer.INSTANCE, null);
            str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 20, StringSerializer.INSTANCE, null);
            z6 = zDecodeBooleanElement5;
            z = zDecodeBooleanElement7;
            str = str28;
            str6 = str27;
            z7 = zDecodeBooleanElement6;
            str11 = str26;
            str10 = str25;
            str2 = str20;
            z3 = zDecodeBooleanElement3;
            z2 = zDecodeBooleanElement2;
            str4 = str19;
            str8 = str22;
            str7 = str23;
            z5 = zDecodeBooleanElement4;
            str3 = str21;
            z4 = zDecodeBooleanElement;
            str14 = str18;
            str12 = str17;
            str13 = str24;
            i = 2097151;
        } else {
            int i3 = 0;
            boolean zDecodeBooleanElement8 = false;
            boolean zDecodeBooleanElement9 = false;
            boolean zDecodeBooleanElement10 = false;
            boolean zDecodeBooleanElement11 = false;
            boolean zDecodeBooleanElement12 = false;
            boolean zDecodeBooleanElement13 = false;
            boolean zDecodeBooleanElement14 = false;
            boolean z8 = true;
            String str29 = null;
            String str30 = null;
            String str31 = null;
            String str32 = null;
            String str33 = null;
            String str34 = null;
            String str35 = null;
            String str36 = null;
            String str37 = null;
            String str38 = null;
            String str39 = null;
            String str40 = null;
            String str41 = null;
            while (z8) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        str41 = str41;
                        str34 = str34;
                        str16 = str16;
                        z8 = false;
                        str29 = str29;
                        str40 = str40;
                        i3 = i3;
                        break;
                    case 0:
                        zDecodeBooleanElement12 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 0);
                        str41 = str41;
                        str34 = str34;
                        str16 = str16;
                        str29 = str29;
                        str40 = str40;
                        i3 |= 1;
                        break;
                    case 1:
                        str41 = str41;
                        str34 = str34;
                        str16 = str16;
                        str29 = str29;
                        str40 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str40);
                        i3 |= 2;
                        break;
                    case 2:
                        String str42 = str34;
                        i3 |= 4;
                        str16 = str16;
                        str41 = str41;
                        str34 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str42);
                        break;
                    case 3:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        zDecodeBooleanElement10 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
                        i3 |= 8;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 4:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        str33 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str33);
                        i3 |= 16;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 5:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        str30 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str30);
                        i3 |= 32;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 6:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        zDecodeBooleanElement11 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
                        i3 |= 64;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 7:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        str31 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str31);
                        i3 |= 128;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 8:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        str29 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str29);
                        i3 |= 256;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 9:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        zDecodeBooleanElement13 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
                        i3 |= 512;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 10:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        str39 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str39);
                        i3 |= 1024;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 11:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        str38 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str38);
                        i3 |= 2048;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 12:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        zDecodeBooleanElement14 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
                        i3 |= 4096;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 13:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        str32 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, str32);
                        i3 |= 8192;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 14:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        str37 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, str37);
                        i3 |= 16384;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 15:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
                        i3 |= 32768;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 16:
                        str15 = str41;
                        str36 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, str36);
                        i2 = 65536;
                        i3 |= i2;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 17:
                        str15 = str41;
                        str35 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, StringSerializer.INSTANCE, str35);
                        i2 = 131072;
                        i3 |= i2;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 18:
                        str34 = str34;
                        str15 = str41;
                        str16 = str16;
                        zDecodeBooleanElement9 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 18);
                        i3 |= 262144;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 19:
                        str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 19, StringSerializer.INSTANCE, str41);
                        i2 = 524288;
                        i3 |= i2;
                        str16 = str16;
                        str41 = str15;
                        str34 = str34;
                        break;
                    case 20:
                        str34 = str34;
                        str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 20, StringSerializer.INSTANCE, str16);
                        i3 |= 1048576;
                        str34 = str34;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            int i4 = i3;
            String str43 = str40;
            str = str35;
            i = i4;
            str2 = str30;
            str3 = str31;
            str4 = str33;
            str5 = str41;
            str6 = str36;
            str7 = str39;
            z = zDecodeBooleanElement9;
            z2 = zDecodeBooleanElement10;
            z3 = zDecodeBooleanElement11;
            str8 = str29;
            str9 = str16;
            z4 = zDecodeBooleanElement12;
            z5 = zDecodeBooleanElement13;
            z6 = zDecodeBooleanElement14;
            str10 = str32;
            str11 = str37;
            z7 = zDecodeBooleanElement8;
            str12 = str43;
            str13 = str38;
            str14 = str34;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new ProductionHours(i, z4, str12, str14, z2, str4, str2, z3, str3, str8, z5, str7, str13, z6, str10, str11, z7, str6, str, z, str5, str9, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, ProductionHours value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        ProductionHours.write$Self$timemanagement(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
