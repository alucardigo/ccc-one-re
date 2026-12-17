package com.cccis.cccone.rfmobilex.fusionai.domainObjects;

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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: OmniTagFramePrediction.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class OmniTagFramePrediction$$serializer implements GeneratedSerializer<OmniTagFramePrediction> {
    public static final OmniTagFramePrediction$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        OmniTagFramePrediction$$serializer omniTagFramePrediction$$serializer = new OmniTagFramePrediction$$serializer();
        INSTANCE = omniTagFramePrediction$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction", omniTagFramePrediction$$serializer, 8);
        pluginGeneratedSerialDescriptor.addElement("task", false);
        pluginGeneratedSerialDescriptor.addElement("taskLabel", false);
        pluginGeneratedSerialDescriptor.addElement("probability", false);
        pluginGeneratedSerialDescriptor.addElement("probabilities", true);
        pluginGeneratedSerialDescriptor.addElement("photoPredictionClassification", true);
        pluginGeneratedSerialDescriptor.addElement("damageScore", true);
        pluginGeneratedSerialDescriptor.addElement("relevancy", true);
        pluginGeneratedSerialDescriptor.addElement("vehiclePanels", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private OmniTagFramePrediction$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = OmniTagFramePrediction.$childSerializers;
        return new KSerializer[]{lazyArr[0].getValue(), StringSerializer.INSTANCE, FloatSerializer.INSTANCE, lazyArr[3].getValue(), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.getNullable(FloatSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[6].getValue()), lazyArr[7].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final OmniTagFramePrediction deserialize(Decoder decoder) {
        List list;
        PredictionRelevancy predictionRelevancy;
        List list2;
        Float f;
        PhotoPredictionClassification photoPredictionClassification;
        int i;
        PredictionTask predictionTask;
        String str;
        float f2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = OmniTagFramePrediction.$childSerializers;
        int i2 = 5;
        int i3 = 7;
        int i4 = 4;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            PredictionTask predictionTask2 = (PredictionTask) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            float fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(serialDescriptor, 2);
            List list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            PhotoPredictionClassification photoPredictionClassification2 = (PhotoPredictionClassification) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            Float f3 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, FloatSerializer.INSTANCE, null);
            PredictionRelevancy predictionRelevancy2 = (PredictionRelevancy) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            predictionTask = predictionTask2;
            f = f3;
            f2 = fDecodeFloatElement;
            i = 255;
            predictionRelevancy = predictionRelevancy2;
            list = list3;
            photoPredictionClassification = photoPredictionClassification2;
            str = strDecodeStringElement;
        } else {
            float fDecodeFloatElement2 = 0.0f;
            int i5 = 3;
            boolean z = true;
            PredictionRelevancy predictionRelevancy3 = null;
            List list4 = null;
            Float f4 = null;
            PredictionTask predictionTask3 = null;
            String strDecodeStringElement2 = null;
            list = null;
            int i6 = 0;
            PhotoPredictionClassification photoPredictionClassification3 = null;
            while (z) {
                int i7 = i4;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i3 = 7;
                        i4 = 4;
                        i5 = 3;
                        break;
                    case 0:
                        predictionTask3 = (PredictionTask) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), predictionTask3);
                        i6 |= 1;
                        i2 = 5;
                        i3 = 7;
                        i4 = 4;
                        i5 = 3;
                        break;
                    case 1:
                        i6 |= 2;
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i2 = 5;
                        i4 = 4;
                        break;
                    case 2:
                        fDecodeFloatElement2 = compositeDecoderBeginStructure.decodeFloatElement(serialDescriptor, 2);
                        i6 |= 4;
                        i2 = 5;
                        i4 = 4;
                        break;
                    case 3:
                        list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), list);
                        i6 |= 8;
                        i2 = 5;
                        i4 = 4;
                        break;
                    case 4:
                        photoPredictionClassification3 = (PhotoPredictionClassification) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), photoPredictionClassification3);
                        i6 |= 16;
                        i4 = i7;
                        i2 = 5;
                        break;
                    case 5:
                        f4 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, FloatSerializer.INSTANCE, f4);
                        i6 |= 32;
                        i4 = i7;
                        break;
                    case 6:
                        predictionRelevancy3 = (PredictionRelevancy) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), predictionRelevancy3);
                        i6 |= 64;
                        i4 = i7;
                        break;
                    case 7:
                        list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), list4);
                        i6 |= 128;
                        i4 = i7;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            predictionRelevancy = predictionRelevancy3;
            list2 = list4;
            f = f4;
            photoPredictionClassification = photoPredictionClassification3;
            i = i6;
            predictionTask = predictionTask3;
            str = strDecodeStringElement2;
            f2 = fDecodeFloatElement2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new OmniTagFramePrediction(i, predictionTask, str, f2, list, photoPredictionClassification, f, predictionRelevancy, list2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, OmniTagFramePrediction value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        OmniTagFramePrediction.write$Self$fusionai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
