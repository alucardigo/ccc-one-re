package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateData$$serializer;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FusionAIDetectedOverlayData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedOverlayData.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedOverlayData;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class FusionAIDetectedOverlayData$$serializer implements GeneratedSerializer<FusionAIDetectedOverlayData> {
    public static final FusionAIDetectedOverlayData$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        FusionAIDetectedOverlayData$$serializer fusionAIDetectedOverlayData$$serializer = new FusionAIDetectedOverlayData$$serializer();
        INSTANCE = fusionAIDetectedOverlayData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDetectedOverlayData", fusionAIDetectedOverlayData$$serializer, 8);
        pluginGeneratedSerialDescriptor.addElement("shouldDisplayBoundingBox", true);
        pluginGeneratedSerialDescriptor.addElement("boundingBox", true);
        pluginGeneratedSerialDescriptor.addElement("plate", true);
        pluginGeneratedSerialDescriptor.addElement("licensePlateExpirationMonth", true);
        pluginGeneratedSerialDescriptor.addElement("licensePlateExpirationYear", true);
        pluginGeneratedSerialDescriptor.addElement("odometer", true);
        pluginGeneratedSerialDescriptor.addElement("fuel", true);
        pluginGeneratedSerialDescriptor.addElement("titleCharConfidences", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private FusionAIDetectedOverlayData$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(FusionAIDetectedBoundingBox$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(LicensePlateData$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), FusionAIDetectedOverlayData.$childSerializers[7].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final FusionAIDetectedOverlayData deserialize(Decoder decoder) {
        boolean zDecodeBooleanElement;
        List list;
        String str;
        int i;
        LicensePlateData licensePlateData;
        String str2;
        FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = FusionAIDetectedOverlayData.$childSerializers;
        int i2 = 6;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 0);
            FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox2 = (FusionAIDetectedBoundingBox) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, FusionAIDetectedBoundingBox$$serializer.INSTANCE, null);
            LicensePlateData licensePlateData2 = (LicensePlateData) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LicensePlateData$$serializer.INSTANCE, null);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            String str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            String str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            i = 255;
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            str = str8;
            str4 = str7;
            str3 = str5;
            str2 = str6;
            licensePlateData = licensePlateData2;
            fusionAIDetectedBoundingBox = fusionAIDetectedBoundingBox2;
        } else {
            boolean z = true;
            zDecodeBooleanElement = false;
            List list2 = null;
            String str9 = null;
            String str10 = null;
            FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox3 = null;
            LicensePlateData licensePlateData3 = null;
            String str11 = null;
            int i3 = 0;
            String str12 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 0);
                        i3 |= 1;
                        i2 = 6;
                        break;
                    case 1:
                        fusionAIDetectedBoundingBox3 = (FusionAIDetectedBoundingBox) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, FusionAIDetectedBoundingBox$$serializer.INSTANCE, fusionAIDetectedBoundingBox3);
                        i3 |= 2;
                        i2 = 6;
                        break;
                    case 2:
                        licensePlateData3 = (LicensePlateData) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LicensePlateData$$serializer.INSTANCE, licensePlateData3);
                        i3 |= 4;
                        i2 = 6;
                        break;
                    case 3:
                        str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str11);
                        i3 |= 8;
                        i2 = 6;
                        break;
                    case 4:
                        str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str12);
                        i3 |= 16;
                        i2 = 6;
                        break;
                    case 5:
                        str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str10);
                        i3 |= 32;
                        break;
                    case 6:
                        str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, StringSerializer.INSTANCE, str9);
                        i3 |= 64;
                        break;
                    case 7:
                        list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), list2);
                        i3 |= 128;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            list = list2;
            str = str9;
            i = i3;
            licensePlateData = licensePlateData3;
            str2 = str12;
            fusionAIDetectedBoundingBox = fusionAIDetectedBoundingBox3;
            str3 = str11;
            str4 = str10;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new FusionAIDetectedOverlayData(i, zDecodeBooleanElement, fusionAIDetectedBoundingBox, licensePlateData, str3, str2, str4, str, list, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, FusionAIDetectedOverlayData value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        FusionAIDetectedOverlayData.write$Self$fusionai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
