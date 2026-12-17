package com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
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

/* JADX INFO: compiled from: FusionAIJumpstartModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class FusionAIClassifiedPhotoArtifact$$serializer implements GeneratedSerializer<FusionAIClassifiedPhotoArtifact> {
    public static final FusionAIClassifiedPhotoArtifact$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        FusionAIClassifiedPhotoArtifact$$serializer fusionAIClassifiedPhotoArtifact$$serializer = new FusionAIClassifiedPhotoArtifact$$serializer();
        INSTANCE = fusionAIClassifiedPhotoArtifact$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIClassifiedPhotoArtifact", fusionAIClassifiedPhotoArtifact$$serializer, 4);
        pluginGeneratedSerialDescriptor.addElement("classification", false);
        pluginGeneratedSerialDescriptor.addElement("predictionProbability", false);
        pluginGeneratedSerialDescriptor.addElement("artifact", false);
        pluginGeneratedSerialDescriptor.addElement("framePrediction", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private FusionAIClassifiedPhotoArtifact$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{FusionAIClassifiedPhotoArtifact.$childSerializers[0].getValue(), FloatSerializer.INSTANCE, FusionAIArtifact$$serializer.INSTANCE, BuiltinSerializersKt.getNullable(OmniTagFramePrediction$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final FusionAIClassifiedPhotoArtifact deserialize(Decoder decoder) {
        float fDecodeFloatElement;
        int i;
        PhotoPredictionClassification photoPredictionClassification;
        FusionAIArtifact fusionAIArtifact;
        OmniTagFramePrediction omniTagFramePrediction;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = FusionAIClassifiedPhotoArtifact.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            PhotoPredictionClassification photoPredictionClassification2 = (PhotoPredictionClassification) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(serialDescriptor, 1);
            FusionAIArtifact fusionAIArtifact2 = (FusionAIArtifact) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, FusionAIArtifact$$serializer.INSTANCE, null);
            photoPredictionClassification = photoPredictionClassification2;
            omniTagFramePrediction = (OmniTagFramePrediction) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, OmniTagFramePrediction$$serializer.INSTANCE, null);
            fusionAIArtifact = fusionAIArtifact2;
            i = 15;
        } else {
            fDecodeFloatElement = 0.0f;
            boolean z = true;
            PhotoPredictionClassification photoPredictionClassification3 = null;
            FusionAIArtifact fusionAIArtifact3 = null;
            OmniTagFramePrediction omniTagFramePrediction2 = null;
            int i2 = 0;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    photoPredictionClassification3 = (PhotoPredictionClassification) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), photoPredictionClassification3);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(serialDescriptor, 1);
                    i2 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    fusionAIArtifact3 = (FusionAIArtifact) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, FusionAIArtifact$$serializer.INSTANCE, fusionAIArtifact3);
                    i2 |= 4;
                } else {
                    if (iDecodeElementIndex != 3) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    omniTagFramePrediction2 = (OmniTagFramePrediction) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, OmniTagFramePrediction$$serializer.INSTANCE, omniTagFramePrediction2);
                    i2 |= 8;
                }
            }
            i = i2;
            photoPredictionClassification = photoPredictionClassification3;
            fusionAIArtifact = fusionAIArtifact3;
            omniTagFramePrediction = omniTagFramePrediction2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new FusionAIClassifiedPhotoArtifact(i, photoPredictionClassification, fDecodeFloatElement, fusionAIArtifact, omniTagFramePrediction, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, FusionAIClassifiedPhotoArtifact value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        FusionAIClassifiedPhotoArtifact.write$Self$fusionai(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
