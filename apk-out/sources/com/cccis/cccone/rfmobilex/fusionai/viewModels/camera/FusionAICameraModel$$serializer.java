package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FusionAICameraModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class FusionAICameraModel$$serializer implements GeneratedSerializer<FusionAICameraModel> {
    public static final FusionAICameraModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        FusionAICameraModel$$serializer fusionAICameraModel$$serializer = new FusionAICameraModel$$serializer();
        INSTANCE = fusionAICameraModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel", fusionAICameraModel$$serializer, 22);
        pluginGeneratedSerialDescriptor.addElement("mode", true);
        pluginGeneratedSerialDescriptor.addElement("availableModes", true);
        pluginGeneratedSerialDescriptor.addElement("missingPhotosText", true);
        pluginGeneratedSerialDescriptor.addElement("initializingAutoModeText", true);
        pluginGeneratedSerialDescriptor.addElement("isRecording", true);
        pluginGeneratedSerialDescriptor.addElement("isPreviewing", true);
        pluginGeneratedSerialDescriptor.addElement("isDetecting", true);
        pluginGeneratedSerialDescriptor.addElement("isRecordEnabled", true);
        pluginGeneratedSerialDescriptor.addElement("recordStartTime", true);
        pluginGeneratedSerialDescriptor.addElement("recordStopTime", true);
        pluginGeneratedSerialDescriptor.addElement("timeElapsed", true);
        pluginGeneratedSerialDescriptor.addElement("outputURL", true);
        pluginGeneratedSerialDescriptor.addElement("hudModel", false);
        pluginGeneratedSerialDescriptor.addElement("sessionCapturedImageGuids", true);
        pluginGeneratedSerialDescriptor.addElement("lastThumbnailImageGuid", true);
        pluginGeneratedSerialDescriptor.addElement("latestSessionCapturedImageGuid", true);
        pluginGeneratedSerialDescriptor.addElement("isRetakeMode", true);
        pluginGeneratedSerialDescriptor.addElement("retakeLabelOverride", true);
        pluginGeneratedSerialDescriptor.addElement("isModeSwitchVisible", true);
        pluginGeneratedSerialDescriptor.addElement("didAIModelLoadFail", true);
        pluginGeneratedSerialDescriptor.addElement("areDetectorEnginesReady", true);
        pluginGeneratedSerialDescriptor.addElement("pendingDetectorPhotoClassification", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private FusionAICameraModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = FusionAICameraModel.$childSerializers;
        return new KSerializer[]{lazyArr[0].getValue(), lazyArr[1].getValue(), StringSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LocalDateTimeSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LocalDateTimeSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), FusionAICameraHUDModel$$serializer.INSTANCE, lazyArr[13].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(PhotoClassificationResult$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final FusionAICameraModel deserialize(Decoder decoder) {
        PhotoClassificationResult photoClassificationResult;
        boolean z;
        FusionAICameraHUDModel fusionAICameraHUDModel;
        String str;
        String str2;
        FusionAICameraMode fusionAICameraMode;
        int i;
        String str3;
        List list;
        String str4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean zDecodeBooleanElement;
        boolean z7;
        List list2;
        LocalDateTime localDateTime;
        String str5;
        String strDecodeStringElement;
        LocalDateTime localDateTime2;
        String str6;
        int i2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = FusionAICameraModel.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            FusionAICameraMode fusionAICameraMode2 = (FusionAICameraMode) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            List list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
            boolean zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            LocalDateTime localDateTime3 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, LocalDateTimeSerializer.INSTANCE, null);
            LocalDateTime localDateTime4 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, LocalDateTimeSerializer.INSTANCE, null);
            String str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            FusionAICameraHUDModel fusionAICameraHUDModel2 = (FusionAICameraHUDModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, FusionAICameraHUDModel$$serializer.INSTANCE, null);
            List list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), null);
            str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, null);
            String str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 16);
            String str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 18);
            boolean zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 19);
            str4 = str9;
            list = list4;
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 20);
            photoClassificationResult = (PhotoClassificationResult) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 21, PhotoClassificationResult$$serializer.INSTANCE, null);
            z3 = zDecodeBooleanElement2;
            z4 = zDecodeBooleanElement8;
            z7 = zDecodeBooleanElement7;
            fusionAICameraMode = fusionAICameraMode2;
            fusionAICameraHUDModel = fusionAICameraHUDModel2;
            z2 = zDecodeBooleanElement3;
            str = str7;
            z6 = zDecodeBooleanElement6;
            z = zDecodeBooleanElement4;
            str2 = str8;
            str3 = str10;
            localDateTime = localDateTime4;
            z5 = zDecodeBooleanElement5;
            localDateTime2 = localDateTime3;
            list2 = list3;
            str6 = strDecodeStringElement2;
            i = 4194303;
        } else {
            boolean zDecodeBooleanElement9 = false;
            boolean zDecodeBooleanElement10 = false;
            boolean zDecodeBooleanElement11 = false;
            boolean zDecodeBooleanElement12 = false;
            boolean zDecodeBooleanElement13 = false;
            boolean zDecodeBooleanElement14 = false;
            boolean zDecodeBooleanElement15 = false;
            boolean zDecodeBooleanElement16 = false;
            int i3 = 1;
            boolean z8 = true;
            FusionAICameraHUDModel fusionAICameraHUDModel3 = null;
            String str11 = null;
            String str12 = null;
            String str13 = null;
            LocalDateTime localDateTime5 = null;
            LocalDateTime localDateTime6 = null;
            PhotoClassificationResult photoClassificationResult2 = null;
            String str14 = null;
            String str15 = null;
            List list5 = null;
            FusionAICameraMode fusionAICameraMode3 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            int i4 = 0;
            List list6 = null;
            while (true) {
                boolean z9 = zDecodeBooleanElement9;
                if (z8) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z8 = false;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            i3 = 1;
                            break;
                        case 0:
                            i4 |= 1;
                            fusionAICameraMode3 = (FusionAICameraMode) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), fusionAICameraMode3);
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            i3 = 1;
                            break;
                        case 1:
                            list6 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), list6);
                            i4 |= 2;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 2:
                            strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                            i4 |= 4;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 3:
                            strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                            i4 |= 8;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 4:
                            zDecodeBooleanElement12 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
                            i4 |= 16;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 5:
                            zDecodeBooleanElement11 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
                            i4 |= 32;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 6:
                            zDecodeBooleanElement13 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
                            i4 |= 64;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 7:
                            zDecodeBooleanElement15 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
                            i4 |= 128;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 8:
                            localDateTime6 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, LocalDateTimeSerializer.INSTANCE, localDateTime6);
                            i4 |= 256;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 9:
                            localDateTime5 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, LocalDateTimeSerializer.INSTANCE, localDateTime5);
                            i4 |= 512;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 10:
                            str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str11);
                            i4 |= 1024;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 11:
                            str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str12);
                            i4 |= 2048;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 12:
                            fusionAICameraHUDModel3 = (FusionAICameraHUDModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, FusionAICameraHUDModel$$serializer.INSTANCE, fusionAICameraHUDModel3);
                            i4 |= 4096;
                            str13 = str13;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 13:
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            list5 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), list5);
                            i4 |= 8192;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 14:
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, str15);
                            i4 |= 16384;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 15:
                            str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, str13);
                            i2 = 32768;
                            i4 |= i2;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 16:
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            zDecodeBooleanElement16 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 16);
                            i4 |= 65536;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 17:
                            str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, StringSerializer.INSTANCE, str14);
                            i2 = 131072;
                            i4 |= i2;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 18:
                            i4 |= 262144;
                            zDecodeBooleanElement10 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 18);
                            zDecodeBooleanElement9 = z9;
                            break;
                        case 19:
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            zDecodeBooleanElement14 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 19);
                            i4 |= 524288;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 20:
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            zDecodeBooleanElement9 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 20);
                            i4 |= 1048576;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        case 21:
                            photoClassificationResult2 = (PhotoClassificationResult) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 21, PhotoClassificationResult$$serializer.INSTANCE, photoClassificationResult2);
                            i2 = 2097152;
                            i4 |= i2;
                            zDecodeBooleanElement9 = z9;
                            zDecodeBooleanElement10 = zDecodeBooleanElement10;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                } else {
                    boolean z10 = zDecodeBooleanElement10;
                    boolean z11 = zDecodeBooleanElement13;
                    photoClassificationResult = photoClassificationResult2;
                    z = z11;
                    fusionAICameraHUDModel = fusionAICameraHUDModel3;
                    str = str11;
                    str2 = str12;
                    fusionAICameraMode = fusionAICameraMode3;
                    i = i4;
                    str3 = str14;
                    list = list5;
                    str4 = str13;
                    z2 = zDecodeBooleanElement11;
                    z3 = zDecodeBooleanElement12;
                    z4 = zDecodeBooleanElement14;
                    z5 = zDecodeBooleanElement15;
                    z6 = zDecodeBooleanElement16;
                    zDecodeBooleanElement = z9;
                    z7 = z10;
                    list2 = list6;
                    localDateTime = localDateTime5;
                    str5 = str15;
                    strDecodeStringElement = strDecodeStringElement3;
                    localDateTime2 = localDateTime6;
                    str6 = strDecodeStringElement4;
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new FusionAICameraModel(i, fusionAICameraMode, list2, strDecodeStringElement, str6, z3, z2, z, z5, localDateTime2, localDateTime, str, str2, fusionAICameraHUDModel, list, str5, str4, z6, str3, z7, z4, zDecodeBooleanElement, photoClassificationResult, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, FusionAICameraModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        FusionAICameraModel.write$Self$fusionai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
