package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDetectedOverlayData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDetectedOverlayData$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateData$$serializer;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIDetectedData.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIDetectedData;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class FusionAIDetectedData$$serializer implements GeneratedSerializer<FusionAIDetectedData> {
    public static final FusionAIDetectedData$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        FusionAIDetectedData$$serializer fusionAIDetectedData$$serializer = new FusionAIDetectedData$$serializer();
        INSTANCE = fusionAIDetectedData$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAIDetectedData", fusionAIDetectedData$$serializer, 4);
        pluginGeneratedSerialDescriptor.addElement("detectedOverlayData", true);
        pluginGeneratedSerialDescriptor.addElement("detectedOdometer", true);
        pluginGeneratedSerialDescriptor.addElement("detectedLicensePlate", true);
        pluginGeneratedSerialDescriptor.addElement("detectedFuel", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private FusionAIDetectedData$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(FusionAIDetectedOverlayData$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LicensePlateData$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final FusionAIDetectedData deserialize(Decoder decoder) {
        int i;
        FusionAIDetectedOverlayData fusionAIDetectedOverlayData;
        String str;
        LicensePlateData licensePlateData;
        String str2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        FusionAIDetectedOverlayData fusionAIDetectedOverlayData2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            FusionAIDetectedOverlayData fusionAIDetectedOverlayData3 = (FusionAIDetectedOverlayData) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, FusionAIDetectedOverlayData$$serializer.INSTANCE, null);
            String str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            LicensePlateData licensePlateData2 = (LicensePlateData) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LicensePlateData$$serializer.INSTANCE, null);
            fusionAIDetectedOverlayData = fusionAIDetectedOverlayData3;
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            licensePlateData = licensePlateData2;
            str = str3;
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            String str4 = null;
            LicensePlateData licensePlateData3 = null;
            String str5 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    fusionAIDetectedOverlayData2 = (FusionAIDetectedOverlayData) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, FusionAIDetectedOverlayData$$serializer.INSTANCE, fusionAIDetectedOverlayData2);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str4);
                    i2 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    licensePlateData3 = (LicensePlateData) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, LicensePlateData$$serializer.INSTANCE, licensePlateData3);
                    i2 |= 4;
                } else {
                    if (iDecodeElementIndex != 3) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str5);
                    i2 |= 8;
                }
            }
            i = i2;
            fusionAIDetectedOverlayData = fusionAIDetectedOverlayData2;
            str = str4;
            licensePlateData = licensePlateData3;
            str2 = str5;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new FusionAIDetectedData(i, fusionAIDetectedOverlayData, str, licensePlateData, str2, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, FusionAIDetectedData value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        FusionAIDetectedData.write$Self$fusionai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
