package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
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

/* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraHUDModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraHUDModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class FusionAICameraHUDModel$$serializer implements GeneratedSerializer<FusionAICameraHUDModel> {
    public static final FusionAICameraHUDModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        FusionAICameraHUDModel$$serializer fusionAICameraHUDModel$$serializer = new FusionAICameraHUDModel$$serializer();
        INSTANCE = fusionAICameraHUDModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraHUDModel", fusionAICameraHUDModel$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("isCameraGridVisible", true);
        pluginGeneratedSerialDescriptor.addElement("isDistanceIndicatorVisible", true);
        pluginGeneratedSerialDescriptor.addElement("activePredictionClassification", true);
        pluginGeneratedSerialDescriptor.addElement("latestPredictionClassification", true);
        pluginGeneratedSerialDescriptor.addElement("detectorHintClassification", true);
        pluginGeneratedSerialDescriptor.addElement("detectedData", true);
        pluginGeneratedSerialDescriptor.addElement("activeClassifiedPhotoCaptureItem", true);
        pluginGeneratedSerialDescriptor.addElement("capturedClassifications", true);
        pluginGeneratedSerialDescriptor.addElement("primaryDisplayInfo", true);
        pluginGeneratedSerialDescriptor.addElement("secondaryDisplayInfo", true);
        pluginGeneratedSerialDescriptor.addElement("distancePosition", true);
        pluginGeneratedSerialDescriptor.addElement("photoCaptureList", true);
        pluginGeneratedSerialDescriptor.addElement("modelStatusInfo", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private FusionAICameraHUDModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = FusionAICameraHUDModel.$childSerializers;
        return new KSerializer[]{BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[2].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[3].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.getNullable(FusionAIDetectedData$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ClassifiedPhotoCaptureState$$serializer.INSTANCE), lazyArr[7].getValue(), BuiltinSerializersKt.getNullable(FusionAIInfoModel$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(FusionAIInfoModel$$serializer.INSTANCE), lazyArr[10].getValue(), lazyArr[11].getValue(), FusionAIModelStatusInfo$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final FusionAICameraHUDModel deserialize(Decoder decoder) {
        FusionAIInfoModel fusionAIInfoModel;
        boolean z;
        DistancePosition distancePosition;
        List list;
        PhotoPredictionClassification photoPredictionClassification;
        PhotoPredictionClassification photoPredictionClassification2;
        FusionAIModelStatusInfo fusionAIModelStatusInfo;
        List list2;
        FusionAIInfoModel fusionAIInfoModel2;
        PhotoPredictionClassification photoPredictionClassification3;
        FusionAIDetectedData fusionAIDetectedData;
        int i;
        ClassifiedPhotoCaptureState classifiedPhotoCaptureState;
        boolean z2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = FusionAICameraHUDModel.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 0);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
            PhotoPredictionClassification photoPredictionClassification4 = (PhotoPredictionClassification) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            PhotoPredictionClassification photoPredictionClassification5 = (PhotoPredictionClassification) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            PhotoPredictionClassification photoPredictionClassification6 = (PhotoPredictionClassification) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            FusionAIDetectedData fusionAIDetectedData2 = (FusionAIDetectedData) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, FusionAIDetectedData$$serializer.INSTANCE, null);
            ClassifiedPhotoCaptureState classifiedPhotoCaptureState2 = (ClassifiedPhotoCaptureState) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, ClassifiedPhotoCaptureState$$serializer.INSTANCE, null);
            List list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            FusionAIInfoModel fusionAIInfoModel3 = (FusionAIInfoModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, FusionAIInfoModel$$serializer.INSTANCE, null);
            FusionAIInfoModel fusionAIInfoModel4 = (FusionAIInfoModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, FusionAIInfoModel$$serializer.INSTANCE, null);
            DistancePosition distancePosition2 = (DistancePosition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            classifiedPhotoCaptureState = classifiedPhotoCaptureState2;
            i = 8191;
            photoPredictionClassification2 = photoPredictionClassification4;
            list2 = list3;
            photoPredictionClassification3 = photoPredictionClassification6;
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            fusionAIModelStatusInfo = (FusionAIModelStatusInfo) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, FusionAIModelStatusInfo$$serializer.INSTANCE, null);
            fusionAIInfoModel = fusionAIInfoModel4;
            fusionAIInfoModel2 = fusionAIInfoModel3;
            distancePosition = distancePosition2;
            photoPredictionClassification = photoPredictionClassification5;
            z = zDecodeBooleanElement2;
            fusionAIDetectedData = fusionAIDetectedData2;
            z2 = zDecodeBooleanElement;
        } else {
            int i2 = 0;
            boolean zDecodeBooleanElement3 = false;
            FusionAIModelStatusInfo fusionAIModelStatusInfo2 = null;
            DistancePosition distancePosition3 = null;
            List list4 = null;
            ClassifiedPhotoCaptureState classifiedPhotoCaptureState3 = null;
            FusionAIInfoModel fusionAIInfoModel5 = null;
            int i3 = 10;
            int i4 = 7;
            int i5 = 3;
            int i6 = 4;
            int i7 = 2;
            boolean z3 = true;
            boolean zDecodeBooleanElement4 = false;
            List list5 = null;
            FusionAIInfoModel fusionAIInfoModel6 = null;
            PhotoPredictionClassification photoPredictionClassification7 = null;
            FusionAIDetectedData fusionAIDetectedData3 = null;
            PhotoPredictionClassification photoPredictionClassification8 = null;
            PhotoPredictionClassification photoPredictionClassification9 = null;
            while (z3) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z3 = false;
                        i7 = 2;
                        i5 = 3;
                        i6 = 4;
                        i4 = 7;
                        i3 = 10;
                        break;
                    case 0:
                        i2 |= 1;
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 0);
                        i7 = 2;
                        i5 = 3;
                        i6 = 4;
                        i4 = 7;
                        i3 = 10;
                        break;
                    case 1:
                        zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
                        i2 |= 2;
                        zDecodeBooleanElement4 = zDecodeBooleanElement4;
                        i5 = 3;
                        i6 = 4;
                        i4 = 7;
                        i3 = 10;
                        break;
                    case 2:
                        photoPredictionClassification9 = (PhotoPredictionClassification) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), photoPredictionClassification9);
                        i2 |= 4;
                        zDecodeBooleanElement4 = zDecodeBooleanElement4;
                        i5 = 3;
                        i6 = 4;
                        i4 = 7;
                        i3 = 10;
                        break;
                    case 3:
                        photoPredictionClassification8 = (PhotoPredictionClassification) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), photoPredictionClassification8);
                        i2 |= 8;
                        fusionAIModelStatusInfo2 = fusionAIModelStatusInfo2;
                        zDecodeBooleanElement4 = zDecodeBooleanElement4;
                        i6 = 4;
                        i4 = 7;
                        i3 = 10;
                        break;
                    case 4:
                        photoPredictionClassification7 = (PhotoPredictionClassification) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), photoPredictionClassification7);
                        i2 |= 16;
                        fusionAIModelStatusInfo2 = fusionAIModelStatusInfo2;
                        zDecodeBooleanElement4 = zDecodeBooleanElement4;
                        i4 = 7;
                        i3 = 10;
                        break;
                    case 5:
                        fusionAIDetectedData3 = (FusionAIDetectedData) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, FusionAIDetectedData$$serializer.INSTANCE, fusionAIDetectedData3);
                        i2 |= 32;
                        fusionAIModelStatusInfo2 = fusionAIModelStatusInfo2;
                        zDecodeBooleanElement4 = zDecodeBooleanElement4;
                        i4 = 7;
                        i3 = 10;
                        break;
                    case 6:
                        classifiedPhotoCaptureState3 = (ClassifiedPhotoCaptureState) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, ClassifiedPhotoCaptureState$$serializer.INSTANCE, classifiedPhotoCaptureState3);
                        i2 |= 64;
                        fusionAIModelStatusInfo2 = fusionAIModelStatusInfo2;
                        zDecodeBooleanElement4 = zDecodeBooleanElement4;
                        i4 = 7;
                        i3 = 10;
                        break;
                    case 7:
                        list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), list4);
                        i2 |= 128;
                        fusionAIModelStatusInfo2 = fusionAIModelStatusInfo2;
                        zDecodeBooleanElement4 = zDecodeBooleanElement4;
                        i3 = 10;
                        break;
                    case 8:
                        fusionAIInfoModel6 = (FusionAIInfoModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, FusionAIInfoModel$$serializer.INSTANCE, fusionAIInfoModel6);
                        i2 |= 256;
                        fusionAIModelStatusInfo2 = fusionAIModelStatusInfo2;
                        zDecodeBooleanElement4 = zDecodeBooleanElement4;
                        i3 = 10;
                        break;
                    case 9:
                        fusionAIInfoModel5 = (FusionAIInfoModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, FusionAIInfoModel$$serializer.INSTANCE, fusionAIInfoModel5);
                        i2 |= 512;
                        fusionAIModelStatusInfo2 = fusionAIModelStatusInfo2;
                        zDecodeBooleanElement4 = zDecodeBooleanElement4;
                        i3 = 10;
                        break;
                    case 10:
                        distancePosition3 = (DistancePosition) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), distancePosition3);
                        i2 |= 1024;
                        fusionAIModelStatusInfo2 = fusionAIModelStatusInfo2;
                        zDecodeBooleanElement4 = zDecodeBooleanElement4;
                        break;
                    case 11:
                        list5 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), list5);
                        i2 |= 2048;
                        zDecodeBooleanElement4 = zDecodeBooleanElement4;
                        break;
                    case 12:
                        fusionAIModelStatusInfo2 = (FusionAIModelStatusInfo) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, FusionAIModelStatusInfo$$serializer.INSTANCE, fusionAIModelStatusInfo2);
                        i2 |= 4096;
                        zDecodeBooleanElement4 = zDecodeBooleanElement4;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            boolean z4 = zDecodeBooleanElement4;
            boolean z5 = zDecodeBooleanElement3;
            fusionAIInfoModel = fusionAIInfoModel5;
            z = z5;
            distancePosition = distancePosition3;
            list = list5;
            photoPredictionClassification = photoPredictionClassification8;
            photoPredictionClassification2 = photoPredictionClassification9;
            fusionAIModelStatusInfo = fusionAIModelStatusInfo2;
            list2 = list4;
            fusionAIInfoModel2 = fusionAIInfoModel6;
            photoPredictionClassification3 = photoPredictionClassification7;
            fusionAIDetectedData = fusionAIDetectedData3;
            i = i2;
            classifiedPhotoCaptureState = classifiedPhotoCaptureState3;
            z2 = z4;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new FusionAICameraHUDModel(i, z2, z, photoPredictionClassification2, photoPredictionClassification, photoPredictionClassification3, fusionAIDetectedData, classifiedPhotoCaptureState, list2, fusionAIInfoModel2, fusionAIInfoModel, distancePosition, list, fusionAIModelStatusInfo, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, FusionAICameraHUDModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        FusionAICameraHUDModel.write$Self$fusionai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
